package com.bytedance.sdk.openadsdk.GEA.JXf;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {

    public static class ZAy {
        public final String ZAy;
        public final JSONObject ed;

        public ZAy(String str, JSONObject jSONObject) {
            this.ZAy = str;
            this.ed = jSONObject;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("device_info");
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("gaid", com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed());
                    jSONObject.put("device_info", jSONObjectOptJSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static ed ZAy() {
        return pc.ZAy();
    }
}
