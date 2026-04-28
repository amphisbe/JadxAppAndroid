package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.PointF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class uLe implements blP, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> JXf;
    private final com.bytedance.adsdk.ed.JEb ZAy;
    private final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.adsdk.ed.JXf.ed.bzE f17175pc;

    public uLe(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.TH th) {
        this.ZAy = jEb;
        this.ed = th.ZAy();
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = th.ed().ZAy();
        this.JXf = ZAy;
        zAy.ZAy(ZAy);
        ZAy.ZAy(this);
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    public void ZAy(List<JXf> list, List<JXf> list2) {
    }

    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ed() {
        return this.JXf;
    }

    private com.bytedance.adsdk.ed.JXf.ed.bzE ed(com.bytedance.adsdk.ed.JXf.ed.bzE bze) {
        List<com.bytedance.adsdk.ed.JXf.ZAy> listJXf = bze.JXf();
        boolean zEd = bze.ed();
        int size = listJXf.size() - 1;
        int i7 = 0;
        while (size >= 0) {
            com.bytedance.adsdk.ed.JXf.ZAy zAy = listJXf.get(size);
            com.bytedance.adsdk.ed.JXf.ZAy zAy2 = listJXf.get(ZAy(size - 1, listJXf.size()));
            PointF pointFJXf = (size != 0 || zEd) ? zAy2.JXf() : bze.ZAy();
            i7 = (((size != 0 || zEd) ? zAy2.ed() : pointFJXf).equals(pointFJXf) && zAy.ZAy().equals(pointFJXf) && !(!bze.ed() && size == 0 && size == listJXf.size() - 1)) ? i7 + 2 : i7 + 1;
            size--;
        }
        com.bytedance.adsdk.ed.JXf.ed.bzE bze2 = this.f17175pc;
        if (bze2 == null || bze2.JXf().size() != i7) {
            ArrayList arrayList = new ArrayList(i7);
            for (int i9 = 0; i9 < i7; i9++) {
                arrayList.add(new com.bytedance.adsdk.ed.JXf.ZAy());
            }
            this.f17175pc = new com.bytedance.adsdk.ed.JXf.ed.bzE(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f17175pc.ZAy(zEd);
        return this.f17175pc;
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.ZAy.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.blP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.adsdk.ed.JXf.ed.bzE ZAy(com.bytedance.adsdk.ed.JXf.ed.bzE r19) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ZAy.ZAy.uLe.ZAy(com.bytedance.adsdk.ed.JXf.ed.bzE):com.bytedance.adsdk.ed.JXf.ed.bzE");
    }

    private static int ed(int i7, int i9) {
        int i10 = i7 / i9;
        return ((i7 ^ i9) >= 0 || i9 * i10 == i7) ? i10 : i10 - 1;
    }

    private static int ZAy(int i7, int i9) {
        return i7 - (ed(i7, i9) * i9);
    }
}
