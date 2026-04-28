package ob;

/* JADX INFO: loaded from: classes4.dex */
public final class P implements InterfaceC4140c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35590a;

    public P(boolean z3) {
        this.f35590a = z3;
    }

    @Override // ob.InterfaceC4140c0
    public final s0 b() {
        return null;
    }

    @Override // ob.InterfaceC4140c0
    public final boolean isActive() {
        return this.f35590a;
    }

    public final String toString() {
        return com.applovin.impl.N.n(new StringBuilder("Empty{"), this.f35590a ? "Active" : "New", '}');
    }
}
