package t;

import java.util.Arrays;

/* JADX INFO: renamed from: t.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4429g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37393a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f37397e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37402l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37394b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37395c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37396d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37398f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f37399g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f37400h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4424b[] f37401i = new C4424b[16];
    public int j = 0;
    public int k = 0;

    public C4429g(int i7) {
        this.f37402l = i7;
    }

    public final void a(C4424b c4424b) {
        int i7 = 0;
        while (true) {
            int i9 = this.j;
            if (i7 >= i9) {
                C4424b[] c4424bArr = this.f37401i;
                if (i9 >= c4424bArr.length) {
                    this.f37401i = (C4424b[]) Arrays.copyOf(c4424bArr, c4424bArr.length * 2);
                }
                C4424b[] c4424bArr2 = this.f37401i;
                int i10 = this.j;
                c4424bArr2[i10] = c4424b;
                this.j = i10 + 1;
                return;
            }
            if (this.f37401i[i7] == c4424b) {
                return;
            } else {
                i7++;
            }
        }
    }

    public final void b(C4424b c4424b) {
        int i7 = this.j;
        int i9 = 0;
        while (i9 < i7) {
            if (this.f37401i[i9] == c4424b) {
                while (i9 < i7 - 1) {
                    C4424b[] c4424bArr = this.f37401i;
                    int i10 = i9 + 1;
                    c4424bArr[i9] = c4424bArr[i10];
                    i9 = i10;
                }
                this.j--;
                return;
            }
            i9++;
        }
    }

    public final void c() {
        this.f37402l = 5;
        this.f37396d = 0;
        this.f37394b = -1;
        this.f37395c = -1;
        this.f37397e = 0.0f;
        this.f37398f = false;
        int i7 = this.j;
        for (int i9 = 0; i9 < i7; i9++) {
            this.f37401i[i9] = null;
        }
        this.j = 0;
        this.k = 0;
        this.f37393a = false;
        Arrays.fill(this.f37400h, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f37394b - ((C4429g) obj).f37394b;
    }

    public final void d(C4425c c4425c, float f5) {
        this.f37397e = f5;
        this.f37398f = true;
        int i7 = this.j;
        this.f37395c = -1;
        for (int i9 = 0; i9 < i7; i9++) {
            this.f37401i[i9].h(c4425c, this, false);
        }
        this.j = 0;
    }

    public final void e(C4425c c4425c, C4424b c4424b) {
        int i7 = this.j;
        for (int i9 = 0; i9 < i7; i9++) {
            this.f37401i[i9].i(c4425c, c4424b, false);
        }
        this.j = 0;
    }

    public final String toString() {
        return "" + this.f37394b;
    }
}
