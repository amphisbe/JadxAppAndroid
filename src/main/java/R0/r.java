package R0;

/* JADX INFO: loaded from: classes.dex */
public class r implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6877a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6879c;

    public r(s sVar, long j) {
        this.f6879c = sVar;
        this.f6878b = j;
    }

    @Override // R0.B
    public final long getDurationUs() {
        switch (this.f6877a) {
            case 0:
                return ((s) this.f6879c).c();
            default:
                return this.f6878b;
        }
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        switch (this.f6877a) {
            case 0:
                s sVar = (s) this.f6879c;
                A0.b.h(sVar.k);
                qc.c cVar = sVar.k;
                long[] jArr = (long[]) cVar.f36529b;
                int iF = A0.A.f(jArr, A0.A.k((((long) sVar.f6884e) * j) / 1000000, 0L, sVar.j - 1), false);
                long j9 = iF == -1 ? 0L : jArr[iF];
                long[] jArr2 = (long[]) cVar.f36530c;
                long j10 = iF != -1 ? jArr2[iF] : 0L;
                int i7 = sVar.f6884e;
                long j11 = (j9 * 1000000) / ((long) i7);
                long j12 = this.f6878b;
                C c5 = new C(j11, j10 + j12);
                if (j11 == j || iF == jArr.length - 1) {
                    return new A(c5, c5);
                }
                int i9 = iF + 1;
                return new A(c5, new C((jArr[i9] * 1000000) / ((long) i7), j12 + jArr2[i9]));
            default:
                return (A) this.f6879c;
        }
    }

    @Override // R0.B
    public final boolean isSeekable() {
        switch (this.f6877a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public r(long j) {
        this(j, 0L);
    }

    public r(long j, long j9) {
        this.f6878b = j;
        C c5 = j9 == 0 ? C.f6788c : new C(0L, j9);
        this.f6879c = new A(c5, c5);
    }
}
