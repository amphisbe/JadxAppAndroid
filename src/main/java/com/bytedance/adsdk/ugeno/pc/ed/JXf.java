package com.bytedance.adsdk.ugeno.pc.ed;

import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.pc.HFI;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy {
    private GEA JEb;

    public JXf(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        GEA geaYcf = this.JXf.ycf();
        this.JEb = geaYcf;
        if (geaYcf != null) {
            geaYcf.ZAy(this.JXf, this.qQ, this.ed);
        }
    }
}
