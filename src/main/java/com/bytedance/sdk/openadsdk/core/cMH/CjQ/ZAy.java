package com.bytedance.sdk.openadsdk.core.cMH.CjQ;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private String JXf;
    private String ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18506pc;
    private String ys;

    public String JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.ed;
    }

    public String pc() {
        return this.f18506pc;
    }

    public String ys() {
        return this.ys;
    }

    public ZAy JXf(String str) {
        this.JXf = str;
        return this;
    }

    public ZAy ZAy(String str) {
        this.ZAy = str;
        return this;
    }

    public ZAy ed(String str) {
        this.ed = str;
        return this;
    }

    public ZAy pc(String str) {
        this.f18506pc = str;
        return this;
    }

    public ZAy ys(String str) {
        this.ys = str;
        return this;
    }

    public JSONObject ZAy(ZAy zAy) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.ZAy);
            jSONObject.put("md5", this.ed);
            jSONObject.put("url", this.JXf);
            if (zAy != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", zAy.ZAy());
                jSONObject2.put("md5", zAy.ed());
                jSONObject2.put("url", zAy.JXf());
                jSONObject.put("overlay", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
