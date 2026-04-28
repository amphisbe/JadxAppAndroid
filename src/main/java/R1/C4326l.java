package r1;

/* JADX INFO: renamed from: r1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4326l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0.E f36720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36727h;

    public C4326l(R0.E e2) {
        this.f36720a = e2;
    }

    public final void a(byte[] bArr, int i7, int i9) {
        if (this.f36722c) {
            int i10 = this.f36725f;
            int i11 = (i7 + 1) - i10;
            if (i11 >= i9) {
                this.f36725f = (i9 - i7) + i10;
            } else {
                this.f36723d = ((bArr[i11] & 192) >> 6) == 0;
                this.f36722c = false;
            }
        }
    }
}
