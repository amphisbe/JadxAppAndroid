package f1;

import R0.A;
import R0.C;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC3425f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f31736f;

    public h(long j, int i7, long j9, long j10, long[] jArr) {
        this.f31731a = j;
        this.f31732b = i7;
        this.f31733c = j9;
        this.f31736f = jArr;
        this.f31734d = j10;
        this.f31735e = j10 != -1 ? j + j10 : -1L;
    }

    @Override // f1.InterfaceC3425f
    public final long a() {
        return this.f31735e;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f31733c;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        double d9;
        boolean zIsSeekable = isSeekable();
        int i7 = this.f31732b;
        long j9 = this.f31731a;
        if (!zIsSeekable) {
            C c5 = new C(0L, j9 + ((long) i7));
            return new A(c5, c5);
        }
        long jK = A0.A.k(j, 0L, this.f31733c);
        double d10 = (jK * 100.0d) / this.f31733c;
        double d11 = 0.0d;
        if (d10 <= 0.0d) {
            d9 = 256.0d;
        } else if (d10 >= 100.0d) {
            d9 = 256.0d;
            d11 = 256.0d;
        } else {
            int i9 = (int) d10;
            long[] jArr = this.f31736f;
            A0.b.h(jArr);
            double d12 = jArr[i9];
            d11 = (((i9 == 99 ? 256.0d : jArr[i9 + 1]) - d12) * (d10 - ((double) i9))) + d12;
            d9 = 256.0d;
        }
        double d13 = d11 / d9;
        long j10 = this.f31734d;
        C c8 = new C(jK, j9 + A0.A.k(Math.round(d13 * j10), i7, j10 - 1));
        return new A(c8, c8);
    }

    @Override // f1.InterfaceC3425f
    public final long getTimeUs(long j) {
        long j9 = j - this.f31731a;
        if (!isSeekable() || j9 <= this.f31732b) {
            return 0L;
        }
        long[] jArr = this.f31736f;
        A0.b.h(jArr);
        double d9 = (j9 * 256.0d) / this.f31734d;
        int iF = A0.A.f(jArr, (long) d9, true);
        long j10 = this.f31733c;
        long j11 = (((long) iF) * j10) / 100;
        long j12 = jArr[iF];
        int i7 = iF + 1;
        long j13 = (j10 * ((long) i7)) / 100;
        return Math.round((j12 == (iF == 99 ? 256L : jArr[i7]) ? 0.0d : (d9 - j12) / (r0 - j12)) * (j13 - j11)) + j11;
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return this.f31736f != null;
    }
}
