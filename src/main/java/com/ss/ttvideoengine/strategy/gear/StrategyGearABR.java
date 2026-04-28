package com.ss.ttvideoengine.strategy.gear;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VodSettings;
import com.ss.ttvideoengine.VodSettingsKey;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConfig;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class StrategyGearABR {
    public static final String ASSETS_PATH = "vod_settings/vod_gear_strategy_default.json";
    public static JSONObject sDefaultConfig;

    @NonNull
    public static synchronized JSONObject defaultConfig() {
        JSONObject jSONObject = sDefaultConfig;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            String str = read(BaseAppInfo.mContext.getAssets().open(ASSETS_PATH));
            if (!TextUtils.isEmpty(str)) {
                sDefaultConfig = new JSONObject(str);
            }
        } catch (IOException | JSONException e2) {
            e2.printStackTrace();
        }
        if (sDefaultConfig == null) {
            sDefaultConfig = new JSONObject();
        }
        return sDefaultConfig;
    }

    public static void initGlobalConfig() {
        GearStrategyConfig globalConfig = GearStrategy.getGlobalConfig();
        String vodString = VodSettings.getVodString(VodSettingsKey.KEY_VOD_GEAR_STRATEGY_CONFIG);
        if (vodString == null) {
            vodString = defaultConfig().optString(VodSettingsKey.KEY_VOD_GEAR_STRATEGY_CONFIG);
            e.s("initGlobalConfig using default config instead online. ", vodString, GearStrategy.TAG);
        } else {
            TTVideoEngineLog.d(GearStrategy.TAG, "initGlobalConfig using online config. ".concat(vodString));
        }
        String stringValue = globalConfig.getStringValue(3);
        if (TextUtils.isEmpty(vodString) || TextUtils.equals(stringValue, vodString)) {
            return;
        }
        globalConfig.setStringValue(3, vodString);
        GearStrategy.setGlobalConfig(globalConfig);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String read(java.io.InputStream r5) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2c
            r1.<init>()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2c
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
        La:
            int r2 = r5.read(r0)     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
            r3 = -1
            if (r2 == r3) goto L1a
            r3 = 0
            r1.write(r0, r3, r2)     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
            goto La
        L16:
            r0 = move-exception
            goto L31
        L18:
            r0 = move-exception
            goto L30
        L1a:
            java.lang.String r0 = "utf-8"
            java.lang.String r0 = r1.toString(r0)     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
            r5.close()     // Catch: java.io.IOException -> L23
        L23:
            r1.close()     // Catch: java.io.IOException -> L26
        L26:
            return r0
        L27:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L31
        L2c:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L30:
            throw r0     // Catch: java.lang.Throwable -> L16
        L31:
            if (r5 == 0) goto L36
            r5.close()     // Catch: java.io.IOException -> L36
        L36:
            if (r1 == 0) goto L3b
            r1.close()     // Catch: java.io.IOException -> L3b
        L3b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.strategy.gear.StrategyGearABR.read(java.io.InputStream):java.lang.String");
    }

    public static void startSpeedPredictor() {
        JSONObject vodJsonObject = VodSettings.getVodJsonObject(VodSettingsKey.KEY_VOD_GEAR_STRATEGY_CONFIG);
        if (vodJsonObject == null) {
            vodJsonObject = defaultConfig().optJSONObject(VodSettingsKey.KEY_VOD_GEAR_STRATEGY_CONFIG);
            TTVideoEngineLog.d(GearStrategy.TAG, "startSpeedPredictor using default config instead online. " + vodJsonObject);
        } else {
            TTVideoEngineLog.d(GearStrategy.TAG, "startSpeedPredictor using online config. " + vodJsonObject);
        }
        JSONObject jSONObjectOptJSONObject = vodJsonObject != null ? vodJsonObject.optJSONObject(VodSettingsKey.KEY_VOD_STRATEGY_SPEED_PREDICT_CONFIG) : null;
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("net_speed_abr_predict_type");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("test_speed_interval_ms");
            int iOptInt3 = jSONObjectOptJSONObject.optInt("is_report_speed_info");
            int iOptInt4 = jSONObjectOptJSONObject.optInt("report_speed_info_max_window_size");
            TTVideoEngine.setIntValue(1112, 1);
            TTVideoEngine.startSpeedPredictor(iOptInt, iOptInt2, iOptInt3, iOptInt4);
        }
    }

    public static void updateSRStrategyConfig(SRStrategyConfig sRStrategyConfig) {
        if (TextUtils.isEmpty(sRStrategyConfig.getExtraConfig())) {
            JSONObject vodJsonObject = VodSettings.getVodJsonObject(VodSettingsKey.KEY_VOD_GEAR_STRATEGY_CONFIG);
            if (vodJsonObject == null) {
                vodJsonObject = defaultConfig().optJSONObject(VodSettingsKey.KEY_VOD_GEAR_STRATEGY_CONFIG);
                TTVideoEngineLog.d(GearStrategy.TAG, "updateSRStrategyConfig using default config instead online. " + vodJsonObject);
            } else {
                TTVideoEngineLog.d(GearStrategy.TAG, "updateSRStrategyConfig using online config. " + vodJsonObject);
            }
            String strOptString = vodJsonObject != null ? vodJsonObject.optString(VodSettingsKey.KEY_VOD_SR_STRATEGY_EXTRA_CONFIG) : null;
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            sRStrategyConfig.setExtraConfig(strOptString);
        }
    }
}
