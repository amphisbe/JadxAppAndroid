package E9;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2410e;

    public m(int i7, int i9, int i10, long j) {
        this.f2410e = i7;
        this.f2406a = i9;
        this.f2407b = i10;
        this.f2409d = j;
        this.f2408c = Double.MIN_VALUE;
    }

    public static int a(int i7, int i9, int i10, long j, int i11) {
        if (i7 <= 3 || i7 == 26) {
            return i9;
        }
        for (int i12 = 1; i12 <= 32; i12 *= 2) {
            int iM = n.m(((long) ((i11 * i12) + ((((~i10) + 1) & (i12 - 1)) + i10))) - j);
            if ((1 << iM) == i12) {
                return iM;
            }
        }
        return 3;
    }

    public m(int i7, int i9, double d9) {
        this.f2410e = i7;
        this.f2406a = 3;
        this.f2407b = i9;
        this.f2408c = d9;
        this.f2409d = Long.MIN_VALUE;
    }
}
