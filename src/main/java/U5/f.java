package U5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f7793b;

    public /* synthetic */ f(h hVar, int i7) {
        this.f7792a = i7;
        this.f7793b = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f7792a) {
            case 1:
                super.onAnimationEnd(animator);
                h hVar = this.f7793b;
                ObjectAnimator objectAnimator = hVar.f7799c;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                c cVar = hVar.j;
                if (cVar != null) {
                    cVar.a((p) hVar.f3896a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f7792a) {
            case 0:
                super.onAnimationRepeat(animator);
                h hVar = this.f7793b;
                hVar.f7803g = (hVar.f7803g + 4) % hVar.f7802f.f7808c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
