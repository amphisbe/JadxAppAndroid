package t;

import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: renamed from: t.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4423a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4424b f37360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2.f f37361c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37359a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37362d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f37363e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f37364f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f37365g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37366h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37367i = -1;
    public boolean j = false;

    public C4423a(C4424b c4424b, a2.f fVar) {
        this.f37360b = c4424b;
        this.f37361c = fVar;
    }

    public final void a(C4429g c4429g, float f5, boolean z3) {
        if (f5 <= -0.001f || f5 >= 0.001f) {
            int i7 = this.f37366h;
            C4424b c4424b = this.f37360b;
            if (i7 == -1) {
                this.f37366h = 0;
                this.f37365g[0] = f5;
                this.f37363e[0] = c4429g.f37394b;
                this.f37364f[0] = -1;
                c4429g.k++;
                c4429g.a(c4424b);
                this.f37359a++;
                if (this.j) {
                    return;
                }
                int i9 = this.f37367i + 1;
                this.f37367i = i9;
                int[] iArr = this.f37363e;
                if (i9 >= iArr.length) {
                    this.j = true;
                    this.f37367i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i10 = -1;
            for (int i11 = 0; i7 != -1 && i11 < this.f37359a; i11++) {
                int i12 = this.f37363e[i7];
                int i13 = c4429g.f37394b;
                if (i12 == i13) {
                    float[] fArr = this.f37365g;
                    float f10 = fArr[i7] + f5;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i7] = f10;
                    if (f10 == 0.0f) {
                        if (i7 == this.f37366h) {
                            this.f37366h = this.f37364f[i7];
                        } else {
                            int[] iArr2 = this.f37364f;
                            iArr2[i10] = iArr2[i7];
                        }
                        if (z3) {
                            c4429g.b(c4424b);
                        }
                        if (this.j) {
                            this.f37367i = i7;
                        }
                        c4429g.k--;
                        this.f37359a--;
                        return;
                    }
                    return;
                }
                if (i12 < i13) {
                    i10 = i7;
                }
                i7 = this.f37364f[i7];
            }
            int length = this.f37367i;
            int i14 = length + 1;
            if (this.j) {
                int[] iArr3 = this.f37363e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i14;
            }
            int[] iArr4 = this.f37363e;
            if (length >= iArr4.length && this.f37359a < iArr4.length) {
                int i15 = 0;
                while (true) {
                    int[] iArr5 = this.f37363e;
                    if (i15 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i15] == -1) {
                        length = i15;
                        break;
                    }
                    i15++;
                }
            }
            int[] iArr6 = this.f37363e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i16 = this.f37362d * 2;
                this.f37362d = i16;
                this.j = false;
                this.f37367i = length - 1;
                this.f37365g = Arrays.copyOf(this.f37365g, i16);
                this.f37363e = Arrays.copyOf(this.f37363e, this.f37362d);
                this.f37364f = Arrays.copyOf(this.f37364f, this.f37362d);
            }
            this.f37363e[length] = c4429g.f37394b;
            this.f37365g[length] = f5;
            if (i10 != -1) {
                int[] iArr7 = this.f37364f;
                iArr7[length] = iArr7[i10];
                iArr7[i10] = length;
            } else {
                this.f37364f[length] = this.f37366h;
                this.f37366h = length;
            }
            c4429g.k++;
            c4429g.a(c4424b);
            this.f37359a++;
            if (!this.j) {
                this.f37367i++;
            }
            int i17 = this.f37367i;
            int[] iArr8 = this.f37363e;
            if (i17 >= iArr8.length) {
                this.j = true;
                this.f37367i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i7 = this.f37366h;
        for (int i9 = 0; i7 != -1 && i9 < this.f37359a; i9++) {
            C4429g c4429g = ((C4429g[]) this.f37361c.f9078d)[this.f37363e[i7]];
            if (c4429g != null) {
                c4429g.b(this.f37360b);
            }
            i7 = this.f37364f[i7];
        }
        this.f37366h = -1;
        this.f37367i = -1;
        this.j = false;
        this.f37359a = 0;
    }

    public final float c(C4429g c4429g) {
        int i7 = this.f37366h;
        for (int i9 = 0; i7 != -1 && i9 < this.f37359a; i9++) {
            if (this.f37363e[i7] == c4429g.f37394b) {
                return this.f37365g[i7];
            }
            i7 = this.f37364f[i7];
        }
        return 0.0f;
    }

    public final int d() {
        return this.f37359a;
    }

    public final C4429g e(int i7) {
        int i9 = this.f37366h;
        for (int i10 = 0; i9 != -1 && i10 < this.f37359a; i10++) {
            if (i10 == i7) {
                return ((C4429g[]) this.f37361c.f9078d)[this.f37363e[i9]];
            }
            i9 = this.f37364f[i9];
        }
        return null;
    }

    public final float f(int i7) {
        int i9 = this.f37366h;
        for (int i10 = 0; i9 != -1 && i10 < this.f37359a; i10++) {
            if (i10 == i7) {
                return this.f37365g[i9];
            }
            i9 = this.f37364f[i9];
        }
        return 0.0f;
    }

    public final void g(C4429g c4429g, float f5) {
        if (f5 == 0.0f) {
            h(c4429g, true);
            return;
        }
        int i7 = this.f37366h;
        C4424b c4424b = this.f37360b;
        if (i7 == -1) {
            this.f37366h = 0;
            this.f37365g[0] = f5;
            this.f37363e[0] = c4429g.f37394b;
            this.f37364f[0] = -1;
            c4429g.k++;
            c4429g.a(c4424b);
            this.f37359a++;
            if (this.j) {
                return;
            }
            int i9 = this.f37367i + 1;
            this.f37367i = i9;
            int[] iArr = this.f37363e;
            if (i9 >= iArr.length) {
                this.j = true;
                this.f37367i = iArr.length - 1;
                return;
            }
            return;
        }
        int i10 = -1;
        for (int i11 = 0; i7 != -1 && i11 < this.f37359a; i11++) {
            int i12 = this.f37363e[i7];
            int i13 = c4429g.f37394b;
            if (i12 == i13) {
                this.f37365g[i7] = f5;
                return;
            }
            if (i12 < i13) {
                i10 = i7;
            }
            i7 = this.f37364f[i7];
        }
        int length = this.f37367i;
        int i14 = length + 1;
        if (this.j) {
            int[] iArr2 = this.f37363e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i14;
        }
        int[] iArr3 = this.f37363e;
        if (length >= iArr3.length && this.f37359a < iArr3.length) {
            int i15 = 0;
            while (true) {
                int[] iArr4 = this.f37363e;
                if (i15 >= iArr4.length) {
                    break;
                }
                if (iArr4[i15] == -1) {
                    length = i15;
                    break;
                }
                i15++;
            }
        }
        int[] iArr5 = this.f37363e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i16 = this.f37362d * 2;
            this.f37362d = i16;
            this.j = false;
            this.f37367i = length - 1;
            this.f37365g = Arrays.copyOf(this.f37365g, i16);
            this.f37363e = Arrays.copyOf(this.f37363e, this.f37362d);
            this.f37364f = Arrays.copyOf(this.f37364f, this.f37362d);
        }
        this.f37363e[length] = c4429g.f37394b;
        this.f37365g[length] = f5;
        if (i10 != -1) {
            int[] iArr6 = this.f37364f;
            iArr6[length] = iArr6[i10];
            iArr6[i10] = length;
        } else {
            this.f37364f[length] = this.f37366h;
            this.f37366h = length;
        }
        c4429g.k++;
        c4429g.a(c4424b);
        int i17 = this.f37359a + 1;
        this.f37359a = i17;
        if (!this.j) {
            this.f37367i++;
        }
        int[] iArr7 = this.f37363e;
        if (i17 >= iArr7.length) {
            this.j = true;
        }
        if (this.f37367i >= iArr7.length) {
            this.j = true;
            this.f37367i = iArr7.length - 1;
        }
    }

    public final float h(C4429g c4429g, boolean z3) {
        int i7 = this.f37366h;
        if (i7 == -1) {
            return 0.0f;
        }
        int i9 = 0;
        int i10 = -1;
        while (i7 != -1 && i9 < this.f37359a) {
            if (this.f37363e[i7] == c4429g.f37394b) {
                if (i7 == this.f37366h) {
                    this.f37366h = this.f37364f[i7];
                } else {
                    int[] iArr = this.f37364f;
                    iArr[i10] = iArr[i7];
                }
                if (z3) {
                    c4429g.b(this.f37360b);
                }
                c4429g.k--;
                this.f37359a--;
                this.f37363e[i7] = -1;
                if (this.j) {
                    this.f37367i = i7;
                }
                return this.f37365g[i7];
            }
            i9++;
            i10 = i7;
            i7 = this.f37364f[i7];
        }
        return 0.0f;
    }

    public final String toString() {
        int i7 = this.f37366h;
        String string = "";
        for (int i9 = 0; i7 != -1 && i9 < this.f37359a; i9++) {
            StringBuilder sbB = AbstractC4428f.b(AbstractC3879d.m(string, " -> "));
            sbB.append(this.f37365g[i7]);
            sbB.append(" : ");
            StringBuilder sbB2 = AbstractC4428f.b(sbB.toString());
            sbB2.append(((C4429g[]) this.f37361c.f9078d)[this.f37363e[i7]]);
            string = sbB2.toString();
            i7 = this.f37364f[i7];
        }
        return string;
    }
}
