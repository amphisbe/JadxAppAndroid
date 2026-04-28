package s1;

import A0.A;
import R0.B;
import R0.C;

/* JADX INFO: renamed from: s1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4406f implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4405e f37229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37233e;

    public C4406f(C4405e c4405e, int i7, long j, long j9) {
        this.f37229a = c4405e;
        this.f37230b = i7;
        this.f37231c = j;
        long j10 = (j9 - j) / ((long) c4405e.f37226d);
        this.f37232d = j10;
        this.f37233e = A.z(j10 * ((long) i7), 1000000L, c4405e.f37225c);
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f37233e;
    }

    @Override // R0.B
    public final R0.A getSeekPoints(long j) {
        C4405e c4405e = this.f37229a;
        long j9 = ((long) c4405e.f37225c) * j;
        int i7 = this.f37230b;
        long j10 = j9 / (((long) i7) * 1000000);
        long j11 = this.f37232d - 1;
        long jK = A.k(j10, 0L, j11);
        int i9 = c4405e.f37226d;
        long j12 = this.f37231c;
        long jZ = A.z(jK * ((long) i7), 1000000L, c4405e.f37225c);
        C c5 = new C(jZ, (((long) i9) * jK) + j12);
        if (jZ >= j || jK == j11) {
            return new R0.A(c5, c5);
        }
        long j13 = jK + 1;
        return new R0.A(c5, new C(A.z(j13 * ((long) i7), 1000000L, c4405e.f37225c), (((long) i9) * j13) + j12));
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }
}
