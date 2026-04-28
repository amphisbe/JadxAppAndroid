package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes.dex */
public final class U extends AnimatorListenerAdapter implements InterfaceC0817v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f10265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f10266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f10267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10268d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W f10269e;

    public U(W w9, ViewGroup viewGroup, View view, View view2) {
        this.f10269e = w9;
        this.f10265a = viewGroup;
        this.f10266b = view;
        this.f10267c = view2;
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void a() {
    }

    @Override // androidx.transition.InterfaceC0817v
    public final void c() {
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
        if (this.f10268d) {
            g();
        }
    }

    public final void g() {
        this.f10267c.setTag(R.id.save_overlay_view, null);
        this.f10265a.getOverlay().remove(this.f10266b);
        this.f10268d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f10265a.getOverlay().remove(this.f10266b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f10266b;
        if (view.getParent() == null) {
            this.f10265a.getOverlay().add(view);
        } else {
            this.f10269e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z3) {
        if (z3) {
            View view = this.f10267c;
            View view2 = this.f10266b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f10265a.getOverlay().add(view2);
            this.f10268d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z3) {
        if (z3) {
            return;
        }
        g();
    }
}
