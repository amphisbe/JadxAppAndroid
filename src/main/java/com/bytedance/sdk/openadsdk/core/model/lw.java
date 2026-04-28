package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class lw {
    private String ZAy = "horizontal";
    private int ed = 1;
    private int JXf = 1;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18555pc = 0;
    private int ys = 0;
    private int HFI = 0;
    private int qQ = 0;
    private int CjQ = 5000;
    private int JEb = 500;
    private int cMH = 0;

    public int CjQ() {
        return this.CjQ;
    }

    public int HFI() {
        return this.HFI;
    }

    public int JEb() {
        return this.JEb;
    }

    public int JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public int cMH() {
        return this.cMH;
    }

    public int ed() {
        return this.ed;
    }

    public JSONObject par() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("direction", this.ZAy);
            jSONObject.put("auto_loop", this.ed);
            jSONObject.put("allow_manual_loop", this.JXf);
            jSONObject.put("unlimited_loop", this.f18555pc);
            jSONObject.put("left_margin", this.ys);
            jSONObject.put("right_margin", this.HFI);
            jSONObject.put("ad_margin", this.qQ);
            jSONObject.put("loop_interval_time", this.CjQ);
            jSONObject.put("flip_speed", this.JEb);
            jSONObject.put("stop_auto_loop", this.cMH);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public int pc() {
        return this.f18555pc;
    }

    public int qQ() {
        return this.qQ;
    }

    public int ys() {
        return this.ys;
    }

    public static lw ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new lw();
        }
        lw lwVar = new lw();
        lwVar.ZAy = jSONObject.optString("direction", "horizontal");
        lwVar.ed = jSONObject.optInt("auto_loop", 1);
        lwVar.JXf = jSONObject.optInt("allow_manual_loop", 1);
        lwVar.f18555pc = jSONObject.optInt("unlimited_loop", 0);
        lwVar.ys = jSONObject.optInt("left_margin", 0);
        lwVar.HFI = jSONObject.optInt("right_margin", 0);
        lwVar.qQ = jSONObject.optInt("ad_margin", 0);
        lwVar.CjQ = jSONObject.optInt("loop_interval_time", 5000);
        lwVar.JEb = jSONObject.optInt("flip_speed", 500);
        lwVar.cMH = jSONObject.optInt("stop_auto_loop", 0);
        return lwVar;
    }
}
