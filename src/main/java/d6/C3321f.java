package d6;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: d6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3321f extends Z5.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final RectF f31058q;

    public C3321f(Z5.k kVar, RectF rectF) {
        super(kVar);
        this.f31058q = rectF;
    }

    @Override // Z5.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C3322g c3322g = new C3322g(this);
        c3322g.f31060y = this;
        c3322g.invalidateSelf();
        return c3322g;
    }

    public C3321f(C3321f c3321f) {
        super(c3321f);
        this.f31058q = c3321f.f31058q;
    }
}
