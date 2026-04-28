package ob;

import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N9.d f35651d;

    public q0(N9.i iVar, W9.p pVar) {
        super(iVar, false);
        this.f35651d = fc.a.i(this, this, pVar);
    }

    @Override // ob.p0
    public final void S() {
        try {
            AbstractC4469g.i(fc.a.t(this.f35651d), J9.A.f4453a);
        } catch (Throwable th) {
            resumeWith(I4.d.e(th));
            throw th;
        }
    }
}
