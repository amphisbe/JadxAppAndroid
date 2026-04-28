package S;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7138i;

    public final float a(long j) {
        if (j < this.f7134e) {
            return 0.0f;
        }
        long j9 = this.f7136g;
        if (j9 < 0 || j < j9) {
            return g.b((j - r0) / this.f7130a, 0.0f, 1.0f) * 0.5f;
        }
        float f5 = this.f7137h;
        return (g.b((j - j9) / this.f7138i, 0.0f, 1.0f) * f5) + (1.0f - f5);
    }
}
