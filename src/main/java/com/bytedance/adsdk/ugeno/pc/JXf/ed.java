package com.bytedance.adsdk.ugeno.pc.JXf;

import com.bytedance.adsdk.ugeno.pc.HFI;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.adsdk.ugeno.pc.ed.ZAy {
    public ed(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        if (this.JXf == null) {
            return;
        }
        int iZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.HFI.get("position"), 0);
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.JXf;
        com.bytedance.adsdk.ugeno.ed.JXf jXfEd = jXf.ed(jXf);
        if (jXfEd == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfYs = jXfEd.ys("SwiperView");
        if (jXfYs instanceof com.bytedance.adsdk.ugeno.ed) {
            ((com.bytedance.adsdk.ugeno.ed) jXfYs).ZAy(iZAy);
        }
    }
}
