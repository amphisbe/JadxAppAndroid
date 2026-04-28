package ob;

import tb.C4472j;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f35640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f35641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4160o f35642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f35643h;

    public n0(p0 p0Var, o0 o0Var, C4160o c4160o, Object obj) {
        this.f35640e = p0Var;
        this.f35641f = o0Var;
        this.f35642g = c4160o;
        this.f35643h = obj;
    }

    @Override // ob.l0
    public final boolean i() {
        return false;
    }

    @Override // ob.l0
    public final void j(Throwable th) {
        C4160o c4160o = this.f35642g;
        p0 p0Var = this.f35640e;
        p0Var.getClass();
        C4160o c4160oP = p0.P(c4160o);
        o0 o0Var = this.f35641f;
        Object obj = this.f35643h;
        if (c4160oP == null || !p0Var.Y(o0Var, c4160oP, obj)) {
            o0Var.f35648a.c(new C4472j(2), 2);
            C4160o c4160oP2 = p0.P(c4160o);
            if (c4160oP2 == null || !p0Var.Y(o0Var, c4160oP2, obj)) {
                p0Var.q(p0Var.A(o0Var, obj));
            }
        }
    }
}
