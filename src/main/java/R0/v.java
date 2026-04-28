package R0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f6897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f6898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6900d;

    public v(long[] jArr, long[] jArr2, long j) {
        A0.b.e(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z3 = length > 0;
        this.f6900d = z3;
        if (!z3 || jArr2[0] <= 0) {
            this.f6897a = jArr;
            this.f6898b = jArr2;
        } else {
            int i7 = length + 1;
            long[] jArr3 = new long[i7];
            this.f6897a = jArr3;
            long[] jArr4 = new long[i7];
            this.f6898b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f6899c = j;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f6899c;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        if (!this.f6900d) {
            C c5 = C.f6788c;
            return new A(c5, c5);
        }
        long[] jArr = this.f6898b;
        int iF = A0.A.f(jArr, j, true);
        long j9 = jArr[iF];
        long[] jArr2 = this.f6897a;
        C c8 = new C(j9, jArr2[iF]);
        if (j9 == j || iF == jArr.length - 1) {
            return new A(c8, c8);
        }
        int i7 = iF + 1;
        return new A(c8, new C(jArr[i7], jArr2[i7]));
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return this.f6900d;
    }
}
