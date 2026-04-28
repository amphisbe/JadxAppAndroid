package ob;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends C4155k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p0 f35639i;

    public m0(N9.d dVar, p0 p0Var) {
        super(1, dVar);
        this.f35639i = p0Var;
    }

    @Override // ob.C4155k
    public final Throwable q(p0 p0Var) {
        Throwable thC;
        p0 p0Var2 = this.f35639i;
        p0Var2.getClass();
        Object obj = p0.f35649a.get(p0Var2);
        return (!(obj instanceof o0) || (thC = ((o0) obj).c()) == null) ? obj instanceof C4164t ? ((C4164t) obj).f35658a : p0Var.h() : thC;
    }

    @Override // ob.C4155k
    public final String y() {
        return "AwaitContinuation";
    }
}
