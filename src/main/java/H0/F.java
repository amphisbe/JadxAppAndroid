package H0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f3564i;
    public short[] j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[] f3565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3566m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public short[] f3567n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3572s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3573t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3574u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3575v;

    public F(int i7, int i9, float f5, float f10, int i10) {
        this.f3556a = i7;
        this.f3557b = i9;
        this.f3558c = f5;
        this.f3559d = f10;
        this.f3560e = i7 / i10;
        this.f3561f = i7 / 400;
        int i11 = i7 / 65;
        this.f3562g = i11;
        int i12 = i11 * 2;
        this.f3563h = i12;
        this.f3564i = new short[i12];
        this.j = new short[i12 * i9];
        this.f3565l = new short[i12 * i9];
        this.f3567n = new short[i12 * i9];
    }

    public static void e(int i7, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = (i10 * i9) + i13;
            int i15 = (i12 * i9) + i13;
            int i16 = (i11 * i9) + i13;
            for (int i17 = 0; i17 < i7; i17++) {
                sArr[i14] = (short) (((sArr3[i15] * i17) + ((i7 - i17) * sArr2[i16])) / i7);
                i14 += i9;
                i16 += i9;
                i15 += i9;
            }
        }
    }

    public final void a(short[] sArr, int i7, int i9) {
        short[] sArrC = c(this.f3565l, this.f3566m, i9);
        this.f3565l = sArrC;
        int i10 = this.f3557b;
        System.arraycopy(sArr, i7 * i10, sArrC, this.f3566m * i10, i10 * i9);
        this.f3566m += i9;
    }

    public final void b(short[] sArr, int i7, int i9) {
        int i10 = this.f3563h / i9;
        int i11 = this.f3557b;
        int i12 = i9 * i11;
        int i13 = i7 * i11;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                i15 += sArr[(i14 * i12) + i13 + i16];
            }
            this.f3564i[i14] = (short) (i15 / i12);
        }
    }

    public final short[] c(short[] sArr, int i7, int i9) {
        int length = sArr.length;
        int i10 = this.f3557b;
        int i11 = length / i10;
        return i7 + i9 <= i11 ? sArr : Arrays.copyOf(sArr, (((i11 * 3) / 2) + i9) * i10);
    }

    public final int d(short[] sArr, int i7, int i9, int i10) {
        int i11 = i7 * this.f3557b;
        int i12 = 255;
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        while (i9 <= i10) {
            int iAbs = 0;
            for (int i16 = 0; i16 < i9; i16++) {
                iAbs += Math.abs(sArr[i11 + i16] - sArr[(i11 + i9) + i16]);
            }
            if (iAbs * i14 < i13 * i9) {
                i14 = i9;
                i13 = iAbs;
            }
            if (iAbs * i12 > i15 * i9) {
                i12 = i9;
                i15 = iAbs;
            }
            i9++;
        }
        this.f3574u = i13 / i14;
        this.f3575v = i15 / i12;
        return i14;
    }

    public final void f() {
        int i7;
        int i9;
        float f5;
        int iD;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = this.f3566m;
        float f10 = this.f3558c;
        float f11 = this.f3559d;
        float f12 = f10 / f11;
        float f13 = this.f3560e * f11;
        double d9 = f12;
        int i19 = this.f3556a;
        int i20 = this.f3557b;
        int i21 = 1;
        if (d9 > 1.00001d || d9 < 0.99999d) {
            int i22 = this.k;
            int i23 = this.f3563h;
            if (i22 >= i23) {
                int i24 = 0;
                while (true) {
                    int i25 = this.f3571r;
                    if (i25 > 0) {
                        int iMin = Math.min(i23, i25);
                        a(this.j, i24, iMin);
                        this.f3571r -= iMin;
                        i24 += iMin;
                        i9 = i18;
                        f5 = f13;
                        i7 = i19;
                    } else {
                        short[] sArr = this.j;
                        int i26 = i19 > 4000 ? i19 / 4000 : i21;
                        int i27 = this.f3562g;
                        int i28 = this.f3561f;
                        if (i20 == i21 && i26 == i21) {
                            iD = d(sArr, i24, i28, i27);
                            i9 = i18;
                            f5 = f13;
                            i7 = i19;
                        } else {
                            b(sArr, i24, i26);
                            i7 = i19;
                            i9 = i18;
                            short[] sArr2 = this.f3564i;
                            f5 = f13;
                            int iD2 = d(sArr2, 0, i28 / i26, i27 / i26);
                            if (i26 != 1) {
                                int i29 = iD2 * i26;
                                int i30 = i26 * 4;
                                int i31 = i29 - i30;
                                int i32 = i29 + i30;
                                if (i31 >= i28) {
                                    i28 = i31;
                                }
                                if (i32 <= i27) {
                                    i27 = i32;
                                }
                                if (i20 == 1) {
                                    iD = d(sArr, i24, i28, i27);
                                } else {
                                    b(sArr, i24, 1);
                                    iD = d(sArr2, 0, i28, i27);
                                }
                            } else {
                                iD = iD2;
                            }
                        }
                        int i33 = this.f3574u;
                        int i34 = this.f3575v;
                        if (i33 == 0 || (i10 = this.f3572s) == 0 || i34 > i33 * 3 || i33 * 2 <= this.f3573t * 3) {
                            i10 = iD;
                        }
                        this.f3573t = i33;
                        this.f3572s = iD;
                        if (d9 > 1.0d) {
                            short[] sArr3 = this.j;
                            if (f12 >= 2.0f) {
                                i12 = (int) (i10 / (f12 - 1.0f));
                            } else {
                                this.f3571r = (int) (((2.0f - f12) * i10) / (f12 - 1.0f));
                                i12 = i10;
                            }
                            short[] sArrC = c(this.f3565l, this.f3566m, i12);
                            this.f3565l = sArrC;
                            int i35 = i24;
                            e(i12, this.f3557b, sArrC, this.f3566m, sArr3, i35, sArr3, i24 + i10);
                            this.f3566m += i12;
                            i24 = i10 + i12 + i35;
                        } else {
                            int i36 = i24;
                            short[] sArr4 = this.j;
                            if (f12 < 0.5f) {
                                i11 = (int) ((i10 * f12) / (1.0f - f12));
                            } else {
                                this.f3571r = (int) ((((2.0f * f12) - 1.0f) * i10) / (1.0f - f12));
                                i11 = i10;
                            }
                            int i37 = i10 + i11;
                            short[] sArrC2 = c(this.f3565l, this.f3566m, i37);
                            this.f3565l = sArrC2;
                            System.arraycopy(sArr4, i36 * i20, sArrC2, this.f3566m * i20, i10 * i20);
                            e(i11, this.f3557b, this.f3565l, this.f3566m + i10, sArr4, i36 + i10, sArr4, i36);
                            this.f3566m += i37;
                            i24 = i36 + i11;
                        }
                    }
                    if (i24 + i23 > i22) {
                        break;
                    }
                    i19 = i7;
                    i18 = i9;
                    f13 = f5;
                    i21 = 1;
                }
                int i38 = this.k - i24;
                short[] sArr5 = this.j;
                System.arraycopy(sArr5, i24 * i20, sArr5, 0, i38 * i20);
                this.k = i38;
            }
            if (f5 != 1.0f || this.f3566m == (i13 = i9)) {
            }
            int i39 = i7;
            int i40 = (int) (i39 / f5);
            int i41 = i39;
            while (true) {
                if (i40 <= 16384 && i41 <= 16384) {
                    break;
                }
                i40 /= 2;
                i41 /= 2;
            }
            int i42 = this.f3566m - i13;
            short[] sArrC3 = c(this.f3567n, this.f3568o, i42);
            this.f3567n = sArrC3;
            System.arraycopy(this.f3565l, i13 * i20, sArrC3, this.f3568o * i20, i42 * i20);
            this.f3566m = i13;
            this.f3568o += i42;
            int i43 = 0;
            while (true) {
                i14 = this.f3568o;
                i15 = i14 - 1;
                if (i43 >= i15) {
                    break;
                }
                while (true) {
                    i16 = this.f3569p + 1;
                    int i44 = i16 * i40;
                    i17 = this.f3570q;
                    if (i44 <= i17 * i41) {
                        break;
                    }
                    this.f3565l = c(this.f3565l, this.f3566m, 1);
                    for (int i45 = 0; i45 < i20; i45++) {
                        short[] sArr6 = this.f3565l;
                        int i46 = (this.f3566m * i20) + i45;
                        short[] sArr7 = this.f3567n;
                        int i47 = (i43 * i20) + i45;
                        short s3 = sArr7[i47];
                        short s5 = sArr7[i47 + i20];
                        int i48 = this.f3570q * i41;
                        int i49 = this.f3569p;
                        int i50 = i49 * i40;
                        int i51 = (i49 + 1) * i40;
                        int i52 = i51 - i48;
                        int i53 = i51 - i50;
                        sArr6[i46] = (short) ((((i53 - i52) * s5) + (s3 * i52)) / i53);
                    }
                    this.f3570q++;
                    this.f3566m++;
                }
                this.f3569p = i16;
                if (i16 == i41) {
                    this.f3569p = 0;
                    A0.b.g(i17 == i40);
                    this.f3570q = 0;
                }
                i43++;
            }
            if (i15 == 0) {
                return;
            }
            short[] sArr8 = this.f3567n;
            System.arraycopy(sArr8, i15 * i20, sArr8, 0, (i14 - i15) * i20);
            this.f3568o -= i15;
            return;
        }
        a(this.j, 0, this.k);
        this.k = 0;
        i9 = i18;
        f5 = f13;
        i7 = i19;
        if (f5 != 1.0f) {
        }
    }
}
