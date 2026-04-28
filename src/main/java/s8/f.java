package s8;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArgbEvaluator f37276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37277f;

    @Override // s8.b
    public final void a() {
        if (this.f37268a) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f37276e, Integer.valueOf(this.f37277f), 0);
        valueAnimatorOfObject.addUpdateListener(new e(this, 1));
        valueAnimatorOfObject.removeAllListeners();
        valueAnimatorOfObject.addListener(new a(this, 0));
        valueAnimatorOfObject.setInterpolator(new C4480a(1));
        valueAnimatorOfObject.setDuration(this.f37270c).start();
    }

    @Override // s8.b
    public final void b() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f37276e, 0, Integer.valueOf(this.f37277f));
        valueAnimatorOfObject.addUpdateListener(new e(this, 0));
        valueAnimatorOfObject.setInterpolator(new C4480a(1));
        valueAnimatorOfObject.setDuration(this.f37270c).start();
    }

    @Override // s8.b
    public final void c() {
        this.f37269b.setBackgroundColor(0);
    }
}
