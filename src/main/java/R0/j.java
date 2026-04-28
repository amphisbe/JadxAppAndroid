package R0;

/* JADX INFO: loaded from: classes.dex */
public class j implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6865g;

    public j(long j, long j9, int i7, int i9, boolean z3) {
        this.f6859a = j;
        this.f6860b = j9;
        this.f6861c = i9 == -1 ? 1 : i9;
        this.f6863e = i7;
        this.f6865g = z3;
        if (j == -1) {
            this.f6862d = -1L;
            this.f6864f = -9223372036854775807L;
        } else {
            long j10 = j - j9;
            this.f6862d = j10;
            this.f6864f = (Math.max(0L, j10) * 8000000) / ((long) i7);
        }
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f6864f;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        long j9 = this.f6862d;
        long j10 = this.f6860b;
        if (j9 == -1 && !this.f6865g) {
            C c5 = new C(0L, j10);
            return new A(c5, c5);
        }
        int i7 = this.f6863e;
        long j11 = this.f6861c;
        long jMin = (((((long) i7) * j) / 8000000) / j11) * j11;
        if (j9 != -1) {
            jMin = Math.min(jMin, j9 - j11);
        }
        long jMax = Math.max(jMin, 0L) + j10;
        long jMax2 = (Math.max(0L, jMax - j10) * 8000000) / ((long) i7);
        C c8 = new C(jMax2, jMax);
        if (j9 != -1 && jMax2 < j) {
            long j12 = jMax + j11;
            if (j12 < this.f6859a) {
                return new A(c8, new C((Math.max(0L, j12 - j10) * 8000000) / ((long) i7), j12));
            }
        }
        return new A(c8, c8);
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return this.f6862d != -1 || this.f6865g;
    }
}
