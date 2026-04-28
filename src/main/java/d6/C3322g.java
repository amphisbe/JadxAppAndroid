package d6;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: d6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3322g extends Z5.g {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f31059z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C3321f f31060y;

    @Override // Z5.g
    public final void f(Canvas canvas) {
        if (this.f31060y.f31058q.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f31060y.f31058q);
        super.f(canvas);
        canvas.restore();
    }

    @Override // Z5.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f31060y = new C3321f(this.f31060y);
        return this;
    }

    public final void o(float f5, float f10, float f11, float f12) {
        RectF rectF = this.f31060y.f31058q;
        if (f5 == rectF.left && f10 == rectF.top && f11 == rectF.right && f12 == rectF.bottom) {
            return;
        }
        rectF.set(f5, f10, f11, f12);
        invalidateSelf();
    }
}
