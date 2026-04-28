package t;

import R5.l;
import Za.J;
import java.util.Arrays;

/* JADX INFO: renamed from: t.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4427e extends C4424b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C4429g[] f37388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C4429g[] f37389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public J f37391i;

    @Override // t.C4424b
    public final C4429g d(boolean[] zArr) {
        int i7 = -1;
        for (int i9 = 0; i9 < this.f37390h; i9++) {
            C4429g[] c4429gArr = this.f37388f;
            C4429g c4429g = c4429gArr[i9];
            if (!zArr[c4429g.f37394b]) {
                J j = this.f37391i;
                j.f8936b = c4429g;
                int i10 = 8;
                if (i7 == -1) {
                    while (i10 >= 0) {
                        float f5 = ((C4429g) j.f8936b).f37400h[i10];
                        if (f5 <= 0.0f) {
                            if (f5 < 0.0f) {
                                i7 = i9;
                                break;
                            }
                            i10--;
                        }
                    }
                } else {
                    C4429g c4429g2 = c4429gArr[i7];
                    while (true) {
                        if (i10 >= 0) {
                            float f10 = c4429g2.f37400h[i10];
                            float f11 = ((C4429g) j.f8936b).f37400h[i10];
                            if (f11 == f10) {
                                i10--;
                            } else if (f11 < f10) {
                            }
                        }
                    }
                }
            }
        }
        if (i7 == -1) {
            return null;
        }
        return this.f37388f[i7];
    }

    @Override // t.C4424b
    public final boolean e() {
        return this.f37390h == 0;
    }

    @Override // t.C4424b
    public final void i(C4425c c4425c, C4424b c4424b, boolean z3) {
        C4429g c4429g = c4424b.f37368a;
        if (c4429g == null) {
            return;
        }
        C4423a c4423a = c4424b.f37371d;
        int iD = c4423a.d();
        for (int i7 = 0; i7 < iD; i7++) {
            C4429g c4429gE = c4423a.e(i7);
            float f5 = c4423a.f(i7);
            J j = this.f37391i;
            j.f8936b = c4429gE;
            boolean z7 = c4429gE.f37393a;
            float[] fArr = c4429g.f37400h;
            if (z7) {
                boolean z10 = true;
                for (int i9 = 0; i9 < 9; i9++) {
                    float[] fArr2 = ((C4429g) j.f8936b).f37400h;
                    float f10 = (fArr[i9] * f5) + fArr2[i9];
                    fArr2[i9] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        ((C4429g) j.f8936b).f37400h[i9] = 0.0f;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    ((C4427e) j.f8937c).k((C4429g) j.f8936b);
                }
            } else {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = fArr[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f5;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        ((C4429g) j.f8936b).f37400h[i10] = f12;
                    } else {
                        ((C4429g) j.f8936b).f37400h[i10] = 0.0f;
                    }
                }
                j(c4429gE);
            }
            this.f37369b = (c4424b.f37369b * f5) + this.f37369b;
        }
        k(c4429g);
    }

    public final void j(C4429g c4429g) {
        int i7;
        int i9 = this.f37390h + 1;
        C4429g[] c4429gArr = this.f37388f;
        if (i9 > c4429gArr.length) {
            C4429g[] c4429gArr2 = (C4429g[]) Arrays.copyOf(c4429gArr, c4429gArr.length * 2);
            this.f37388f = c4429gArr2;
            this.f37389g = (C4429g[]) Arrays.copyOf(c4429gArr2, c4429gArr2.length * 2);
        }
        C4429g[] c4429gArr3 = this.f37388f;
        int i10 = this.f37390h;
        c4429gArr3[i10] = c4429g;
        int i11 = i10 + 1;
        this.f37390h = i11;
        if (i11 > 1 && c4429gArr3[i10].f37394b > c4429g.f37394b) {
            int i12 = 0;
            while (true) {
                i7 = this.f37390h;
                if (i12 >= i7) {
                    break;
                }
                this.f37389g[i12] = this.f37388f[i12];
                i12++;
            }
            Arrays.sort(this.f37389g, 0, i7, new l(5));
            for (int i13 = 0; i13 < this.f37390h; i13++) {
                this.f37388f[i13] = this.f37389g[i13];
            }
        }
        c4429g.f37393a = true;
        c4429g.a(this);
    }

    public final void k(C4429g c4429g) {
        int i7 = 0;
        while (i7 < this.f37390h) {
            if (this.f37388f[i7] == c4429g) {
                while (true) {
                    int i9 = this.f37390h;
                    if (i7 >= i9 - 1) {
                        this.f37390h = i9 - 1;
                        c4429g.f37393a = false;
                        return;
                    } else {
                        C4429g[] c4429gArr = this.f37388f;
                        int i10 = i7 + 1;
                        c4429gArr[i7] = c4429gArr[i10];
                        i7 = i10;
                    }
                }
            } else {
                i7++;
            }
        }
    }

    @Override // t.C4424b
    public final String toString() {
        String str = " goal -> (" + this.f37369b + ") : ";
        for (int i7 = 0; i7 < this.f37390h; i7++) {
            C4429g c4429g = this.f37388f[i7];
            J j = this.f37391i;
            j.f8936b = c4429g;
            str = str + j + " ";
        }
        return str;
    }
}
