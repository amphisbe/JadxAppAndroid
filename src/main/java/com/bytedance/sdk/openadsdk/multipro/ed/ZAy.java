package com.bytedance.sdk.openadsdk.multipro.ed;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public long HFI;
    public boolean JXf;
    public boolean ZAy;
    public boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public boolean f18619pc;
    public long qQ;
    public long ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.ed.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0143ZAy {
        ZAy HFI();
    }

    public ZAy JXf(boolean z3) {
        this.ed = z3;
        return this;
    }

    public ZAy ZAy(boolean z3) {
        this.f18619pc = z3;
        return this;
    }

    public ZAy ed(boolean z3) {
        this.ZAy = z3;
        return this;
    }

    public ZAy pc(boolean z3) {
        this.JXf = z3;
        return this;
    }

    public ZAy JXf(long j) {
        this.qQ = j;
        return this;
    }

    public ZAy ZAy(long j) {
        this.ys = j;
        return this;
    }

    public ZAy ed(long j) {
        this.HFI = j;
        return this;
    }

    public JSONObject ZAy() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.ZAy);
            jSONObject.put("isFromVideoDetailPage", this.ed);
            jSONObject.put("isFromDetailPage", this.JXf);
            jSONObject.put("duration", this.ys);
            jSONObject.put("totalPlayDuration", this.HFI);
            jSONObject.put("currentPlayPosition", this.qQ);
            jSONObject.put("isAutoPlay", this.f18619pc);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static ZAy ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ZAy zAy = new ZAy();
        zAy.ed(jSONObject.optBoolean("isCompleted"));
        zAy.JXf(jSONObject.optBoolean("isFromVideoDetailPage"));
        zAy.pc(jSONObject.optBoolean("isFromDetailPage"));
        zAy.ZAy(jSONObject.optLong("duration"));
        zAy.ed(jSONObject.optLong("totalPlayDuration"));
        zAy.JXf(jSONObject.optLong("currentPlayPosition"));
        zAy.ZAy(jSONObject.optBoolean("isAutoPlay"));
        return zAy;
    }
}
