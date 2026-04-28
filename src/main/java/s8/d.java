package s8;

import android.view.ViewPropertyAnimator;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends b {
    @Override // s8.b
    public final void a() {
        if (this.f37268a) {
            return;
        }
        ViewPropertyAnimator interpolator = this.f37269b.animate().scaleX(0.95f).scaleY(0.95f).alpha(0.0f).setDuration(this.f37270c).setInterpolator(new C4480a(1));
        interpolator.setListener(new a(this, 1));
        interpolator.start();
    }

    @Override // s8.b
    public final void b() {
        this.f37269b.post(new c(this, 1));
    }

    @Override // s8.b
    public final void c() {
        this.f37269b.setScaleX(0.95f);
        this.f37269b.setScaleY(0.95f);
        this.f37269b.setAlpha(0.0f);
        this.f37269b.post(new c(this, 0));
    }
}
