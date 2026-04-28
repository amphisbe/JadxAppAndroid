package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: androidx.transition.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0802f extends AnimatorListenerAdapter implements InterfaceC0817v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10292b = false;

    public C0802f(View view) {
        this.f10291a = view;
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void a() {
        View view = this.f10291a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? L.f10253a.t(view) : 0.0f));
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void b(x xVar) {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void c() {
        this.f10291a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void d(x xVar) {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void e(x xVar) {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void f(x xVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        L.f10253a.H(this.f10291a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f10291a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f10292b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z3) {
        boolean z7 = this.f10292b;
        View view = this.f10291a;
        if (z7) {
            view.setLayerType(0, null);
        }
        if (z3) {
            return;
        }
        Q q10 = L.f10253a;
        q10.H(view, 1.0f);
        q10.getClass();
    }
}
