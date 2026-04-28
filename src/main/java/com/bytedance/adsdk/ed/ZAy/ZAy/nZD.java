package com.bytedance.adsdk.ed.ZAy.ZAy;

import com.bytedance.adsdk.ed.JXf.ed.blP;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class nZD implements JXf, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> HFI;
    private final List<ZAy.InterfaceC0052ZAy> JXf = new ArrayList();
    private final String ZAy;
    private final boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final blP.ZAy f17172pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> qQ;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> ys;

    public nZD(com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.blP blp) {
        this.ZAy = blp.ZAy();
        this.ed = blp.HFI();
        this.f17172pc = blp.ed();
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = blp.pc().ZAy();
        this.ys = ZAy;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy2 = blp.JXf().ZAy();
        this.HFI = ZAy2;
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy3 = blp.ys().ZAy();
        this.qQ = ZAy3;
        zAy.ZAy(ZAy);
        zAy.ZAy(ZAy2);
        zAy.ZAy(ZAy3);
        ZAy.ZAy(this);
        ZAy2.ZAy(this);
        ZAy3.ZAy(this);
    }

    public boolean HFI() {
        return this.ed;
    }

    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> JXf() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
    }

    public blP.ZAy ed() {
        return this.f17172pc;
    }

    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> pc() {
        return this.HFI;
    }

    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> ys() {
        return this.qQ;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        for (int i7 = 0; i7 < this.JXf.size(); i7++) {
            this.JXf.get(i7).ZAy();
        }
    }

    public void ZAy(ZAy.InterfaceC0052ZAy interfaceC0052ZAy) {
        this.JXf.add(interfaceC0052ZAy);
    }
}
