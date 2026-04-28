package s8;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f37275b;

    public /* synthetic */ e(f fVar, int i7) {
        this.f37274a = i7;
        this.f37275b = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f37274a) {
            case 0:
                this.f37275b.f37269b.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                this.f37275b.f37269b.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
