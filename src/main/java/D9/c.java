package D9;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1527a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1529c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1535i;
    public long j;
    public final /* synthetic */ d k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1530d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1528b = 0;

    public c(d dVar, String str, int i7) {
        this.k = dVar;
        this.f1527a = i7;
        this.f1529c = ((E9.b) dVar.f1536a).e(str);
    }

    public final void a() {
        if (this.f1531e) {
            throw new IllegalStateException("Already finished");
        }
    }

    public final void b(int i7, long j) {
        a();
        this.f1533g = i7;
        this.f1534h = j;
    }
}
