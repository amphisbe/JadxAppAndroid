package L0;

import y0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0548u, InterfaceC0547t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0548u f5006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0547t f5008c;

    public C(InterfaceC0548u interfaceC0548u, long j) {
        this.f5006a = interfaceC0548u;
        this.f5007b = j;
    }

    @Override // L0.InterfaceC0547t
    public final void a(U u10) {
        InterfaceC0547t interfaceC0547t = this.f5008c;
        interfaceC0547t.getClass();
        interfaceC0547t.a(this);
    }

    @Override // L0.InterfaceC0548u
    public final void b(InterfaceC0547t interfaceC0547t, long j) {
        this.f5008c = interfaceC0547t;
        this.f5006a.b(this, j - this.f5007b);
    }

    @Override // L0.InterfaceC0547t
    public final void c(InterfaceC0548u interfaceC0548u) {
        InterfaceC0547t interfaceC0547t = this.f5008c;
        interfaceC0547t.getClass();
        interfaceC0547t.c(this);
    }

    @Override // L0.U
    public final boolean continueLoading(long j) {
        return this.f5006a.continueLoading(j - this.f5007b);
    }

    @Override // L0.InterfaceC0548u
    public final long d(long j, F0.S s3) {
        long j9 = this.f5007b;
        return this.f5006a.d(j - j9, s3) + j9;
    }

    @Override // L0.U
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f5006a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f5007b + bufferedPositionUs;
    }

    @Override // L0.U
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f5006a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f5007b + nextLoadPositionUs;
    }

    @Override // L0.InterfaceC0548u
    public final Z getTrackGroups() {
        return this.f5006a.getTrackGroups();
    }

    @Override // L0.U
    public final boolean isLoading() {
        return this.f5006a.isLoading();
    }

    @Override // L0.InterfaceC0548u
    public final void maybeThrowPrepareError() {
        this.f5006a.maybeThrowPrepareError();
    }

    @Override // L0.InterfaceC0548u
    public final void n(long j) {
        this.f5006a.n(j - this.f5007b);
    }

    @Override // L0.InterfaceC0548u
    public final long p(N0.b[] bVarArr, boolean[] zArr, T[] tArr, boolean[] zArr2, long j) {
        T[] tArr2 = new T[tArr.length];
        int i7 = 0;
        while (true) {
            T t10 = null;
            if (i7 >= tArr.length) {
                break;
            }
            D d9 = (D) tArr[i7];
            if (d9 != null) {
                t10 = d9.f5009a;
            }
            tArr2[i7] = t10;
            i7++;
        }
        long j9 = this.f5007b;
        long jP = this.f5006a.p(bVarArr, zArr, tArr2, zArr2, j - j9);
        for (int i9 = 0; i9 < tArr.length; i9++) {
            T t11 = tArr2[i9];
            if (t11 == null) {
                tArr[i9] = null;
            } else {
                T t12 = tArr[i9];
                if (t12 == null || ((D) t12).f5009a != t11) {
                    tArr[i9] = new D(t11, j9);
                }
            }
        }
        return jP + j9;
    }

    @Override // L0.InterfaceC0548u
    public final long readDiscontinuity() {
        long discontinuity = this.f5006a.readDiscontinuity();
        if (discontinuity == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f5007b + discontinuity;
    }

    @Override // L0.U
    public final void reevaluateBuffer(long j) {
        this.f5006a.reevaluateBuffer(j - this.f5007b);
    }

    @Override // L0.InterfaceC0548u
    public final long seekToUs(long j) {
        long j9 = this.f5007b;
        return this.f5006a.seekToUs(j - j9) + j9;
    }
}
