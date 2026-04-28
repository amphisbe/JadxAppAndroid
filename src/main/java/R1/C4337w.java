package r1;

/* JADX INFO: renamed from: r1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4337w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.y f36849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.u f36850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f36856i;

    public C4337w(int i7) {
        this.f36848a = i7;
        switch (i7) {
            case 1:
                this.f36849b = new A0.y(0L);
                this.f36854g = -9223372036854775807L;
                this.f36855h = -9223372036854775807L;
                this.f36856i = -9223372036854775807L;
                this.f36850c = new A0.u();
                break;
            default:
                this.f36849b = new A0.y(0L);
                this.f36854g = -9223372036854775807L;
                this.f36855h = -9223372036854775807L;
                this.f36856i = -9223372036854775807L;
                this.f36850c = new A0.u();
                break;
        }
    }

    public static int b(int i7, byte[] bArr) {
        return (bArr[i7 + 3] & 255) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7 + 2] & 255) << 8);
    }

    public static long c(A0.u uVar) {
        int i7 = uVar.f68a;
        if (uVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        uVar.c(bArr, 0, 9);
        uVar.y(i7);
        byte b8 = bArr[0];
        if ((b8 & 196) == 68) {
            byte b10 = bArr[2];
            if ((b10 & 4) == 4) {
                byte b11 = bArr[4];
                if ((b11 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b8;
                    long j9 = b10;
                    return ((j9 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j9 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b11) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(R0.k kVar) {
        switch (this.f36848a) {
            case 0:
                byte[] bArr = A0.A.f12f;
                A0.u uVar = this.f36850c;
                uVar.getClass();
                uVar.w(bArr, bArr.length);
                this.f36851d = true;
                kVar.f6871f = 0;
                break;
            default:
                byte[] bArr2 = A0.A.f12f;
                A0.u uVar2 = this.f36850c;
                uVar2.getClass();
                uVar2.w(bArr2, bArr2.length);
                this.f36851d = true;
                kVar.f6871f = 0;
                break;
        }
    }
}
