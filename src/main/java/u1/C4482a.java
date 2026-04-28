package u1;

/* JADX INFO: renamed from: u1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4482a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37724i;
    public final /* synthetic */ C4483b j;

    public C4482a(C4483b c4483b, int i7, int i9) {
        this.j = c4483b;
        this.f37716a = i7;
        this.f37717b = i9;
        a();
    }

    public final void a() {
        C4483b c4483b = this.j;
        int[] iArr = c4483b.f37726a;
        int[] iArr2 = c4483b.f37727b;
        int i7 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = this.f37716a; i15 <= this.f37717b; i15++) {
            int i16 = iArr[i15];
            i12 += iArr2[i16];
            int i17 = (i16 >> 10) & 31;
            int i18 = (i16 >> 5) & 31;
            int i19 = i16 & 31;
            if (i17 > i9) {
                i9 = i17;
            }
            if (i17 < i7) {
                i7 = i17;
            }
            if (i18 > i10) {
                i10 = i18;
            }
            if (i18 < i13) {
                i13 = i18;
            }
            if (i19 > i11) {
                i11 = i19;
            }
            if (i19 < i14) {
                i14 = i19;
            }
        }
        this.f37719d = i7;
        this.f37720e = i9;
        this.f37721f = i13;
        this.f37722g = i10;
        this.f37723h = i14;
        this.f37724i = i11;
        this.f37718c = i12;
    }

    public final int b() {
        return ((this.f37724i - this.f37723h) + 1) * ((this.f37722g - this.f37721f) + 1) * ((this.f37720e - this.f37719d) + 1);
    }
}
