package com.bytedance.sdk.openadsdk.GEA.ZAy;

import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    public static void ZAy(final String str, final String str2, final int i7, final String str3) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(str, false, 10, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.GEA.ZAy.ys.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                jSONObject.put("error_msg", str3);
                return pc.ed().ZAy(str).ed(jSONObject.toString());
            }
        });
    }
}
