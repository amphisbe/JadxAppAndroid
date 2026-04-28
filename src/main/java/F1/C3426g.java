package f1;

import R0.A;
import R0.C;

/* JADX INFO: renamed from: f1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3426g implements InterfaceC3425f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f31727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f31728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31730d;

    public C3426g(long[] jArr, long[] jArr2, long j, long j9) {
        this.f31727a = jArr;
        this.f31728b = jArr2;
        this.f31729c = j;
        this.f31730d = j9;
    }

    @Override // f1.InterfaceC3425f
    public final long a() {
        return this.f31730d;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f31729c;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        long[] jArr = this.f31727a;
        int iF = A0.A.f(jArr, j, true);
        long j9 = jArr[iF];
        long[] jArr2 = this.f31728b;
        C c5 = new C(j9, jArr2[iF]);
        if (j9 >= j || iF == jArr.length - 1) {
            return new A(c5, c5);
        }
        int i7 = iF + 1;
        return new A(c5, new C(jArr[i7], jArr2[i7]));
    }

    @Override // f1.InterfaceC3425f
    public final long getTimeUs(long j) {
        return this.f31727a[A0.A.f(this.f31728b, j, true)];
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }
}
