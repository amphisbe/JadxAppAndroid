package com.ss.ttvideoengine.setting;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.vodsetting.BuildConfig;
import com.bytedance.vodsetting.ConfigEnv;
import com.bytedance.vodsetting.Module;
import com.bytedance.vodsetting.NetInterface;
import com.bytedance.vodsetting.SettingsListener;
import com.bytedance.vodsetting.SettingsManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.AppInfo;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.InfoWrapper;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.configcenter.ConfigCenter;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.portrait.PortraitEngine;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.utils.DeviceUtil;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes4.dex */
public class SettingsHelper {
    public static int HARDWARE_CONFIG_SETTINGS = 3;
    public static int HARDWARE_CONFIG_VIDEO_MODEL = 2;
    public static String MODULE_ALL = "all";
    public static String MODULE_BIZ_PORTRAIT = "biz_portrait";
    public static String MODULE_MDL = "mdl";
    public static String MODULE_VOD = "vod";
    private static final String TAG = "VodSettings";
    private Context mContext;
    private boolean mDebug;
    private String mDeviceId;
    private int mEnable;
    private final ReentrantReadWriteLock mListenerLock;
    private final ArrayList<ISettingsListener> mListeners;
    private String mMdlVersion;
    private TTVNetClient mNetClient;
    private final List<TTVNetClient> mNetClients;
    private String mPlayerVersion;
    private final SettingsManager mSettingsManager;
    private JSONObject mVodCustomJSONObject;
    public static String REGION_CN = ConfigEnv.REGION_CN;
    public static String REGION_US = ConfigEnv.REGION_US;
    public static String REGION_SG = ConfigEnv.REGION_SG;

    public static class HelperHolder {
        private static final SettingsHelper Instance = new SettingsHelper();

        private HelperHolder() {
        }
    }

    public static class MyListener implements SettingsListener {
        private MyListener() {
        }

        @Override // com.bytedance.vodsetting.SettingsListener
        public void onNotify(String str, int i7) {
            JSONObject jsonObject = HelperHolder.Instance.getJsonObject(str);
            if (jsonObject != null) {
                StrategyHelper.helper().getCenter().setSettingsInfo(str, jsonObject.toString());
                PortraitEngine.getInstance().updateLabelBySettings(str, jsonObject.toString());
                if (str.equals("vod") || str.equals(Module.MDL)) {
                    ConfigCenter.getInstance().updateVodSettings(str, jsonObject);
                }
            }
            SettingsHelper.helper()._notifyListener(str, i7);
        }
    }

    private String _mdlVersion() {
        if (this.mMdlVersion == null) {
            this.mMdlVersion = DataLoaderHelper.getDataLoader().getStringValue(6);
        }
        return this.mMdlVersion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _notifyListener(String str, int i7) {
        this.mListenerLock.readLock().lock();
        ArrayList<ISettingsListener> arrayList = new ArrayList(this.mListeners);
        this.mListenerLock.readLock().unlock();
        for (ISettingsListener iSettingsListener : arrayList) {
            if (i7 == 1000 && str == MODULE_BIZ_PORTRAIT) {
                iSettingsListener.onNotify(1);
            }
        }
    }

    private String _playerVersion() {
        if (this.mPlayerVersion == null) {
            this.mPlayerVersion = TTPlayerConfiger.getValue(14, "");
        }
        return this.mPlayerVersion;
    }

    private String _sdkVersion() {
        return "1.10.172.31-standard";
    }

    private String _settingsVersion() {
        return BuildConfig.VERSION_NAME;
    }

    private String _strategyVersion() {
        return "3.148.1";
    }

    private void addDeviceInfo(Map<String, Object> map) {
        Context context = this.mContext;
        if (context != null) {
            map.put("player_unique_id", TTVideoEngine.getEngineUniqueId(context));
        }
    }

    private void addLicenseInfo(Map<String, Object> map) {
        List<String> licenseIds = InfoWrapper.getLicenseIds();
        if (licenseIds == null || licenseIds.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < licenseIds.size(); i7++) {
            String str = licenseIds.get(i7);
            if (i7 != 0) {
                sb2.append(",");
            }
            sb2.append(str);
        }
        map.put("volc_license_ids", sb2);
    }

    private void addSignatureInfo(Map<String, Object> map) {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        String strMd5 = TTHelper.md5(context.getPackageName());
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String signature = getSignature(strMd5, jCurrentTimeMillis);
        map.put("bundle_id", strMd5);
        map.put(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(jCurrentTimeMillis));
        map.put(InAppPurchaseMetaData.KEY_SIGNATURE, signature);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String buildURLString(String str, Map<String, String> map) {
        if (str == null || map == null || map.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }

    private String getSignature(String str, long j) {
        StringBuilder sbC = AbstractC4428f.c(str, "&");
        sbC.append(BaseAppInfo.mAppID);
        sbC.append("&");
        sbC.append(this.mDeviceId);
        sbC.append("&");
        sbC.append(DeviceUtil.getDeviceModel().toLowerCase());
        sbC.append("&");
        sbC.append(j);
        return TTHelper.hmacSha1(sbC.toString());
    }

    public static SettingsHelper helper() {
        return HelperHolder.Instance;
    }

    public void addListener(SettingsListener settingsListener) {
        this.mSettingsManager.addListener(settingsListener);
    }

    public SettingsHelper config() {
        if (!TextUtils.isEmpty(BaseAppInfo.mRegion)) {
            if (BaseAppInfo.mRegion.equals("china")) {
                ConfigEnv.setRegion(ConfigEnv.REGION_CN);
            } else if (BaseAppInfo.mRegion.equals(AppInfo.APP_REGION_SINGAPORE)) {
                ConfigEnv.setRegion(ConfigEnv.REGION_SG);
            } else {
                ConfigEnv.setRegion(BaseAppInfo.mRegion);
            }
        }
        this.mDeviceId = AppInfo.getDeviceId();
        HashMap map = new HashMap();
        map.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, Integer.valueOf(BaseAppInfo.mAppID));
        map.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, BaseAppInfo.mAppName);
        map.put("device_id", this.mDeviceId);
        map.put("app_channel", BaseAppInfo.mAppChannel);
        map.put("app_version", BaseAppInfo.mAppVersion);
        addSignatureInfo(map);
        addDeviceInfo(map);
        ConfigEnv.setAppInfo(map);
        HashMap map2 = new HashMap();
        map2.put("ttsdk_version", InfoWrapper.getTTSDKVersion());
        addLicenseInfo(map2);
        map2.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, _sdkVersion());
        map2.put(TTVideoEngineInterface.PLAY_API_KEY_PLAYERVERSION, _playerVersion());
        map2.put("st_version", _strategyVersion());
        map2.put("settings_version", _settingsVersion());
        ConfigEnv.setSDKInfo(map2);
        return this;
    }

    @Nullable
    public JSONObject getJsonObject(String str) {
        if (this.mEnable == 0) {
            return null;
        }
        if (TextUtils.equals(str, MODULE_VOD)) {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.mVodCustomJSONObject;
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                } finally {
                }
            }
        }
        return this.mSettingsManager.getJsonObject(str);
    }

    public int getMDLInt(String str, int i7) {
        return this.mEnable == 0 ? i7 : this.mSettingsManager.getInt(Module.MDL, str, i7);
    }

    public JSONObject getMDLJsonObject(String str) {
        if (this.mEnable == 0) {
            return null;
        }
        return this.mSettingsManager.getJsonObject(Module.MDL, str);
    }

    public long getMDLLong(String str, long j) {
        return this.mEnable == 0 ? j : this.mSettingsManager.getLong(Module.MDL, str, j);
    }

    public String getMDLString(String str, String str2) {
        return this.mEnable == 0 ? str2 : this.mSettingsManager.getString(Module.MDL, str, str2);
    }

    public int getVodInt(String str, int i7) {
        if (this.mEnable == 0) {
            return i7;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.mVodCustomJSONObject;
                if (jSONObject == null) {
                    return this.mSettingsManager.getInt("vod", str, i7);
                }
                return jSONObject.optInt(str, i7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JSONArray getVodJsonArray(String str) {
        if (this.mEnable == 0) {
            return null;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.mVodCustomJSONObject;
                if (jSONObject == null) {
                    return this.mSettingsManager.getVodJsonArray(str);
                }
                return jSONObject.optJSONArray(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JSONObject getVodJsonObject(String str) {
        if (this.mEnable == 0) {
            return null;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.mVodCustomJSONObject;
                if (jSONObject == null) {
                    return this.mSettingsManager.getJsonObject("vod", str);
                }
                return jSONObject.optJSONObject(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getVodLong(String str, long j) {
        if (this.mEnable == 0) {
            return j;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.mVodCustomJSONObject;
                if (jSONObject == null) {
                    return this.mSettingsManager.getLong("vod", str, j);
                }
                return jSONObject.optLong(str, j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getVodString(String str, String str2) {
        if (this.mEnable == 0) {
            return str2;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = this.mVodCustomJSONObject;
                if (jSONObject == null) {
                    return this.mSettingsManager.getString("vod", str, str2);
                }
                return jSONObject.optString(str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SettingsHelper load(String str) {
        SettingsManager settingsManager;
        if (this.mEnable != 0 && this.mContext != null && (settingsManager = this.mSettingsManager) != null) {
            settingsManager.loadLocalAndRefresh(str, true);
        }
        return this;
    }

    public SettingsHelper loadMDLCache() {
        SettingsManager settingsManager;
        if (this.mContext != null && (settingsManager = this.mSettingsManager) != null) {
            settingsManager.loadLocal(2);
        }
        return this;
    }

    public void removeListener(ISettingsListener iSettingsListener) {
        if (iSettingsListener == null) {
            return;
        }
        this.mListenerLock.writeLock().lock();
        this.mListeners.remove(iSettingsListener);
        this.mListenerLock.writeLock().unlock();
    }

    public SettingsHelper setContext(Context context) {
        this.mContext = context;
        SettingsManager settingsManager = this.mSettingsManager;
        if (settingsManager != null) {
            settingsManager.setContext(context);
            this.mSettingsManager.setDebug(this.mDebug);
            this.mSettingsManager.setNet(new NetInterface() { // from class: com.ss.ttvideoengine.setting.SettingsHelper.1
                @Override // com.bytedance.vodsetting.NetInterface
                public void cancel() {
                    ArrayList arrayList;
                    synchronized (SettingsHelper.this.mNetClients) {
                        arrayList = new ArrayList(SettingsHelper.this.mNetClients);
                        SettingsHelper.this.mNetClients.clear();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((TTVNetClient) it.next()).cancel();
                    }
                    arrayList.clear();
                }

                @Override // com.bytedance.vodsetting.NetInterface
                public void start(String str, Map<String, String> map, final NetInterface.CompletionListener completionListener) {
                    String strBuildURLString = SettingsHelper.this.buildURLString(str, map);
                    TTVideoEngineLog.d(SettingsHelper.TAG, "setting query " + strBuildURLString);
                    final TTHTTPNetwork tTHTTPNetwork = new TTHTTPNetwork();
                    synchronized (SettingsHelper.this.mNetClients) {
                        try {
                            if (!SettingsHelper.this.mNetClients.contains(tTHTTPNetwork)) {
                                SettingsHelper.this.mNetClients.add(tTHTTPNetwork);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    tTHTTPNetwork.startTask(strBuildURLString, null, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.setting.SettingsHelper.1.1
                        @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                        public void onCompletion(JSONObject jSONObject, Error error) {
                            TTVideoEngineLog.d(SettingsHelper.TAG, "setting result " + jSONObject);
                            SettingsHelper.this.mNetClients.remove(tTHTTPNetwork);
                            if (error == null) {
                                if (jSONObject != null) {
                                    completionListener.onCompletion(jSONObject, null);
                                }
                            } else {
                                completionListener.onCompletion(null, new Error(" fail. info: " + error));
                            }
                        }
                    });
                }
            });
        }
        return this;
    }

    public void setDebug(boolean z3) {
        this.mDebug = z3;
    }

    public void setEnable(int i7) {
        this.mEnable = i7;
        if (ConfigEnv.getRegion() != null) {
            config().load(MODULE_ALL);
        }
    }

    public void setEnableNotLoad(int i7) {
        this.mEnable = i7;
    }

    public void setNetClient(TTVNetClient tTVNetClient) {
        synchronized (this) {
            this.mNetClient = tTVNetClient;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public SettingsHelper setRegionHost(int i7, String str) {
        switch (i7) {
            case 116:
                ConfigEnv.setHostForCN(str);
                return this;
            case 117:
                ConfigEnv.setHostForSG(str);
                return this;
            case 118:
                ConfigEnv.setHostForUS(str);
                return this;
            default:
                return this;
        }
    }

    public void setVodCustomJSONObject(JSONObject jSONObject) {
        synchronized (this) {
            this.mVodCustomJSONObject = jSONObject;
        }
    }

    public SettingsManager settings() {
        return this.mSettingsManager;
    }

    private SettingsHelper() {
        this.mContext = null;
        this.mPlayerVersion = null;
        this.mMdlVersion = null;
        this.mDebug = false;
        this.mEnable = 0;
        this.mNetClient = null;
        this.mNetClients = Collections.synchronizedList(new ArrayList());
        this.mListenerLock = new ReentrantReadWriteLock();
        this.mListeners = new ArrayList<>();
        SettingsManager settingsManagerShareSettings = SettingsManager.shareSettings();
        this.mSettingsManager = settingsManagerShareSettings;
        settingsManagerShareSettings.addListener(new MyListener());
    }

    public void addListener(ISettingsListener iSettingsListener) {
        if (iSettingsListener == null) {
            return;
        }
        this.mListenerLock.writeLock().lock();
        this.mListeners.add(iSettingsListener);
        this.mListenerLock.writeLock().unlock();
    }
}
