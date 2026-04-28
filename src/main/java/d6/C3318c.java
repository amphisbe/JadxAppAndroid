package d6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: d6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3318c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3319d f31049b;

    public /* synthetic */ C3318c(C3319d c3319d, int i7) {
        this.f31048a = i7;
        this.f31049b = c3319d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f31048a) {
            case 1:
                this.f31049b.f31099b.h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f31048a) {
            case 0:
                this.f31049b.f31099b.h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
