package com.ss.ttvideoengine;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.vodsetting.SettingsManager;
import com.facebook.J;
import com.pandora.ttlicense2.LicenseLogger;
import com.ss.ttvideoengine.log.AppLogTOBVer2;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class EngineAdapter {
    private static final int GET_DEVICE_ID_INTERVAL = 100;
    private static final int GET_DEVICE_ID_TIMEOUT = 2000;
    private static final String TAG = "EngineAdapter";
    private static boolean mInitSyncLicenseIdOnce = false;
    private static DeviceIdListener sDeviceIdListener;
    private static ScheduledExecutorService sGetDidExecutor;
    private static boolean sSettingEnable;

    /* JADX INFO: renamed from: com.ss.ttvideoengine.EngineAdapter$1, reason: invalid class name */
    public static class AnonymousClass1 implements LicenseLogger.EventListener {
        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onLicenseAddSuccess$0() {
            SettingsHelper.helper().config();
        }

        @Override // com.pandora.ttlicense2.LicenseLogger.EventListener
        public void onLicenseAddSuccess(String str) {
            EngineThreadPool.addExecuteTask(new b());
        }
    }

    public interface DeviceIdListener {
        void onDeviceIdUpdate(String str);
    }

    private static synchronized boolean checkDeviceId() {
        try {
            String deviceId = AppInfo.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return false;
            }
            DeviceIdListener deviceIdListener = sDeviceIdListener;
            if (deviceIdListener != null) {
                deviceIdListener.onDeviceIdUpdate(deviceId);
            }
            updateSettingsWithDid();
            closeDeviceIdExecutor();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void closeDeviceIdExecutor() {
        if (sGetDidExecutor != null) {
            TTVideoEngineLog.d(TAG, "closeDeviceIdExecutor");
            sGetDidExecutor.shutdownNow();
            sGetDidExecutor = null;
        }
    }

    public static void initDefaultEventUploader() {
        boolean zIsAppLogVer2Exist = AppLogTOBVer2.isAppLogVer2Exist();
        TTVideoEngineLog.d(TAG, "_setDefaultEventUploader hasAppLogLib = " + zIsAppLogVer2Exist);
        if (zIsAppLogVer2Exist) {
            TTVideoEngine.setVideoEventUploader(AppLogTOBVer2.instance());
            DataLoaderHelper.getDataLoader().setUploader(AppLogTOBVer2.instance());
        }
    }

    public static void initSettings(Context context) {
        if (TextUtils.equals(BaseAppInfo.mRegion, "china") || TextUtils.equals(BaseAppInfo.mRegion, AppInfo.APP_REGION_MYA)) {
            SettingsHelper.helper().setRegionHost(116, "vod-settings.byteplusvod.com");
        } else {
            if (!TextUtils.equals(BaseAppInfo.mRegion, AppInfo.APP_REGION_SINGAPORE)) {
                throw new IllegalArgumentException("Unsupported SDK region! Engine:CN TTSDK:GLOBAL");
            }
            SettingsHelper.helper().setRegionHost(117, "vod-settings.byteplusvod.com");
        }
        SettingsHelper.helper().setContext(context.getApplicationContext());
        SettingsHelper.helper().addListener(new a());
        loadSettings();
        if (mInitSyncLicenseIdOnce) {
            return;
        }
        mInitSyncLicenseIdOnce = true;
        LicenseLogger.init(context);
        LicenseLogger.getInstance().addEventListener(new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initSettings$0(String str, int i7) {
        if (TextUtils.equals("vod", str)) {
            int iMaxRetryTimeOut = InfoWrapper.maxRetryTimeOut();
            TTVideoEngineLog.d(TAG, "set maxRetryTimeOut " + iMaxRetryTimeOut);
            TTHTTPNetwork.setMaxRetryTimeOut(iMaxRetryTimeOut);
            TTHTTPNetwork.isRetryWhenFail(iMaxRetryTimeOut > 0 ? 1 : 0);
            StrategyManager.instance().updateSettings();
            InfoWrapper.printSettings();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startDeviceIdExecutor$1(long j) {
        TTVideoEngineLog.d(TAG, "deviceId executor check");
        if (!checkDeviceId() && System.currentTimeMillis() - j > 2000) {
            TTVideoEngineLog.d(TAG, "deviceId executor timeout");
            SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
            closeDeviceIdExecutor();
        }
    }

    private static void loadSettings() {
        SettingsHelper.helper().setEnableNotLoad(1);
        if (!AppLogTOBVer2.isAppLogVer2Exist()) {
            TTVideoEngineLog.d(TAG, "applog not exist");
            SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
        } else {
            if (!TextUtils.isEmpty(AppInfo.getDeviceId())) {
                TTVideoEngineLog.d(TAG, "deviceId exist");
                updateSettingsWithDid();
                return;
            }
            JSONObject jsonObject = SettingsHelper.helper().getJsonObject(SettingsHelper.MODULE_VOD);
            if (jsonObject == null || jsonObject.length() == 0) {
                TTVideoEngineLog.d(TAG, "settings no cache");
                SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
            }
            startDeviceIdExecutor();
        }
    }

    public static void setsDeviceIdListener(DeviceIdListener deviceIdListener) {
        sDeviceIdListener = deviceIdListener;
    }

    private static synchronized void startDeviceIdExecutor() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sGetDidExecutor != null) {
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        sGetDidExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new J(jCurrentTimeMillis, 1), 0L, 100L, TimeUnit.MILLISECONDS);
    }

    public static void updateDeviceId() {
        TTVideoEngineLog.d(TAG, "updateDeviceId:" + AppInfo.getDeviceId());
        checkDeviceId();
    }

    private static synchronized void updateSettingsWithDid() {
        if (sSettingEnable) {
            return;
        }
        sSettingEnable = true;
        SettingsHelper.helper().config().load(SettingsHelper.MODULE_ALL);
        SettingsManager.shareSettings().refresh();
    }
}
