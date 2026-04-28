package com.ss.ttvideoengine.selector.strategy;

import Z1.a;
import android.text.TextUtils;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class GearStrategyConfig {
    private String mParsedStrategyConfigString;
    private IGearStrategyListener mGearStrategyListener = null;
    private Object mUserData = null;
    private String mExtraConfig = "";
    private final Map<Integer, Object> mConfigValue = a.s();
    private final Map<String, String> mParam = new HashMap();

    public double getDoubleValue(int i7) {
        return getDoubleValue(i7, -1.0d);
    }

    public String getExtraConfig() {
        return this.mExtraConfig;
    }

    public float getFloatValue(int i7) {
        return getFloatValue(i7, -1.0f);
    }

    public IGearStrategyListener getGearStrategyListener() {
        return this.mGearStrategyListener;
    }

    public int getIntValue(int i7) {
        return getIntValue(i7, -1);
    }

    public <T> T getObjectValue(int i7) {
        return (T) getObjectValue(i7, null);
    }

    public Map<String, String> getParam() {
        return this.mParam;
    }

    public String getStringValue(int i7) {
        return getStringValue(i7, null);
    }

    public Object getUserData() {
        return this.mUserData;
    }

    public void parse() {
        JSONObject jSONObjectOptJSONObject = null;
        String stringValue = getStringValue(3, null, false);
        if (TextUtils.isEmpty(stringValue)) {
            return;
        }
        synchronized (GearStrategyConfig.class) {
            try {
                GearStrategyConfig globalConfig = GearStrategy.getGlobalConfig();
                if (stringValue != null && TextUtils.equals(stringValue, globalConfig.mParsedStrategyConfigString)) {
                    TTVideoEngineLog.d(GearStrategy.TAG, "global parsed already");
                    return;
                }
                if (TextUtils.equals(this.mParsedStrategyConfigString, stringValue)) {
                    TTVideoEngineLog.d(GearStrategy.TAG, "parsed already");
                    return;
                }
                this.mParsedStrategyConfigString = stringValue;
                try {
                    jSONObjectOptJSONObject = new JSONObject(stringValue).optJSONObject(GearStrategyConsts.GEAR_STRATEGY_CONFIG_NAME);
                    TTVideoEngineLog.d(GearStrategy.TAG, "parse success " + stringValue);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    TTVideoEngineLog.d(GearStrategy.TAG, "parse error " + stringValue);
                }
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                if (jSONObjectOptJSONObject.has(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_TYPE)) {
                    setIntValue(1, jSONObjectOptJSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_TYPE, -1));
                }
                if (jSONObjectOptJSONObject.has(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_MODULE)) {
                    setIntValue(2, jSONObjectOptJSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_STRATEGY_MODULE, -1));
                }
                if (jSONObjectOptJSONObject.has("switch_cs_model")) {
                    setIntValue(44, jSONObjectOptJSONObject.optInt("switch_cs_model", 1));
                }
                if (jSONObjectOptJSONObject.has("fixed_level")) {
                    setIntValue(45, jSONObjectOptJSONObject.optInt("fixed_level", 2));
                }
                if (jSONObjectOptJSONObject.has("startup_model")) {
                    setIntValue(46, jSONObjectOptJSONObject.optInt("startup_model", 0));
                }
                if (jSONObjectOptJSONObject.has("startup_bandwidth_parameter")) {
                    setFloatValue(47, TTHelper.safeParseFloat(jSONObjectOptJSONObject, "startup_bandwidth_parameter", 0.9f));
                }
                if (jSONObjectOptJSONObject.has("startup_first_param_str")) {
                    setDoubleValue(48, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_first_param_str", 0.0d));
                }
                if (jSONObjectOptJSONObject.has("startup_second_param_str")) {
                    setDoubleValue(49, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_second_param_str", 2.67952228E-5d));
                }
                if (jSONObjectOptJSONObject.has("startup_third_param_str")) {
                    setDoubleValue(50, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_third_param_str", 0.151840652d));
                }
                if (jSONObjectOptJSONObject.has("startup_fourth_param_str")) {
                    setDoubleValue(51, TTHelper.safeParseDouble(jSONObjectOptJSONObject, "startup_fourth_param_str", 69.0106422d));
                }
                if (jSONObjectOptJSONObject.has("startup_use_cache")) {
                    setIntValue(52, jSONObjectOptJSONObject.optInt("startup_use_cache", 0));
                }
                if (jSONObjectOptJSONObject.has("flow_json")) {
                    setStringValue(53, jSONObjectOptJSONObject.optString("flow_json"));
                }
                if (jSONObjectOptJSONObject.has("preload_json")) {
                    setStringValue(54, jSONObjectOptJSONObject.optString("preload_json"));
                }
                if (jSONObjectOptJSONObject.has("startup_json")) {
                    setStringValue(55, jSONObjectOptJSONObject.optString("startup_json"));
                }
                if (jSONObjectOptJSONObject.has("abr_pool_enable")) {
                    setIntValue(56, jSONObjectOptJSONObject.optInt("abr_pool_enable", 0));
                }
                if (jSONObjectOptJSONObject.has("startup_algo_type")) {
                    setIntValue(16, jSONObjectOptJSONObject.optInt("startup_algo_type", 0));
                }
                if (jSONObjectOptJSONObject.has("startup_speed_type")) {
                    setIntValue(9, jSONObjectOptJSONObject.optInt("startup_speed_type", 4));
                }
                if (jSONObjectOptJSONObject.has("wifi_default_resolution_index")) {
                    setIntValue(17, jSONObjectOptJSONObject.optInt("wifi_default_resolution_index", -1));
                }
                if (jSONObjectOptJSONObject.has("wifi_max_resolution_index")) {
                    setIntValue(21, jSONObjectOptJSONObject.optInt("wifi_max_resolution_index", -1));
                }
                if (jSONObjectOptJSONObject.has("cellular_max_resolution_index")) {
                    setIntValue(19, jSONObjectOptJSONObject.optInt("cellular_max_resolution_index", -1));
                }
                if (jSONObjectOptJSONObject.has("wifi_default_resolution_quality")) {
                    setStringValue(18, jSONObjectOptJSONObject.optString("wifi_default_resolution_quality"));
                }
                if (jSONObjectOptJSONObject.has("wifi_max_resolution_quality")) {
                    setStringValue(22, jSONObjectOptJSONObject.optString("wifi_max_resolution_quality"));
                }
                if (jSONObjectOptJSONObject.has("cellular_max_resolution_quality")) {
                    setStringValue(20, jSONObjectOptJSONObject.optString("cellular_max_resolution_quality"));
                }
                if (jSONObjectOptJSONObject.has("startup_narrow_screen_use_width")) {
                    setIntValue(31, jSONObjectOptJSONObject.optInt("startup_narrow_screen_use_width", 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public GearStrategyConfig setDoubleValue(int i7, double d9) {
        this.mConfigValue.put(Integer.valueOf(i7), Double.valueOf(d9));
        return this;
    }

    public GearStrategyConfig setExtraConfig(String str) {
        this.mExtraConfig = str;
        return this;
    }

    public GearStrategyConfig setFloatValue(int i7, float f5) {
        this.mConfigValue.put(Integer.valueOf(i7), Float.valueOf(f5));
        return this;
    }

    public GearStrategyConfig setGearStrategyListener(IGearStrategyListener iGearStrategyListener) {
        this.mGearStrategyListener = iGearStrategyListener;
        return this;
    }

    public GearStrategyConfig setIntValue(int i7, int i9) {
        this.mConfigValue.put(Integer.valueOf(i7), Integer.valueOf(i9));
        return this;
    }

    public GearStrategyConfig setIntValueIfNotExist(int i7, int i9) {
        if (!this.mConfigValue.containsKey(Integer.valueOf(i7))) {
            this.mConfigValue.put(Integer.valueOf(i7), Integer.valueOf(i9));
        }
        return this;
    }

    public GearStrategyConfig setObjectValue(int i7, Object obj) {
        this.mConfigValue.put(Integer.valueOf(i7), obj);
        return this;
    }

    public GearStrategyConfig setObjectValueIfNotExist(int i7, Object obj) {
        if (!this.mConfigValue.containsKey(Integer.valueOf(i7))) {
            this.mConfigValue.put(Integer.valueOf(i7), obj);
        }
        return this;
    }

    public GearStrategyConfig setStringValue(int i7, String str) {
        this.mConfigValue.put(Integer.valueOf(i7), str);
        return this;
    }

    public GearStrategyConfig setStringValueIfNotExist(int i7, String str) {
        if (!this.mConfigValue.containsKey(Integer.valueOf(i7))) {
            this.mConfigValue.put(Integer.valueOf(i7), str);
        }
        return this;
    }

    public GearStrategyConfig setUserData(Object obj) {
        this.mUserData = obj;
        return this;
    }

    public double getDoubleValue(int i7, double d9) {
        return getDoubleValue(i7, d9, true);
    }

    public float getFloatValue(int i7, float f5) {
        return getFloatValue(i7, f5, true);
    }

    public int getIntValue(int i7, int i9) {
        return getIntValue(i7, i9, true);
    }

    public <T> T getObjectValue(int i7, T t10) {
        return (T) getObjectValue(i7, t10, true);
    }

    public String getStringValue(int i7, String str) {
        return getStringValue(i7, str, true);
    }

    public double getDoubleValue(int i7, double d9, boolean z3) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i7));
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        return (!z3 || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? d9 : globalConfig.getDoubleValue(i7, d9, false);
    }

    public float getFloatValue(int i7, float f5, boolean z3) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i7));
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        return (!z3 || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? f5 : globalConfig.getFloatValue(i7, f5, false);
    }

    public int getIntValue(int i7, int i9, boolean z3) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i7));
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return (!z3 || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? i9 : globalConfig.getIntValue(i7, i9, false);
    }

    public <T> T getObjectValue(int i7, T t10, boolean z3) {
        GearStrategyConfig globalConfig;
        T t11 = (T) this.mConfigValue.get(Integer.valueOf(i7));
        return t11 != null ? t11 : (!z3 || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? t10 : (T) globalConfig.getObjectValue(i7, t10, false);
    }

    public String getStringValue(int i7, String str, boolean z3) {
        GearStrategyConfig globalConfig;
        Object obj = this.mConfigValue.get(Integer.valueOf(i7));
        if (obj instanceof String) {
            return (String) obj;
        }
        return (!z3 || (globalConfig = GearStrategy.getGlobalConfig()) == this) ? str : globalConfig.getStringValue(i7, str, false);
    }
}
