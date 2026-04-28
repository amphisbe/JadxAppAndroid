package F0;

/* JADX INFO: renamed from: F0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0461h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2778d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2779e = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2781g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2782h = -9223372036854775807L;
    public float k = 0.97f;
    public float j = 1.03f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2784l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2785m = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2780f = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2783i = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f2786n = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2787o = -9223372036854775807L;

    public C0461h(long j, long j9, float f5) {
        this.f2775a = j;
        this.f2776b = j9;
        this.f2777c = f5;
    }

    public final void a() {
        long j = this.f2778d;
        if (j != -9223372036854775807L) {
            long j9 = this.f2779e;
            if (j9 != -9223372036854775807L) {
                j = j9;
            }
            long j10 = this.f2781g;
            if (j10 != -9223372036854775807L && j < j10) {
                j = j10;
            }
            long j11 = this.f2782h;
            if (j11 != -9223372036854775807L && j > j11) {
                j = j11;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f2780f == j) {
            return;
        }
        this.f2780f = j;
        this.f2783i = j;
        this.f2786n = -9223372036854775807L;
        this.f2787o = -9223372036854775807L;
        this.f2785m = -9223372036854775807L;
    }
}
