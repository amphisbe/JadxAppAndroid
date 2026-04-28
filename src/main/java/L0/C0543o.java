package L0;

import y0.Z;

/* JADX INFO: renamed from: L0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0543o implements InterfaceC0548u, InterfaceC0547t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0549v f5196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.c f5198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC0529a f5199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0548u f5200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0547t f5201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5202g = -9223372036854775807L;

    public C0543o(C0549v c0549v, O0.c cVar, long j) {
        this.f5196a = c0549v;
        this.f5198c = cVar;
        this.f5197b = j;
    }

    @Override // L0.InterfaceC0547t
    public final void a(U u10) {
        InterfaceC0547t interfaceC0547t = this.f5201f;
        int i7 = A0.A.f7a;
        interfaceC0547t.a(this);
    }

    @Override // L0.InterfaceC0548u
    public final void b(InterfaceC0547t interfaceC0547t, long j) {
        this.f5201f = interfaceC0547t;
        InterfaceC0548u interfaceC0548u = this.f5200e;
        if (interfaceC0548u != null) {
            long j9 = this.f5202g;
            if (j9 == -9223372036854775807L) {
                j9 = this.f5197b;
            }
            interfaceC0548u.b(this, j9);
        }
    }

    @Override // L0.InterfaceC0547t
    public final void c(InterfaceC0548u interfaceC0548u) {
        InterfaceC0547t interfaceC0547t = this.f5201f;
        int i7 = A0.A.f7a;
        interfaceC0547t.c(this);
    }

    @Override // L0.U
    public final boolean continueLoading(long j) {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        return interfaceC0548u != null && interfaceC0548u.continueLoading(j);
    }

    @Override // L0.InterfaceC0548u
    public final long d(long j, F0.S s3) {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.d(j, s3);
    }

    public final void e(C0549v c0549v) {
        long j = this.f5202g;
        if (j == -9223372036854775807L) {
            j = this.f5197b;
        }
        AbstractC0529a abstractC0529a = this.f5199d;
        abstractC0529a.getClass();
        InterfaceC0548u interfaceC0548uA = abstractC0529a.a(c0549v, this.f5198c, j);
        this.f5200e = interfaceC0548uA;
        if (this.f5201f != null) {
            interfaceC0548uA.b(this, j);
        }
    }

    @Override // L0.U
    public final long getBufferedPositionUs() {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.getBufferedPositionUs();
    }

    @Override // L0.U
    public final long getNextLoadPositionUs() {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.getNextLoadPositionUs();
    }

    @Override // L0.InterfaceC0548u
    public final Z getTrackGroups() {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.getTrackGroups();
    }

    @Override // L0.U
    public final boolean isLoading() {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        return interfaceC0548u != null && interfaceC0548u.isLoading();
    }

    @Override // L0.InterfaceC0548u
    public final void maybeThrowPrepareError() {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        if (interfaceC0548u != null) {
            interfaceC0548u.maybeThrowPrepareError();
            return;
        }
        AbstractC0529a abstractC0529a = this.f5199d;
        if (abstractC0529a != null) {
            abstractC0529a.g();
        }
    }

    @Override // L0.InterfaceC0548u
    public final void n(long j) {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        interfaceC0548u.n(j);
    }

    @Override // L0.InterfaceC0548u
    public final long p(N0.b[] bVarArr, boolean[] zArr, T[] tArr, boolean[] zArr2, long j) {
        long j9;
        long j10 = this.f5202g;
        if (j10 == -9223372036854775807L || j != this.f5197b) {
            j9 = j;
        } else {
            this.f5202g = -9223372036854775807L;
            j9 = j10;
        }
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.p(bVarArr, zArr, tArr, zArr2, j9);
    }

    @Override // L0.InterfaceC0548u
    public final long readDiscontinuity() {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.readDiscontinuity();
    }

    @Override // L0.U
    public final void reevaluateBuffer(long j) {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        interfaceC0548u.reevaluateBuffer(j);
    }

    @Override // L0.InterfaceC0548u
    public final long seekToUs(long j) {
        InterfaceC0548u interfaceC0548u = this.f5200e;
        int i7 = A0.A.f7a;
        return interfaceC0548u.seekToUs(j);
    }
}
