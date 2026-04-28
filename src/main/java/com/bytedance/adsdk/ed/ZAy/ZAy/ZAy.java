package com.bytedance.adsdk.ed.ZAy.ZAy;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.ed.ZAy.ed.ZAy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy implements par, ys, ZAy.InterfaceC0052ZAy {
    private final com.bytedance.adsdk.ed.JEb CjQ;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> GEA;
    float JXf;
    private com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> NJ;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Integer> QgL;
    private final List<com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float>> TH;
    protected final com.bytedance.adsdk.ed.JXf.JXf.ZAy ZAy;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> bzE;
    private final float[] cMH;
    final Paint ed;
    private final com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> par;
    private com.bytedance.adsdk.ed.ZAy.ed.JXf uLe;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final PathMeasure f17170pc = new PathMeasure();
    private final Path ys = new Path();
    private final Path HFI = new Path();
    private final RectF qQ = new RectF();
    private final List<C0051ZAy> JEb = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public static final class C0051ZAy {
        private final List<TH> ZAy;
        private final nZD ed;

        private C0051ZAy(nZD nzd) {
            this.ZAy = new ArrayList();
            this.ed = nzd;
        }
    }

    public ZAy(com.bytedance.adsdk.ed.JEb jEb, com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy, Paint.Cap cap, Paint.Join join, float f5, com.bytedance.adsdk.ed.JXf.ZAy.pc pcVar, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar, List<com.bytedance.adsdk.ed.JXf.ZAy.ed> list, com.bytedance.adsdk.ed.JXf.ZAy.ed edVar2) {
        com.bytedance.adsdk.ed.ZAy.ZAy zAy2 = new com.bytedance.adsdk.ed.ZAy.ZAy(1);
        this.ed = zAy2;
        this.JXf = 0.0f;
        this.CjQ = jEb;
        this.ZAy = zAy;
        zAy2.setStyle(Paint.Style.STROKE);
        zAy2.setStrokeCap(cap);
        zAy2.setStrokeJoin(join);
        zAy2.setStrokeMiter(f5);
        this.QgL = pcVar.ZAy();
        this.par = edVar.ZAy();
        if (edVar2 == null) {
            this.bzE = null;
        } else {
            this.bzE = edVar2.ZAy();
        }
        this.TH = new ArrayList(list.size());
        this.cMH = new float[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.TH.add(list.get(i7).ZAy());
        }
        zAy.ZAy(this.QgL);
        zAy.ZAy(this.par);
        for (int i9 = 0; i9 < this.TH.size(); i9++) {
            zAy.ZAy(this.TH.get(i9));
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> zAy3 = this.bzE;
        if (zAy3 != null) {
            zAy.ZAy(zAy3);
        }
        this.QgL.ZAy(this);
        this.par.ZAy(this);
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.TH.get(i10).ZAy(this);
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> zAy4 = this.bzE;
        if (zAy4 != null) {
            zAy4.ZAy(this);
        }
        if (zAy.cMH() != null) {
            com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> ZAy = zAy.cMH().ZAy().ZAy();
            this.NJ = ZAy;
            ZAy.ZAy(this);
            zAy.ZAy(this.NJ);
        }
        if (zAy.par() != null) {
            this.uLe = new com.bytedance.adsdk.ed.ZAy.ed.JXf(this, zAy, zAy.par());
        }
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ed.ZAy.InterfaceC0052ZAy
    public void ZAy() {
        this.CjQ.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.JXf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> r8, java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.JXf> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            com.bytedance.adsdk.ed.ZAy.ZAy.JXf r3 = (com.bytedance.adsdk.ed.ZAy.ZAy.JXf) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.nZD
            if (r4 == 0) goto L1f
            com.bytedance.adsdk.ed.ZAy.ZAy.nZD r3 = (com.bytedance.adsdk.ed.ZAy.ZAy.nZD) r3
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r4 = r3.ed()
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r5 = com.bytedance.adsdk.ed.JXf.ed.blP.ZAy.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.ZAy(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            com.bytedance.adsdk.ed.ZAy.ZAy.JXf r3 = (com.bytedance.adsdk.ed.ZAy.ZAy.JXf) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.nZD
            if (r4 == 0) goto L55
            r4 = r3
            com.bytedance.adsdk.ed.ZAy.ZAy.nZD r4 = (com.bytedance.adsdk.ed.ZAy.ZAy.nZD) r4
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r5 = r4.ed()
            com.bytedance.adsdk.ed.JXf.ed.blP$ZAy r6 = com.bytedance.adsdk.ed.JXf.ed.blP.ZAy.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy> r3 = r7.JEb
            r3.add(r0)
        L4c:
            com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy r0 = new com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy
            r0.<init>(r4)
            r4.ZAy(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof com.bytedance.adsdk.ed.ZAy.ZAy.TH
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy r0 = new com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy
            r0.<init>(r2)
        L60:
            java.util.List r4 = com.bytedance.adsdk.ed.ZAy.ZAy.ZAy.C0051ZAy.ZAy(r0)
            com.bytedance.adsdk.ed.ZAy.ZAy.TH r3 = (com.bytedance.adsdk.ed.ZAy.ZAy.TH) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy> r8 = r7.JEb
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ZAy.ZAy.ZAy.ZAy(java.util.List, java.util.List):void");
    }

    public void ZAy(Canvas canvas, Matrix matrix, int i7) {
        com.bytedance.adsdk.ed.ys.ZAy("StrokeContent#draw");
        if (com.bytedance.adsdk.ed.HFI.HFI.ed(matrix)) {
            com.bytedance.adsdk.ed.ys.ed("StrokeContent#draw");
            return;
        }
        this.ed.setAlpha(com.bytedance.adsdk.ed.HFI.ys.ZAy((int) ((((i7 / 255.0f) * ((com.bytedance.adsdk.ed.ZAy.ed.HFI) this.QgL).JEb()) / 100.0f) * 255.0f), 0, 255));
        this.ed.setStrokeWidth(com.bytedance.adsdk.ed.HFI.HFI.ZAy(matrix) * ((com.bytedance.adsdk.ed.ZAy.ed.pc) this.par).JEb());
        if (this.ed.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.ed.ys.ed("StrokeContent#draw");
            return;
        }
        ZAy(matrix);
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<ColorFilter, ColorFilter> zAy = this.GEA;
        if (zAy != null) {
            this.ed.setColorFilter(zAy.qQ());
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<Float, Float> zAy2 = this.NJ;
        if (zAy2 != null) {
            float fFloatValue = zAy2.qQ().floatValue();
            if (fFloatValue == 0.0f) {
                this.ed.setMaskFilter(null);
            } else if (fFloatValue != this.JXf) {
                this.ed.setMaskFilter(this.ZAy.ed(fFloatValue));
            }
            this.JXf = fFloatValue;
        }
        com.bytedance.adsdk.ed.ZAy.ed.JXf jXf = this.uLe;
        if (jXf != null) {
            jXf.ZAy(this.ed);
        }
        for (int i9 = 0; i9 < this.JEb.size(); i9++) {
            C0051ZAy c0051ZAy = this.JEb.get(i9);
            if (c0051ZAy.ed != null) {
                ZAy(canvas, c0051ZAy, matrix);
            } else {
                com.bytedance.adsdk.ed.ys.ZAy("StrokeContent#buildPath");
                this.ys.reset();
                for (int size = c0051ZAy.ZAy.size() - 1; size >= 0; size--) {
                    this.ys.addPath(((TH) c0051ZAy.ZAy.get(size)).pc(), matrix);
                }
                com.bytedance.adsdk.ed.ys.ed("StrokeContent#buildPath");
                com.bytedance.adsdk.ed.ys.ZAy("StrokeContent#drawPath");
                canvas.drawPath(this.ys, this.ed);
                com.bytedance.adsdk.ed.ys.ed("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.ed.ys.ed("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(android.graphics.Canvas r17, com.bytedance.adsdk.ed.ZAy.ZAy.ZAy.C0051ZAy r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.ZAy.ZAy.ZAy.ZAy(android.graphics.Canvas, com.bytedance.adsdk.ed.ZAy.ZAy.ZAy$ZAy, android.graphics.Matrix):void");
    }

    @Override // com.bytedance.adsdk.ed.ZAy.ZAy.ys
    public void ZAy(RectF rectF, Matrix matrix, boolean z3) {
        com.bytedance.adsdk.ed.ys.ZAy("StrokeContent#getBounds");
        this.ys.reset();
        for (int i7 = 0; i7 < this.JEb.size(); i7++) {
            C0051ZAy c0051ZAy = this.JEb.get(i7);
            for (int i9 = 0; i9 < c0051ZAy.ZAy.size(); i9++) {
                this.ys.addPath(((TH) c0051ZAy.ZAy.get(i9)).pc(), matrix);
            }
        }
        this.ys.computeBounds(this.qQ, false);
        float fJEb = ((com.bytedance.adsdk.ed.ZAy.ed.pc) this.par).JEb();
        RectF rectF2 = this.qQ;
        float f5 = fJEb / 2.0f;
        rectF2.set(rectF2.left - f5, rectF2.top - f5, rectF2.right + f5, rectF2.bottom + f5);
        rectF.set(this.qQ);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.ed.ys.ed("StrokeContent#getBounds");
    }

    private void ZAy(Matrix matrix) {
        com.bytedance.adsdk.ed.ys.ZAy("StrokeContent#applyDashPattern");
        if (this.TH.isEmpty()) {
            com.bytedance.adsdk.ed.ys.ed("StrokeContent#applyDashPattern");
            return;
        }
        float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy(matrix);
        for (int i7 = 0; i7 < this.TH.size(); i7++) {
            this.cMH[i7] = this.TH.get(i7).qQ().floatValue();
            if (i7 % 2 == 0) {
                float[] fArr = this.cMH;
                if (fArr[i7] < 1.0f) {
                    fArr[i7] = 1.0f;
                }
            } else {
                float[] fArr2 = this.cMH;
                if (fArr2[i7] < 0.1f) {
                    fArr2[i7] = 0.1f;
                }
            }
            float[] fArr3 = this.cMH;
            fArr3[i7] = fArr3[i7] * fZAy;
        }
        com.bytedance.adsdk.ed.ZAy.ed.ZAy<?, Float> zAy = this.bzE;
        this.ed.setPathEffect(new DashPathEffect(this.cMH, zAy == null ? 0.0f : fZAy * zAy.qQ().floatValue()));
        com.bytedance.adsdk.ed.ys.ed("StrokeContent#applyDashPattern");
    }
}
