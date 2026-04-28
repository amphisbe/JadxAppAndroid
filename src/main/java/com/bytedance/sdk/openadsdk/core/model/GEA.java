package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GEA {
    private final int ZAy;
    private final int ed;

    public GEA(JSONObject jSONObject) {
        this.ZAy = jSONObject.optInt("auto_click", 0);
        this.ed = jSONObject.optInt("hidden_bar", 0);
    }

    public JSONObject JXf() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i7 = this.ZAy;
            if (i7 == 1) {
                jSONObject.put("auto_click", i7);
            }
            if (this.ed == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public int ZAy() {
        return this.ZAy;
    }

    public boolean ed() {
        return this.ed == 1;
    }

    public static boolean ZAy(hjQ hjq) {
        if (hjq == null || !hjq.EuA() || hjq.WM() == null) {
            return false;
        }
        return hjq.WM().ed();
    }
}
