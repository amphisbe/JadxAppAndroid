package n;

/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34642h;

    public final void a(int i7, int i9) {
        this.f34637c = i7;
        this.f34638d = i9;
        this.f34642h = true;
        if (this.f34641g) {
            if (i9 != Integer.MIN_VALUE) {
                this.f34635a = i9;
            }
            if (i7 != Integer.MIN_VALUE) {
                this.f34636b = i7;
                return;
            }
            return;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f34635a = i7;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f34636b = i9;
        }
    }
}
