package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public abstract class uLe implements com.bytedance.adsdk.ZAy.ed.ed.ZAy {
    protected com.bytedance.adsdk.ZAy.ed.pc.JXf JXf;
    protected com.bytedance.adsdk.ZAy.ed.ed.ZAy ZAy;
    protected com.bytedance.adsdk.ZAy.ed.ed.ZAy ed;

    public uLe(com.bytedance.adsdk.ZAy.ed.pc.JXf jXf) {
        this.JXf = jXf;
    }

    public void ZAy(com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy) {
        this.ZAy = zAy;
    }

    public void ed(com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy) {
        this.ed = zAy;
    }

    public String toString() {
        return ed();
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.HFI.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        return this.ZAy.ed() + this.JXf.ZAy() + this.ed.ed();
    }
}
