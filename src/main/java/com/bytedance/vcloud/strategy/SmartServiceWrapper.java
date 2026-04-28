package com.bytedance.vcloud.strategy;

import android.util.Log;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SmartServiceWrapper {
    private static final String LOG_TAG = "VCStrategy";
    private static final String SERVER_NAME = "vod_smart_speed";
    private SmartService mSmartServiceInstance;

    public Boolean configServer(String str) {
        SmartService commonService = SmartServiceManager.instance().getCommonService(SERVER_NAME);
        this.mSmartServiceInstance = commonService;
        if (commonService == null) {
            return Boolean.FALSE;
        }
        SmartServiceConfig smartServiceConfig = new SmartServiceConfig(SERVER_NAME);
        Map mapConfigMap = smartServiceConfig.configMap();
        mapConfigMap.put("engineType", "mlsdk");
        mapConfigMap.put("outputType", "regression");
        mapConfigMap.put("packageUrl", str);
        this.mSmartServiceInstance.configService(smartServiceConfig);
        return Boolean.TRUE;
    }

    public int getIntelligentInput(JSONObject jSONObject, SmartInputData smartInputData) {
        Map mapInputMap = smartInputData.inputMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (!(obj instanceof JSONArray) || ((JSONArray) obj).length() <= 0) {
                    mapInputMap.put(next, obj);
                } else {
                    mapInputMap.put(next, jsonArray2FloatArray((JSONArray) obj));
                }
            }
            return 0;
        } catch (JSONException unused) {
            return -1;
        }
    }

    public float getLastResult() {
        SmartOutputData smartOutputDataLastResult;
        SmartService smartService = this.mSmartServiceInstance;
        if (smartService == null || !smartService.isEnvReady() || (smartOutputDataLastResult = this.mSmartServiceInstance.lastResult()) == null || !smartOutputDataLastResult.success() || smartOutputDataLastResult.getValue() == null) {
            return -1.0f;
        }
        return smartOutputDataLastResult.getValue().floatValue();
    }

    public float[] jsonArray2FloatArray(JSONArray jSONArray) {
        float[] fArr = new float[jSONArray.length()];
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            fArr[i7] = (float) jSONArray.optDouble(i7, 0.0d);
        }
        return fArr;
    }

    public float parseIntelligentInputFromJson(JSONObject jSONObject, String str) {
        try {
            return (float) jSONObject.getDouble(str);
        } catch (JSONException unused) {
            return 0.0f;
        }
    }

    public float predictSmartSlice(JSONObject jSONObject) {
        SmartInputData smartInputData = new SmartInputData();
        if (-1 == getIntelligentInput(jSONObject, smartInputData)) {
            Log.d(LOG_TAG, "getIntelligentInput failed");
            return -1.0f;
        }
        SmartService smartService = this.mSmartServiceInstance;
        if (smartService == null) {
            if (smartService == null) {
                Log.d(LOG_TAG, "mSmartServiceInstance is null");
                return -1.0f;
            }
            Log.d(LOG_TAG, "mSmartServiceInstance is not ready");
            return -1.0f;
        }
        SmartOutputData smartOutputDataRunSync = smartService.runSync(smartInputData);
        if (smartOutputDataRunSync == null || !smartOutputDataRunSync.success() || smartOutputDataRunSync.getValue() == null) {
            return -1.0f;
        }
        return smartOutputDataRunSync.getValue().floatValue();
    }

    public void preloadEnv() {
        SmartService smartService = this.mSmartServiceInstance;
        if (smartService != null) {
            smartService.preloadEnv();
        }
    }
}
