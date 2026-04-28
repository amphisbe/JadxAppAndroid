package androidx.transition;

import android.view.ViewGroup;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: androidx.transition.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0799c extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10276a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f10277b;

    public C0799c(ViewGroup viewGroup) {
        this.f10277b = viewGroup;
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void a() {
        AbstractC4550a.A(this.f10277b, false);
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void c() {
        AbstractC4550a.A(this.f10277b, true);
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void e(x xVar) {
        if (!this.f10276a) {
            AbstractC4550a.A(this.f10277b, false);
        }
        xVar.removeListener(this);
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void f(x xVar) {
        AbstractC4550a.A(this.f10277b, false);
        this.f10276a = true;
    }
}
