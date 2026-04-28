package androidx.fragment.app;

import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0785x extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q f10179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0786y f10180b;

    public C0785x(DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y, Q q10) {
        this.f10180b = dialogInterfaceOnCancelListenerC0786y;
        this.f10179a = q10;
    }

    @Override // androidx.fragment.app.Q
    public final View b(int i7) {
        Q q10 = this.f10179a;
        return q10.c() ? q10.b(i7) : this.f10180b.onFindViewById(i7);
    }

    @Override // androidx.fragment.app.Q
    public final boolean c() {
        return this.f10179a.c() || this.f10180b.onHasView();
    }
}
