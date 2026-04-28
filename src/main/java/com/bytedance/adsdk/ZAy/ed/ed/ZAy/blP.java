package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class blP implements com.bytedance.adsdk.ZAy.ed.ed.ed {
    private com.bytedance.adsdk.ZAy.ed.ed.ZAy JXf;
    private com.bytedance.adsdk.ZAy.ed.ed.ZAy ZAy;
    private com.bytedance.adsdk.ZAy.ed.ed.ZAy ed;

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ed
    public void JXf(com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy) {
        this.JXf = zAy;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy = this.ZAy.ZAy(map);
        if (objZAy == null) {
            return null;
        }
        return ((Boolean) objZAy).booleanValue() ? this.ed.ZAy(map) : this.JXf.ZAy(map);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ed
    public void ed(com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy) {
        this.ed = zAy;
    }

    public String toString() {
        return ed();
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        return this.ZAy.ed() + "?" + this.ed.ed() + ":" + this.JXf.ed();
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.HFI.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ed
    public void ZAy(com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy) {
        this.ZAy = zAy;
    }
}
