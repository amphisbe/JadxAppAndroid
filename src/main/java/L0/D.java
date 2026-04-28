package L0;

/* JADX INFO: loaded from: classes.dex */
public final class D implements T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f5009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5010b;

    public D(T t10, long j) {
        this.f5009a = t10;
        this.f5010b = j;
    }

    @Override // L0.T
    public final int f(qc.c cVar, E0.f fVar, int i7) {
        int iF = this.f5009a.f(cVar, fVar, i7);
        if (iF == -4) {
            fVar.f2061f = Math.max(0L, fVar.f2061f + this.f5010b);
        }
        return iF;
    }

    @Override // L0.T
    public final boolean isReady() {
        return this.f5009a.isReady();
    }

    @Override // L0.T
    public final void maybeThrowError() {
        this.f5009a.maybeThrowError();
    }

    @Override // L0.T
    public final int skipData(long j) {
        return this.f5009a.skipData(j - this.f5010b);
    }
}
