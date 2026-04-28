package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f22880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f22881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f22882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f22883d;

    public o0() {
        a();
    }

    public o0 a() {
        int[] iArr = C3140g.f22106a;
        this.f22880a = iArr;
        this.f22881b = iArr;
        this.f22882c = iArr;
        this.f22883d = iArr;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        int iB;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ != 8) {
                if (iJ == 10) {
                    iB = c3134a.b(c3134a.g());
                    int iB2 = c3134a.b();
                    int i7 = 0;
                    while (c3134a.a() > 0) {
                        c3134a.g();
                        i7++;
                    }
                    c3134a.e(iB2);
                    int[] iArr = this.f22880a;
                    int length = iArr == null ? 0 : iArr.length;
                    int i9 = i7 + length;
                    int[] iArr2 = new int[i9];
                    if (length != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length);
                    }
                    while (length < i9) {
                        iArr2[length] = c3134a.g();
                        length++;
                    }
                    this.f22880a = iArr2;
                } else if (iJ == 16) {
                    int iA = C3140g.a(c3134a, 16);
                    int[] iArr3 = this.f22881b;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i10 = iA + length2;
                    int[] iArr4 = new int[i10];
                    if (length2 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length2);
                    }
                    while (length2 < i10 - 1) {
                        iArr4[length2] = c3134a.g();
                        c3134a.j();
                        length2++;
                    }
                    iArr4[length2] = c3134a.g();
                    this.f22881b = iArr4;
                } else if (iJ == 18) {
                    iB = c3134a.b(c3134a.g());
                    int iB3 = c3134a.b();
                    int i11 = 0;
                    while (c3134a.a() > 0) {
                        c3134a.g();
                        i11++;
                    }
                    c3134a.e(iB3);
                    int[] iArr5 = this.f22881b;
                    int length3 = iArr5 == null ? 0 : iArr5.length;
                    int i12 = i11 + length3;
                    int[] iArr6 = new int[i12];
                    if (length3 != 0) {
                        System.arraycopy(iArr5, 0, iArr6, 0, length3);
                    }
                    while (length3 < i12) {
                        iArr6[length3] = c3134a.g();
                        length3++;
                    }
                    this.f22881b = iArr6;
                } else if (iJ == 24) {
                    int iA2 = C3140g.a(c3134a, 24);
                    int[] iArr7 = this.f22882c;
                    int length4 = iArr7 == null ? 0 : iArr7.length;
                    int i13 = iA2 + length4;
                    int[] iArr8 = new int[i13];
                    if (length4 != 0) {
                        System.arraycopy(iArr7, 0, iArr8, 0, length4);
                    }
                    while (length4 < i13 - 1) {
                        iArr8[length4] = c3134a.g();
                        c3134a.j();
                        length4++;
                    }
                    iArr8[length4] = c3134a.g();
                    this.f22882c = iArr8;
                } else if (iJ == 26) {
                    iB = c3134a.b(c3134a.g());
                    int iB4 = c3134a.b();
                    int i14 = 0;
                    while (c3134a.a() > 0) {
                        c3134a.g();
                        i14++;
                    }
                    c3134a.e(iB4);
                    int[] iArr9 = this.f22882c;
                    int length5 = iArr9 == null ? 0 : iArr9.length;
                    int i15 = i14 + length5;
                    int[] iArr10 = new int[i15];
                    if (length5 != 0) {
                        System.arraycopy(iArr9, 0, iArr10, 0, length5);
                    }
                    while (length5 < i15) {
                        iArr10[length5] = c3134a.g();
                        length5++;
                    }
                    this.f22882c = iArr10;
                } else if (iJ == 32) {
                    int iA3 = C3140g.a(c3134a, 32);
                    int[] iArr11 = this.f22883d;
                    int length6 = iArr11 == null ? 0 : iArr11.length;
                    int i16 = iA3 + length6;
                    int[] iArr12 = new int[i16];
                    if (length6 != 0) {
                        System.arraycopy(iArr11, 0, iArr12, 0, length6);
                    }
                    while (length6 < i16 - 1) {
                        iArr12[length6] = c3134a.g();
                        c3134a.j();
                        length6++;
                    }
                    iArr12[length6] = c3134a.g();
                    this.f22883d = iArr12;
                } else if (iJ == 34) {
                    iB = c3134a.b(c3134a.g());
                    int iB5 = c3134a.b();
                    int i17 = 0;
                    while (c3134a.a() > 0) {
                        c3134a.g();
                        i17++;
                    }
                    c3134a.e(iB5);
                    int[] iArr13 = this.f22883d;
                    int length7 = iArr13 == null ? 0 : iArr13.length;
                    int i18 = i17 + length7;
                    int[] iArr14 = new int[i18];
                    if (length7 != 0) {
                        System.arraycopy(iArr13, 0, iArr14, 0, length7);
                    }
                    while (length7 < i18) {
                        iArr14[length7] = c3134a.g();
                        length7++;
                    }
                    this.f22883d = iArr14;
                } else if (!c3134a.f(iJ)) {
                    break;
                }
                c3134a.f21705g = iB;
                c3134a.k();
            } else {
                int iA4 = C3140g.a(c3134a, 8);
                int[] iArr15 = this.f22880a;
                int length8 = iArr15 == null ? 0 : iArr15.length;
                int i19 = iA4 + length8;
                int[] iArr16 = new int[i19];
                if (length8 != 0) {
                    System.arraycopy(iArr15, 0, iArr16, 0, length8);
                }
                while (length8 < i19 - 1) {
                    iArr16[length8] = c3134a.g();
                    c3134a.j();
                    length8++;
                }
                iArr16[length8] = c3134a.g();
                this.f22880a = iArr16;
            }
        }
        return this;
    }
}
