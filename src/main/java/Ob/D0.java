package ob;

/* JADX INFO: loaded from: classes4.dex */
public final class D0 extends tb.x implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35571e;

    public D0(long j, P9.c cVar) {
        super(cVar, cVar.getContext());
        this.f35571e = j;
    }

    @Override // ob.p0
    public final String O() {
        return super.O() + "(timeMillis=" + this.f35571e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC4133C.o(this.f35606c);
        t(new C0(Z1.a.g(this.f35571e, " ms", new StringBuilder("Timed out waiting for ")), this));
    }
}
