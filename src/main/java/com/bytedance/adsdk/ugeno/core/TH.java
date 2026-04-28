package com.bytedance.adsdk.ugeno.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TH {
    private JSONObject JXf;
    private com.bytedance.adsdk.ugeno.ed.JXf ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TH f17222pc;
    private TH ys;

    public JSONObject JXf() {
        return this.JXf;
    }

    public com.bytedance.adsdk.ugeno.ed.JXf ZAy() {
        return this.ZAy;
    }

    public int ed() {
        return this.ed;
    }

    public TH pc() {
        return this.f17222pc;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.ZAy + ", mEventType=" + this.ed + ", mEvent=" + this.JXf + '}';
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.ZAy = jXf;
    }

    public void ed(TH th) {
        this.ys = th;
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    public void ZAy(JSONObject jSONObject) {
        this.JXf = jSONObject;
    }

    public void ZAy(TH th) {
        this.f17222pc = th;
    }
}
