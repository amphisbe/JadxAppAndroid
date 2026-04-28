package androidx.constraintlayout.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f9534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f9536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f9537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f9539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f9540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9541i;
    public int[] j;
    public boolean[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9542l;

    public final void a(float f5, int i7) {
        int i9 = this.f9538f;
        int[] iArr = this.f9536d;
        if (i9 >= iArr.length) {
            this.f9536d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f9537e;
            this.f9537e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f9536d;
        int i10 = this.f9538f;
        iArr2[i10] = i7;
        float[] fArr2 = this.f9537e;
        this.f9538f = i10 + 1;
        fArr2[i10] = f5;
    }

    public final void b(int i7, int i9) {
        int i10 = this.f9535c;
        int[] iArr = this.f9533a;
        if (i10 >= iArr.length) {
            this.f9533a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f9534b;
            this.f9534b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f9533a;
        int i11 = this.f9535c;
        iArr3[i11] = i7;
        int[] iArr4 = this.f9534b;
        this.f9535c = i11 + 1;
        iArr4[i11] = i9;
    }

    public final void c(int i7, String str) {
        int i9 = this.f9541i;
        int[] iArr = this.f9539g;
        if (i9 >= iArr.length) {
            this.f9539g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f9540h;
            this.f9540h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f9539g;
        int i10 = this.f9541i;
        iArr2[i10] = i7;
        String[] strArr2 = this.f9540h;
        this.f9541i = i10 + 1;
        strArr2[i10] = str;
    }

    public final void d(int i7, boolean z3) {
        int i9 = this.f9542l;
        int[] iArr = this.j;
        if (i9 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.k;
            this.k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i10 = this.f9542l;
        iArr2[i10] = i7;
        boolean[] zArr2 = this.k;
        this.f9542l = i10 + 1;
        zArr2[i10] = z3;
    }
}
