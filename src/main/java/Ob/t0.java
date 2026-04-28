package ob;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends N9.a implements InterfaceC4150h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f35659a = new t0(C4148g0.f35625a);

    @Override // ob.InterfaceC4150h0
    public final void a(CancellationException cancellationException) {
    }

    @Override // ob.InterfaceC4150h0
    public final CancellationException h() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // ob.InterfaceC4150h0
    public final O i(boolean z3, boolean z7, C4156k0 c4156k0) {
        return u0.f35660a;
    }

    @Override // ob.InterfaceC4150h0
    public final boolean isActive() {
        return true;
    }

    @Override // ob.InterfaceC4150h0
    public final InterfaceC4159n j(p0 p0Var) {
        return u0.f35660a;
    }

    @Override // ob.InterfaceC4150h0
    public final O k(W9.l lVar) {
        return u0.f35660a;
    }

    @Override // ob.InterfaceC4150h0
    public final boolean o() {
        return false;
    }

    @Override // ob.InterfaceC4150h0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
