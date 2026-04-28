package com.kwai.network.a;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.qd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zc implements qd.a, id, cd {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pc f23915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final vf f23916f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f23918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f23919i;
    public final qd<?, Float> j;
    public final qd<?, Integer> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List<qd<?, Float>> f23920l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final qd<?, Float> f23921m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public qd<ColorFilter, ColorFilter> f23922n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f23911a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f23912b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f23913c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f23914d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<a> f23917g = new ArrayList();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<jd> f23923a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final pd f23924b;

        public a(@Nullable pd pdVar) {
            this.f23924b = pdVar;
        }
    }

    public zc(pc pcVar, vf vfVar, Paint.Cap cap, Paint.Join join, float f5, te teVar, re reVar, List<re> list, re reVar2) {
        Paint paint = new Paint(1);
        this.f23919i = paint;
        this.f23915e = pcVar;
        this.f23916f = vfVar;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(cap);
        paint.setStrokeJoin(join);
        paint.setStrokeMiter(f5);
        this.k = teVar.a();
        this.j = reVar.a();
        this.f23921m = reVar2 == null ? null : reVar2.a();
        this.f23920l = new ArrayList(list.size());
        this.f23918h = new float[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f23920l.add(list.get(i7).a());
        }
        vfVar.a(this.k);
        vfVar.a(this.j);
        for (int i9 = 0; i9 < this.f23920l.size(); i9++) {
            vfVar.a(this.f23920l.get(i9));
        }
        qd<?, Float> qdVar = this.f23921m;
        if (qdVar != null) {
            vfVar.a(qdVar);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f23920l.get(i10).a(this);
        }
        qd<?, Float> qdVar2 = this.f23921m;
        if (qdVar2 != null) {
            qdVar2.a(this);
        }
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        this.f23915e.invalidateSelf();
    }

    @Override // com.kwai.network.a.ne
    public void a(me meVar, int i7, List<me> list, me meVar2) {
        u8.a(meVar, i7, list, meVar2, this);
    }

    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        qd qdVar;
        if (t10 == tc.f23304d) {
            qdVar = this.k;
        } else {
            if (t10 != tc.k) {
                if (t10 == tc.f23322x) {
                    if (ahVar == null) {
                        this.f23922n = null;
                        return;
                    }
                    fe feVar = new fe(ahVar);
                    this.f23922n = feVar;
                    feVar.f23100a.add(this);
                    vf vfVar = this.f23916f;
                    vfVar.f23497t.add(this.f23922n);
                    return;
                }
                return;
            }
            qdVar = this.j;
        }
        qdVar.a(ahVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.graphics.Canvas r19, android.graphics.Matrix r20, int r21) {
        /*
            Method dump skipped, instruction units count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.zc.a(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        kc.a("StrokeContent#getBounds");
        this.f23912b.reset();
        for (int i7 = 0; i7 < this.f23917g.size(); i7++) {
            a aVar = this.f23917g.get(i7);
            for (int i9 = 0; i9 < aVar.f23923a.size(); i9++) {
                this.f23912b.addPath(aVar.f23923a.get(i9).b(), matrix);
            }
        }
        this.f23912b.computeBounds(this.f23914d, false);
        float fFloatValue = this.j.f().floatValue();
        RectF rectF2 = this.f23914d;
        float f5 = fFloatValue / 2.0f;
        rectF2.set(rectF2.left - f5, rectF2.top - f5, rectF2.right + f5, rectF2.bottom + f5);
        rectF.set(this.f23914d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        kc.c("StrokeContent#getBounds");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.kwai.network.a.ad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.List<com.kwai.network.a.ad> r7, java.util.List<com.kwai.network.a.ad> r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L20
            java.lang.Object r3 = r7.get(r0)
            com.kwai.network.a.ad r3 = (com.kwai.network.a.ad) r3
            boolean r4 = r3 instanceof com.kwai.network.a.pd
            if (r4 == 0) goto L1d
            com.kwai.network.a.pd r3 = (com.kwai.network.a.pd) r3
            com.kwai.network.a.uf$a r4 = r3.f23023c
            com.kwai.network.a.uf$a r5 = com.kwai.network.a.uf.a.Individually
            if (r4 != r5) goto L1d
            r2 = r3
        L1d:
            int r0 = r0 + (-1)
            goto L8
        L20:
            if (r2 == 0) goto L27
            java.util.List<com.kwai.network.a.qd$a> r7 = r2.f23022b
            r7.add(r6)
        L27:
            int r7 = r8.size()
            int r7 = r7 + (-1)
        L2d:
            if (r7 < 0) goto L6a
            java.lang.Object r0 = r8.get(r7)
            com.kwai.network.a.ad r0 = (com.kwai.network.a.ad) r0
            boolean r3 = r0 instanceof com.kwai.network.a.pd
            if (r3 == 0) goto L55
            r3 = r0
            com.kwai.network.a.pd r3 = (com.kwai.network.a.pd) r3
            com.kwai.network.a.uf$a r4 = r3.f23023c
            com.kwai.network.a.uf$a r5 = com.kwai.network.a.uf.a.Individually
            if (r4 != r5) goto L55
            if (r1 == 0) goto L49
            java.util.List<com.kwai.network.a.zc$a> r0 = r6.f23917g
            r0.add(r1)
        L49:
            com.kwai.network.a.zc$a r0 = new com.kwai.network.a.zc$a
            r0.<init>(r3)
            java.util.List<com.kwai.network.a.qd$a> r1 = r3.f23022b
            r1.add(r6)
            r1 = r0
            goto L67
        L55:
            boolean r3 = r0 instanceof com.kwai.network.a.jd
            if (r3 == 0) goto L67
            if (r1 != 0) goto L60
            com.kwai.network.a.zc$a r1 = new com.kwai.network.a.zc$a
            r1.<init>(r2)
        L60:
            java.util.List<com.kwai.network.a.jd> r3 = r1.f23923a
            com.kwai.network.a.jd r0 = (com.kwai.network.a.jd) r0
            r3.add(r0)
        L67:
            int r7 = r7 + (-1)
            goto L2d
        L6a:
            if (r1 == 0) goto L71
            java.util.List<com.kwai.network.a.zc$a> r7 = r6.f23917g
            r7.add(r1)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.zc.a(java.util.List, java.util.List):void");
    }
}
