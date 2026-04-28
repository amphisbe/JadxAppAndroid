package s8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f37267b;

    public /* synthetic */ a(b bVar, int i7) {
        this.f37266a = i7;
        this.f37267b = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f37266a) {
            case 0:
                super.onAnimationEnd(animator);
                this.f37267b.f37268a = false;
                break;
            default:
                super.onAnimationEnd(animator);
                this.f37267b.f37268a = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f37266a) {
            case 0:
                super.onAnimationStart(animator);
                this.f37267b.f37268a = true;
                break;
            default:
                super.onAnimationStart(animator);
                this.f37267b.f37268a = true;
                break;
        }
    }
}
