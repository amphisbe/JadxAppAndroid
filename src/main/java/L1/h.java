package L1;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B8.d f5251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B8.d f5253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5256i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint.Cap f5257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint.Join f5258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f5259n;

    @Override // L1.j
    public final boolean a() {
        return this.f5253f.j() || this.f5251d.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // L1.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(int[] r7) {
        /*
            r6 = this;
            B8.d r0 = r6.f5253f
            boolean r1 = r0.j()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.f578d
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f576b
            if (r1 == r4) goto L1e
            r0.f576b = r1
            r0 = r3
            goto L1f
        L1e:
            r0 = r2
        L1f:
            B8.d r1 = r6.f5251d
            boolean r4 = r1.j()
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r1.f578d
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f576b
            if (r7 == r4) goto L3a
            r1.f576b = r7
            r2 = r3
        L3a:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.h.b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.f5255h;
    }

    public int getFillColor() {
        return this.f5253f.f576b;
    }

    public float getStrokeAlpha() {
        return this.f5254g;
    }

    public int getStrokeColor() {
        return this.f5251d.f576b;
    }

    public float getStrokeWidth() {
        return this.f5252e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.f5256i;
    }

    public void setFillAlpha(float f5) {
        this.f5255h = f5;
    }

    public void setFillColor(int i7) {
        this.f5253f.f576b = i7;
    }

    public void setStrokeAlpha(float f5) {
        this.f5254g = f5;
    }

    public void setStrokeColor(int i7) {
        this.f5251d.f576b = i7;
    }

    public void setStrokeWidth(float f5) {
        this.f5252e = f5;
    }

    public void setTrimPathEnd(float f5) {
        this.j = f5;
    }

    public void setTrimPathOffset(float f5) {
        this.k = f5;
    }

    public void setTrimPathStart(float f5) {
        this.f5256i = f5;
    }
}
