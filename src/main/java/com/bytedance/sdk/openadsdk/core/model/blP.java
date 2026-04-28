package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class blP {
    public static int ZAy = 1;
    public static int ed = 2;
    private int JXf = 5;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18549pc = 30;
    private int ys = 70;
    private int HFI = 1;
    private int qQ = ZAy;
    private int CjQ = 0;
    private int JEb = 0;
    private int cMH = 3;

    public int CjQ() {
        return this.qQ;
    }

    public int HFI() {
        return this.ys;
    }

    public int JXf() {
        return this.CjQ;
    }

    public int ZAy() {
        return this.cMH;
    }

    public int ed() {
        return this.JEb;
    }

    public int pc() {
        return this.JXf;
    }

    public int qQ() {
        return this.HFI;
    }

    public int ys() {
        return this.f18549pc;
    }

    public void CjQ(int i7) {
        this.qQ = i7;
    }

    public void HFI(int i7) {
        this.ys = i7;
    }

    public void JXf(int i7) {
        this.CjQ = i7;
    }

    public void ZAy(int i7) {
        this.cMH = i7;
    }

    public void ed(int i7) {
        this.JEb = i7;
    }

    public void pc(int i7) {
        this.JXf = i7;
    }

    public void qQ(int i7) {
        this.HFI = i7;
    }

    public void ys(int i7) {
        this.f18549pc = i7;
    }

    public boolean ZAy(boolean z3) {
        if (z3) {
            int i7 = this.CjQ;
            return i7 == 1 || i7 == 3;
        }
        int i9 = this.CjQ;
        return i9 == 3 || i9 == 2;
    }

    public JSONObject ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("ceiling_time", this.JXf);
            jSONObject.put("ceiling_ratio", this.f18549pc);
            jSONObject.put("expand_ratio", this.ys);
            jSONObject.put("back_type", this.HFI);
            jSONObject.put("boc_return_type", this.qQ);
            jSONObject.put("pre_render_status", this.CjQ);
            jSONObject.put("pre_render_use_gecko", this.JEb);
            jSONObject.put("pre_render_add_type", this.cMH);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("InteractionParams", th.getMessage());
        }
        return jSONObject;
    }
}
