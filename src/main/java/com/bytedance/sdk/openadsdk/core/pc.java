package com.bytedance.sdk.openadsdk.core;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, int i7, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i7);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str, "convert_track", jSONObject);
    }
}
