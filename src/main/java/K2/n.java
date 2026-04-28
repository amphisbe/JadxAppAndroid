package K2;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f4645b = new n(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f4646c = new n(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f4647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f4648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f4649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final B2.g f4650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f4651h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4652a;

    static {
        n nVar = new n(1);
        f4647d = nVar;
        f4648e = new n(3);
        f4649f = nVar;
        f4650g = B2.g.a(nVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f4651h = true;
    }

    public /* synthetic */ n(int i7) {
        this.f4652a = i7;
    }

    public final int a(int i7, int i9, int i10, int i11) {
        switch (this.f4652a) {
            case 0:
                if (b(i7, i9, i10, i11) != 1.0f) {
                    break;
                }
                break;
            case 2:
                if (f4651h) {
                }
                break;
        }
        return 2;
    }

    public final float b(int i7, int i9, int i10, int i11) {
        switch (this.f4652a) {
            case 0:
                return Math.min(1.0f, f4645b.b(i7, i9, i10, i11));
            case 1:
                return Math.max(i10 / i7, i11 / i9);
            case 2:
                if (f4651h) {
                    return Math.min(i10 / i7, i11 / i9);
                }
                return Math.max(i9 / i11, i7 / i10) != 0 ? 1.0f / Integer.highestOneBit(r2) : 1.0f;
            default:
                return 1.0f;
        }
    }
}
