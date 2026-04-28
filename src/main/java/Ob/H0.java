package ob;

import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public final class H0 extends tb.x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal f35578e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public H0(N9.d dVar, N9.i iVar) {
        I0 i02 = I0.f35581a;
        super(dVar, iVar.get(i02) == null ? iVar.plus(i02) : iVar);
        this.f35578e = new ThreadLocal();
        if (dVar.getContext().get(N9.e.f5970a) instanceof AbstractC4167w) {
            return;
        }
        Object objM = AbstractC4469g.m(iVar, null);
        AbstractC4469g.h(iVar, objM);
        d0(iVar, objM);
    }

    public final boolean c0() {
        boolean z3 = this.threadLocalIsSet && this.f35578e.get() == null;
        this.f35578e.remove();
        return !z3;
    }

    public final void d0(N9.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f35578e.set(new J9.j(iVar, obj));
    }

    @Override // tb.x, ob.p0
    public final void r(Object obj) {
        if (this.threadLocalIsSet) {
            J9.j jVar = (J9.j) this.f35578e.get();
            if (jVar != null) {
                AbstractC4469g.h((N9.i) jVar.f4471a, jVar.f4472b);
            }
            this.f35578e.remove();
        }
        Object objY = AbstractC4133C.y(obj);
        N9.d dVar = this.f37689d;
        N9.i context = dVar.getContext();
        Object objM = AbstractC4469g.m(context, null);
        H0 h0C = objM != AbstractC4469g.f37659c ? AbstractC4165u.c(dVar, context, objM) : null;
        try {
            this.f37689d.resumeWith(objY);
        } finally {
            if (h0C == null || h0C.c0()) {
                AbstractC4469g.h(context, objM);
            }
        }
    }
}
