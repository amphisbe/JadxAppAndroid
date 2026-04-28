package ob;

/* JADX INFO: renamed from: ob.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4160o extends l0 implements InterfaceC4159n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f35644e;

    public C4160o(p0 p0Var) {
        this.f35644e = p0Var;
    }

    @Override // ob.InterfaceC4159n
    public final boolean a(Throwable th) {
        return h().x(th);
    }

    @Override // ob.l0
    public final boolean i() {
        return true;
    }

    @Override // ob.l0
    public final void j(Throwable th) {
        this.f35644e.t(h());
    }
}
