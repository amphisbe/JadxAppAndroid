package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public final class T extends AnimatorListenerAdapter implements InterfaceC0817v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f10261c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10264f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10262d = true;

    public T(int i7, View view) {
        this.f10259a = view;
        this.f10260b = i7;
        this.f10261c = (ViewGroup) view.getParent();
        g(true);
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void a() {
        g(false);
        if (this.f10264f) {
            return;
        }
        L.b(this.f10259a, this.f10260b);
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void c() {
        g(true);
        if (this.f10264f) {
            return;
        }
        L.b(this.f10259a, 0);
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void d(x xVar) {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void e(x xVar) {
        xVar.removeListener(this);
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void f(x xVar) {
    }

    public final void g(boolean z3) {
        ViewGroup viewGroup;
        if (!this.f10262d || this.f10263e == z3 || (viewGroup = this.f10261c) == null) {
            return;
        }
        this.f10263e = z3;
        AbstractC4550a.A(viewGroup, z3);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f10264f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f10264f) {
            L.b(this.f10259a, this.f10260b);
            ViewGroup viewGroup = this.f10261c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z3) {
        if (z3) {
            L.b(this.f10259a, 0);
            ViewGroup viewGroup = this.f10261c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z3) {
        if (z3) {
            return;
        }
        if (!this.f10264f) {
            L.b(this.f10259a, this.f10260b);
            ViewGroup viewGroup = this.f10261c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }
}
