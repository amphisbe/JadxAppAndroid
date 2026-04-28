package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.QgL;
import com.bytedance.sdk.openadsdk.core.settings.ys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends QgL {
    public ZAy() {
        super("tt_set_apm.prop", new QgL.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.settings.ZAy.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.QgL.ZAy
            public void ZAy() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.QgL.ZAy
            public void ed() {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.ys
    public void ZAy(JSONObject jSONObject) {
        ys.ZAy ZAy = ZAy();
        if (jSONObject.has("apm_url")) {
            ZAy.ZAy("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("perf_con_apm")) {
                    ZAy.ZAy("perf_con_apm", jSONObjectOptJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        ZAy.ZAy();
        pc();
    }
}
