package M;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: M.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0579n0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5542c;

    public /* synthetic */ C0579n0(View view, int i7, Object obj) {
        this.f5540a = i7;
        this.f5542c = obj;
        this.f5541b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f5540a) {
            case 0:
                ((InterfaceC0583p0) this.f5542c).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5540a) {
            case 0:
                ((InterfaceC0583p0) this.f5542c).c();
                break;
            default:
                ((x0) this.f5542c).f5576a.d(1.0f);
                t0.e(this.f5541b);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f5540a) {
            case 0:
                ((InterfaceC0583p0) this.f5542c).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
