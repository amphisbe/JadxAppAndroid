package com.bytedance.sdk.openadsdk.core.model;

import com.kuaishou.weapon.p0.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TH {
    private int JXf;
    private String ZAy;
    private String ed;

    public int JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.ed;
    }

    public JSONObject pc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(t.f21492i, this.ZAy);
            jSONObject.put("ft", this.JXf);
            jSONObject.put("fu", this.ed);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(String str) {
        this.ed = str;
    }

    public void ZAy(int i7) {
        this.JXf = i7;
    }
}
