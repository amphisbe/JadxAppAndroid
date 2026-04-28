package com.pandora.common.applog;

import M4.l;
import Z1.a;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.ILogger;
import com.bytedance.applog.InitConfig;
import com.bytedance.vodsetting.Module;
import com.pandora.vod.VodSDK;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AppLogWrapper {
    private static final String BYTE_PLUS_LIVE_APPID = "500808";
    private static final String SECOND_APP_ID_KEY = "second_appid";
    private static final String SECOND_APP_NAME_KEY = "second_appname";
    private static final String SECOND_APP_PREFIX = "second_app_";
    private static final String SECOND_APP_PRODUCT_TYPE_KEY = "product_type";
    private static final String SECOND_APP_SPECIAL_KEY = "params_for_special";
    private static final String SECOND_APP_VALUE = "second_app";
    private static final String TAG = "AppLogWrapper";
    private static final String TTSDK_TOB_CUSTOM = "ttsdk_tob_custom";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f30576a = 0;
    private static Object iDataObserver;
    private static IAppLogInstance mBytePlusAppLogInstance;
    private static IAppLogInstance sAppLogInstance;
    private static final HashMap<String, Object> mLogObject = new HashMap<>();
    private static Object mCustomLogLock = new Object();
    private static JSONObject mCustomLogJsonObject = new JSONObject();

    private static JSONObject addCustomLog(JSONObject jSONObject) {
        JSONObject jSONObject2 = mCustomLogJsonObject;
        if (jSONObject2 != null && jSONObject2.length() > 0 && jSONObject != null) {
            try {
                jSONObject.put(TTSDK_TOB_CUSTOM, mCustomLogJsonObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    private static void addEventCache(String str, JSONObject jSONObject) {
        HashMap<String, Object> map = mLogObject;
        synchronized (map) {
            try {
                ArrayList arrayList = (ArrayList) map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(jSONObject);
                map.put(str, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void addVersionInfo() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        if (iAppLogInstance != null) {
            iAppLogInstance.setHeaderInfo("ttsdk_version", "1.42.300.1");
        }
        IAppLogInstance iAppLogInstance2 = mBytePlusAppLogInstance;
        if (iAppLogInstance2 != null) {
            iAppLogInstance2.setHeaderInfo("ttsdk_version", "1.42.300.1");
        }
        l.f(TAG, "ttsdk_version 1.42.300.1");
    }

    public static IAppLogInstance createAppLogInstance(Context context, String str, String str2, String str3, boolean z3, boolean z7) {
        InitConfig initConfig = new InitConfig(str, str3);
        initConfig.setUriConfig(AppLogParams.getUriConfig(str2));
        initConfig.setAutoStart(z3);
        initConfig.setMacEnable(false);
        initConfig.setGaidEnabled(false);
        if (z7) {
            l.f(TAG, "init security deviceId");
            initConfig.setImeiEnable(false);
            initConfig.setAndroidIdEnabled(false);
            initConfig.setOaidEnabled(false);
            initConfig.setIccIdEnabled(false);
            initConfig.setSerialNumberEnable(false);
        }
        initConfig.setLogger(new ILogger() { // from class: com.pandora.common.applog.AppLogWrapper.2
            @Override // com.bytedance.applog.ILogger
            public void log(String str4, Throwable th) {
                l.f(AppLogWrapper.TAG, "AppLogWrapper,AppLog------->:" + str4);
                if (th == null || ((l.f5691a >> 1) & 1) != 1) {
                    return;
                }
                th.printStackTrace();
            }
        });
        IAppLogInstance iAppLogInstanceNewInstance = AppLog.newInstance();
        iAppLogInstanceNewInstance.addDataObserver((IDataObserver) dataObserverInstance());
        if (z7) {
            iAppLogInstanceNewInstance.setClipboardEnabled(false);
        }
        iAppLogInstanceNewInstance.init(context, initConfig);
        if (z7) {
            iAppLogInstanceNewInstance.setForbidReportPhoneDetailInfo(true);
        }
        return iAppLogInstanceNewInstance;
    }

    private static synchronized Object dataObserverInstance() {
        try {
            if (iDataObserver == null) {
                iDataObserver = new IDataObserver() { // from class: com.pandora.common.applog.AppLogWrapper.1
                    @Override // com.bytedance.applog.IDataObserver
                    public void onAbVidsChange(String str, String str2) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onIdLoaded(String str, String str2, String str3) {
                        l.f(AppLogWrapper.TAG, "onIdLoaded");
                        AppLogWrapper.updateDeviceID(AppLogWrapper.getDid());
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onRemoteAbConfigGet(boolean z3, JSONObject jSONObject) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onRemoteConfigGet(boolean z3, JSONObject jSONObject) {
                    }

                    @Override // com.bytedance.applog.IDataObserver
                    public void onRemoteIdGet(boolean z3, String str, String str2, String str3, String str4, String str5, String str6) {
                        l.f(AppLogWrapper.TAG, "onRemoteIdGet");
                        AppLogWrapper.updateDeviceID(AppLogWrapper.getDid());
                    }
                };
            }
        } catch (Throwable th) {
            throw th;
        }
        return iDataObserver;
    }

    public static IAppLogInstance getAppLogInstance() {
        return sAppLogInstance;
    }

    public static String getDid() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        return iAppLogInstance == null ? "" : iAppLogInstance.getDid();
    }

    public static String getUserUniqueID() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        return iAppLogInstance == null ? "" : iAppLogInstance.getUserUniqueID();
    }

    public static void init(Context context, String str, String str2, String str3, boolean z3, boolean z7) {
        if (sAppLogInstance != null) {
            l.f(TAG, "already init");
            return;
        }
        sAppLogInstance = createAppLogInstance(context, str, str2, str3, z7, z3);
        InitConfig initConfig = new InitConfig(BYTE_PLUS_LIVE_APPID, str3);
        initConfig.setUriConfig(AppLogParams.getUriConfig(str2));
        initConfig.setAutoStart(true);
        initConfig.setMacEnable(false);
        initConfig.setGaidEnabled(false);
        if (z3) {
            l.f(TAG, "init security deviceId");
            initConfig.setImeiEnable(false);
            initConfig.setAndroidIdEnabled(false);
            initConfig.setOaidEnabled(false);
            initConfig.setIccIdEnabled(false);
            initConfig.setSerialNumberEnable(false);
        }
        IAppLogInstance iAppLogInstanceNewInstance = AppLog.newInstance();
        mBytePlusAppLogInstance = iAppLogInstanceNewInstance;
        iAppLogInstanceNewInstance.init(context, initConfig);
        if (z3) {
            mBytePlusAppLogInstance.setClipboardEnabled(false);
        }
        if (z3) {
            mBytePlusAppLogInstance.setForbidReportPhoneDetailInfo(true);
        }
        mBytePlusAppLogInstance.setHeaderInfo("ttsdk_appid", str);
        addVersionInfo();
        uploadCacheLog();
    }

    public static boolean onBDUploaderEventV3(String str, JSONObject jSONObject) {
        if (sAppLogInstance == null) {
            l.j("onBDUploaderEventV3 but not init");
            return false;
        }
        l.f(TAG, "onBDUploaderEventV3 " + str + " " + jSONObject);
        sAppLogInstance.onEventV3(str, jSONObject);
        return true;
    }

    public static boolean onEventV3(String str, JSONObject jSONObject) {
        if (sAppLogInstance == null) {
            addEventCache(str, jSONObject);
            l.j("onEventV3 but not init");
            return false;
        }
        l.f(Module.UPLOAD, "onEventV3 " + str + " " + jSONObject);
        onInternalEventV3(str, jSONObject, "159973", "159973", str);
        return true;
    }

    public static void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4) {
        JSONObject jSONObjectAddCustomLog;
        if (sAppLogInstance == null) {
            return;
        }
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            l.j("both second appid and second app name is empty");
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strL = a.l(SECOND_APP_PREFIX, str);
        synchronized (mCustomLogLock) {
            jSONObjectAddCustomLog = addCustomLog(jSONObject);
        }
        mBytePlusAppLogInstance.onEventV3(str, jSONObjectAddCustomLog);
        l.f(TAG, "onEventV3：" + strL + "，" + jSONObjectAddCustomLog);
    }

    public static void setAppLogCustomData(JSONObject jSONObject) {
        synchronized (mCustomLogLock) {
            mCustomLogJsonObject = jSONObject;
        }
    }

    public static void setAppLogInstance(IAppLogInstance iAppLogInstance) {
        l.f(TAG, "setAppLogInstance " + iAppLogInstance);
        sAppLogInstance = iAppLogInstance;
        if (iAppLogInstance != null && TextUtils.isEmpty(iAppLogInstance.getAppId())) {
            sAppLogInstance.addDataObserver((IDataObserver) dataObserverInstance());
        }
        addVersionInfo();
        uploadCacheLog();
    }

    public static void start() {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        if (iAppLogInstance == null) {
            l.j("sAppLogInstance is null, call init first!");
        } else {
            iAppLogInstance.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateDeviceID(String str) {
        l.f(TAG, "updateDeviceID:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            VodSDK.class.getMethod("updateDeviceID", String.class).invoke(VodSDK.class, str);
        } catch (Exception e2) {
            l.f(TAG, "updateDeviceID " + e2);
            e2.printStackTrace();
        }
    }

    public static boolean upload(String str, JSONObject jSONObject) {
        IAppLogInstance iAppLogInstance = sAppLogInstance;
        if (iAppLogInstance != null) {
            iAppLogInstance.onMiscEvent(str, jSONObject);
            return true;
        }
        addEventCache(str, jSONObject);
        l.j("upload but not init");
        return false;
    }

    private static void uploadCacheLog() {
        if (sAppLogInstance == null) {
            return;
        }
        HashMap<String, Object> map = mLogObject;
        synchronized (map) {
            try {
                for (String str : map.keySet()) {
                    ArrayList arrayList = (ArrayList) mLogObject.get(str);
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        upload(str, (JSONObject) arrayList.get(i7));
                    }
                }
                mLogObject.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
