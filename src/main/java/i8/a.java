package I8;

import J8.d;
import J8.e;
import K8.h;
import L8.c;
import M8.b;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends P8.a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J8.a f4094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f4095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4097i;
    public Path j;
    public Paint k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f4098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4099m;

    @Override // P8.a, L8.a
    public final void b(h hVar, int i7, int i9) {
        this.f4095g.start();
    }

    @Override // P8.a, L8.a
    public final void c(V6.c cVar, int i7, int i9) {
        if (!this.f4099m) {
            h hVar = (h) cVar.f7952b;
            if (equals(hVar.f4843u0)) {
                if (!hVar.f4804W) {
                    hVar.f4804W = true;
                    hVar.f4782F = false;
                }
            } else if (equals(hVar.f4845v0) && !hVar.f4806a0) {
                hVar.f4806a0 = true;
                hVar.f4784G = false;
            }
        }
        if (isInEditMode()) {
            int i10 = i7 / 2;
            this.f4097i = i10;
            this.f4096h = i10;
        }
    }

    @Override // P8.a, L8.a
    public final void d(h hVar, b bVar, b bVar2) {
        J8.a aVar = this.f4094f;
        this.f4098l = bVar2;
        if (bVar2.ordinal() != 1) {
            return;
        }
        this.f4092d = false;
        aVar.setVisibility(0);
        aVar.setTranslationY(0.0f);
        aVar.setScaleX(1.0f);
        aVar.setScaleY(1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f4099m) {
            Path path = this.j;
            path.reset();
            path.lineTo(0.0f, this.f4097i);
            path.quadTo(getMeasuredWidth() / 2.0f, (this.f4096h * 1.9f) + this.f4097i, getMeasuredWidth(), this.f4097i);
            path.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(path, this.k);
        }
        super.dispatchDraw(canvas);
    }

    @Override // P8.a, L8.a
    public final int e(h hVar, boolean z3) {
        J8.a aVar = this.f4094f;
        this.f4095g.stop();
        aVar.animate().scaleX(0.0f).scaleY(0.0f);
        this.f4092d = true;
        return 0;
    }

    @Override // P8.a, L8.a
    public final void f(boolean z3, float f5, int i7, int i9, int i10) {
        b bVar = this.f4098l;
        b bVar2 = b.Refreshing;
        if (bVar == bVar2) {
            return;
        }
        if (this.f4099m) {
            this.f4097i = Math.min(i7, i9);
            this.f4096h = Math.max(0, i7 - i9);
            postInvalidate();
        }
        e eVar = this.f4095g;
        if (z3 || !(eVar.isRunning() || this.f4092d)) {
            if (this.f4098l != bVar2) {
                float f10 = i9;
                float fMax = (((float) Math.max(((double) Math.min(1.0f, Math.abs((i7 * 1.0f) / f10))) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                double dMax = Math.max(0.0f, Math.min(Math.abs(i7) - i9, f10 * 2.0f) / f10) / 4.0f;
                float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                eVar.a(true);
                float fMin = Math.min(0.8f, fMax * 0.8f);
                d dVar = eVar.f4444b;
                dVar.f4427d = 0.0f;
                dVar.f4428e = fMin;
                eVar.invalidateSelf();
                float fMin2 = Math.min(1.0f, fMax);
                if (dVar.f4437p != fMin2) {
                    dVar.f4437p = fMin2;
                    eVar.invalidateSelf();
                }
                dVar.f4429f = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
                eVar.invalidateSelf();
            }
            J8.a aVar = this.f4094f;
            float f11 = i7;
            float f12 = this.f4093e;
            aVar.setTranslationY(Math.min(f11, (f12 / 2.0f) + (f11 / 2.0f)));
            aVar.setAlpha(Math.min(1.0f, (f11 * 4.0f) / f12));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int i12;
        if (getChildCount() == 0) {
            return;
        }
        J8.a aVar = this.f4094f;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = aVar.getMeasuredWidth();
        int measuredHeight = aVar.getMeasuredHeight();
        if (!isInEditMode() || (i12 = this.f4097i) <= 0) {
            int i13 = measuredWidth / 2;
            int i14 = measuredWidth2 / 2;
            aVar.layout(i13 - i14, -measuredHeight, i13 + i14, 0);
            return;
        }
        int i15 = i12 - (measuredHeight / 2);
        int i16 = measuredWidth / 2;
        int i17 = measuredWidth2 / 2;
        aVar.layout(i16 - i17, i15, i16 + i17, measuredHeight + i15);
        e eVar = this.f4095g;
        eVar.a(true);
        d dVar = eVar.f4444b;
        dVar.f4427d = 0.0f;
        dVar.f4428e = 0.8f;
        eVar.invalidateSelf();
        if (dVar.f4437p != 1.0f) {
            dVar.f4437p = 1.0f;
            eVar.invalidateSelf();
        }
        aVar.setAlpha(1.0f);
        aVar.setVisibility(0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i9));
        J8.a aVar = this.f4094f;
        int i10 = this.f4093e;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
    }

    @Override // P8.a, L8.a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            this.k.setColor(iArr[0]);
        }
    }
}
