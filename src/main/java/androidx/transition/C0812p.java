package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: androidx.transition.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0812p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r.e f10303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f10304b;

    public C0812p(x xVar, r.e eVar) {
        this.f10304b = xVar;
        this.f10303a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f10303a.remove(animator);
        this.f10304b.mCurrentAnimators.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f10304b.mCurrentAnimators.add(animator);
    }
}
