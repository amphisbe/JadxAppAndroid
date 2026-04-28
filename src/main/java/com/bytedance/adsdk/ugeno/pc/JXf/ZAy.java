package com.bytedance.adsdk.ugeno.pc.JXf;

import com.bytedance.adsdk.ugeno.pc.HFI;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.pc.ed.ZAy {
    public ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        com.bytedance.adsdk.ugeno.ed.JXf jXfEd;
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.JXf;
        if (jXf == null || (jXfEd = jXf.ed(jXf)) == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfYs = jXfEd.ys("SwiperView");
        if (jXfYs instanceof com.bytedance.adsdk.ugeno.ed) {
            ((com.bytedance.adsdk.ugeno.ed) jXfYs).JXf();
        }
    }
}
