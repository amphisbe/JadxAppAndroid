package T5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f7596c;

    public h(i iVar, boolean z3, int i7) {
        this.f7596c = iVar;
        this.f7594a = z3;
        this.f7595b = i7;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        i iVar = this.f7596c;
        iVar.f7582b.setTranslationX(0.0f);
        iVar.a(this.f7595b, 0.0f, this.f7594a);
    }
}
