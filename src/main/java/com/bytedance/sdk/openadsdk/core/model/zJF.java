package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class zJF {
    private String JXf = "Next Ad";
    private int ZAy;
    private int ed;

    public int JXf() {
        return this.ZAy;
    }

    public int ZAy() {
        return this.ed;
    }

    public String ed() {
        return this.JXf;
    }

    public JSONObject pc() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i7 = this.ZAy;
            if (i7 != -1) {
                jSONObject.put("endcard_show_time", i7);
            }
            jSONObject.put("is_allow_pause", this.ed);
            if (!TextUtils.isEmpty(this.JXf)) {
                jSONObject.put("endcard_next_ad_text", this.JXf);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    public void ed(int i7) {
        this.ZAy = i7;
    }

    public void ZAy(String str) {
        this.JXf = str;
    }

    public static zJF ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        zJF zjf = new zJF();
        try {
            int iMax = Math.max(jSONObject.optInt("endcard_show_time", 0), 0);
            int iOptInt = jSONObject.optInt("is_allow_pause", 0);
            String strOptString = jSONObject.optString("endcard_next_ad_text", "Next Ad");
            zjf.ed(iMax);
            zjf.ZAy(iOptInt);
            zjf.ZAy(strOptString);
        } catch (Throwable unused) {
        }
        return zjf;
    }
}
