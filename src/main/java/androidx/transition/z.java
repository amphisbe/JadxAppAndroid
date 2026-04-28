package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r.e f10321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f10322b;

    public z(A a3, r.e eVar) {
        this.f10322b = a3;
        this.f10321a = eVar;
    }

    @Override // androidx.transition.y, androidx.transition.InterfaceC0817v
    public final void e(x xVar) {
        ((ArrayList) this.f10321a.getOrDefault(this.f10322b.f10234b, null)).remove(xVar);
        xVar.removeListener(this);
    }
}
