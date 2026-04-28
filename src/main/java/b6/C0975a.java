package b6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: renamed from: b6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0975a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f11745b;

    public /* synthetic */ C0975a(f fVar, int i7) {
        this.f11744a = i7;
        this.f11745b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f11744a) {
            case 0:
                this.f11745b.b();
                break;
            case 1:
                this.f11745b.c();
                break;
            case 2:
                this.f11745b.b();
                break;
            default:
                this.f11745b.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f11744a) {
            case 1:
                f fVar = this.f11745b;
                SnackbarContentLayout snackbarContentLayout = fVar.j;
                int i7 = fVar.f11769c;
                int i9 = fVar.f11767a;
                int i10 = i7 - i9;
                snackbarContentLayout.f20318a.setAlpha(0.0f);
                long j = i9;
                ViewPropertyAnimator duration = snackbarContentLayout.f20318a.animate().alpha(1.0f).setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.f20320c;
                long j9 = i10;
                duration.setInterpolator(timeInterpolator).setStartDelay(j9).start();
                if (snackbarContentLayout.f20319b.getVisibility() == 0) {
                    snackbarContentLayout.f20319b.setAlpha(0.0f);
                    snackbarContentLayout.f20319b.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j9).start();
                }
                break;
            case 2:
                f fVar2 = this.f11745b;
                SnackbarContentLayout snackbarContentLayout2 = fVar2.j;
                snackbarContentLayout2.f20318a.setAlpha(1.0f);
                ViewPropertyAnimator viewPropertyAnimatorAlpha = snackbarContentLayout2.f20318a.animate().alpha(0.0f);
                long j10 = fVar2.f11768b;
                ViewPropertyAnimator duration2 = viewPropertyAnimatorAlpha.setDuration(j10);
                TimeInterpolator timeInterpolator2 = snackbarContentLayout2.f20320c;
                long j11 = 0;
                duration2.setInterpolator(timeInterpolator2).setStartDelay(j11).start();
                if (snackbarContentLayout2.f20319b.getVisibility() == 0) {
                    snackbarContentLayout2.f20319b.setAlpha(1.0f);
                    snackbarContentLayout2.f20319b.animate().alpha(0.0f).setDuration(j10).setInterpolator(timeInterpolator2).setStartDelay(j11).start();
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ C0975a(f fVar, int i7, int i9) {
        this.f11744a = i9;
        this.f11745b = fVar;
    }
}
