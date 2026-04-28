package L0;

import y0.Z;

/* JADX INFO: renamed from: L0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0531c implements InterfaceC0548u, InterfaceC0547t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0548u f5151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0547t f5152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0530b[] f5153c = new C0530b[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5156f;

    public C0531c(InterfaceC0548u interfaceC0548u, boolean z3, long j, long j9) {
        this.f5151a = interfaceC0548u;
        this.f5154d = z3 ? j : -9223372036854775807L;
        this.f5155e = j;
        this.f5156f = j9;
    }

    @Override // L0.InterfaceC0547t
    public final void a(U u10) {
        InterfaceC0547t interfaceC0547t = this.f5152b;
        interfaceC0547t.getClass();
        interfaceC0547t.a(this);
    }

    @Override // L0.InterfaceC0548u
    public final void b(InterfaceC0547t interfaceC0547t, long j) {
        this.f5152b = interfaceC0547t;
        this.f5151a.b(this, j);
    }

    @Override // L0.InterfaceC0547t
    public final void c(InterfaceC0548u interfaceC0548u) {
        InterfaceC0547t interfaceC0547t = this.f5152b;
        interfaceC0547t.getClass();
        interfaceC0547t.c(this);
    }

    @Override // L0.U
    public final boolean continueLoading(long j) {
        return this.f5151a.continueLoading(j);
    }

    @Override // L0.InterfaceC0548u
    public final long d(long j, F0.S s3) {
        long j9 = this.f5155e;
        if (j == j9) {
            return j9;
        }
        long jK = A0.A.k(s3.f2704a, 0L, j - j9);
        long j10 = this.f5156f;
        long jK2 = A0.A.k(s3.f2705b, 0L, j10 == Long.MIN_VALUE ? Long.MAX_VALUE : j10 - j);
        if (jK != s3.f2704a || jK2 != s3.f2705b) {
            s3 = new F0.S(jK, jK2);
        }
        return this.f5151a.d(j, s3);
    }

    public final boolean e() {
        return this.f5154d != -9223372036854775807L;
    }

    @Override // L0.U
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f5151a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.f5156f;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // L0.U
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f5151a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.f5156f;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // L0.InterfaceC0548u
    public final Z getTrackGroups() {
        return this.f5151a.getTrackGroups();
    }

    @Override // L0.U
    public final boolean isLoading() {
        return this.f5151a.isLoading();
    }

    @Override // L0.InterfaceC0548u
    public final void maybeThrowPrepareError() {
        this.f5151a.maybeThrowPrepareError();
    }

    @Override // L0.InterfaceC0548u
    public final void n(long j) {
        this.f5151a.n(j);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:69:0x00e4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0124  */
    @Override // L0.InterfaceC0548u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long p(N0.b[] r16, boolean[] r17, L0.T[] r18, boolean[] r19, long r20) {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.C0531c.p(N0.b[], boolean[], L0.T[], boolean[], long):long");
    }

    @Override // L0.InterfaceC0548u
    public final long readDiscontinuity() {
        if (e()) {
            long j = this.f5154d;
            this.f5154d = -9223372036854775807L;
            long discontinuity = readDiscontinuity();
            return discontinuity != -9223372036854775807L ? discontinuity : j;
        }
        long discontinuity2 = this.f5151a.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        A0.b.g(discontinuity2 >= this.f5155e);
        long j9 = this.f5156f;
        A0.b.g(j9 == Long.MIN_VALUE || discontinuity2 <= j9);
        return discontinuity2;
    }

    @Override // L0.U
    public final void reevaluateBuffer(long j) {
        this.f5151a.reevaluateBuffer(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // L0.InterfaceC0548u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long seekToUs(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f5154d = r0
            L0.b[] r0 = r5.f5153c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.f5149b = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            L0.u r0 = r5.f5151a
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L33
            long r6 = r5.f5155e
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            long r6 = r5.f5156f
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L33
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L34
        L33:
            r2 = 1
        L34:
            A0.b.g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.C0531c.seekToUs(long):long");
    }
}
