package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Path;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class YF implements TH, ZAy.InterfaceC0052ZAy {
    private boolean HFI;
    private final boolean JXf;
    private final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.adsdk.ed.JEb f17169pc;
    private final com.bytedance.adsdk.ed.ZAy.ed.TH ys;
    private final Path ZAy = new Path();
    private final ed qQ = new ed();

    public YF(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, com.bytedance.adsdk.ed.JXf.ed.uLe ule) {
        this.ed = ule.ZAy();
        this.JXf = ule.JXf();
        this.f17169pc = jEb;
        com.bytedance.adsdk.ed.ZAy.ed.TH thZAy = ule.ed().ZAy();
        this.ys = thZAy;
        zAy.ZAy(thZAy);
        thZAy.ZAy(this);
    }

    private void ed() {
        this.HFI = false;
        this.f17169pc.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        ed();
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.TH
    public Path pc() {
        if (this.HFI) {
            return this.ZAy;
        }
        this.ZAy.reset();
        if (this.JXf) {
            this.HFI = true;
            return this.ZAy;
        }
        Path pathQQ = this.ys.qQ();
        if (pathQQ == null) {
            return this.ZAy;
        }
        this.ZAy.set(pathQQ);
        this.ZAy.setFillType(Path.FillType.EVEN_ODD);
        this.qQ.ZAy(this.ZAy);
        this.HFI = true;
        return this.ZAy;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> r6, java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            com.bytedance.adsdk.ed.ZAy.ZAy.JXf r1 = (com.bytedance.adsdk.ed.ZAy.ZAy.JXf) r1
            boolean r2 = r1 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.nZD
            if (r2 == 0) goto L26
            r2 = r1
            com.bytedance.adsdk.ed.ZAy.ZAy.nZD r2 = (com.bytedance.adsdk.ed.ZAy.ZAy.nZD) r2
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r3 = r2.ed()
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r4 = com.bytedance.adsdk.ed.JXf.ed.blP.ZAy.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            com.bytedance.adsdk.ed.ZAy.ZAy.ed r1 = r5.qQ
            r1.ZAy(r2)
            r2.ZAy(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.blP
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            com.bytedance.adsdk.ed.ZAy.ZAy.blP r1 = (com.bytedance.adsdk.ed.ZAy.ZAy.blP) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            com.bytedance.adsdk.ed.ZAy.ed.TH r6 = r5.ys
            r6.ZAy(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ZAy.ZAy.YF.ZAy(java.util.List, java.util.List):void");
    }
}
