package M;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class C implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f5455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f5456c;

    public C(View view, Runnable runnable) {
        this.f5454a = view;
        this.f5455b = view.getViewTreeObserver();
        this.f5456c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        C c5 = new C(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(c5);
        view.addOnAttachStateChangeListener(c5);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f5455b.isAlive();
        View view = this.f5454a;
        if (zIsAlive) {
            this.f5455b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f5456c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f5455b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f5455b.isAlive();
        View view2 = this.f5454a;
        if (zIsAlive) {
            this.f5455b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
