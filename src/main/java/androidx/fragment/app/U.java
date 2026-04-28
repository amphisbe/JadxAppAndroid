package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class U implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f9974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f9975b;

    public U(V v10, r0 r0Var) {
        this.f9975b = v10;
        this.f9974a = r0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        r0 r0Var = this.f9974a;
        r0Var.k();
        M0.m((ViewGroup) r0Var.f10135c.mView.getParent(), this.f9975b.f9976a).l();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
