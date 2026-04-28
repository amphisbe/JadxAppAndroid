package R0;

/* JADX INFO: renamed from: R0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0622e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6844d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6848h;

    public C0622e(long j, long j9, long j10, long j11, long j12, long j13) {
        this.f6841a = j;
        this.f6842b = j9;
        this.f6845e = j10;
        this.f6846f = j11;
        this.f6847g = j12;
        this.f6843c = j13;
        this.f6848h = a(j9, 0L, j10, j11, j12, j13);
    }

    public static long a(long j, long j9, long j10, long j11, long j12, long j13) {
        if (j11 + 1 >= j12 || j9 + 1 >= j10) {
            return j11;
        }
        long j14 = (long) ((j - j9) * ((j12 - j11) / (j10 - j9)));
        return A0.A.k(((j14 + j11) - j13) - (j14 / 20), j11, j12 - 1);
    }
}
