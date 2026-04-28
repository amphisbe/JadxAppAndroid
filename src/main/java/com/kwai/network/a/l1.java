package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f22562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f22563b;

    public l1() {
        a();
    }

    public l1 a() {
        int[] iArr = C3140g.f22106a;
        this.f22562a = iArr;
        this.f22563b = iArr;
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
                    int[] iArr = this.f22562a;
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
                    this.f22562a = iArr2;
                } else if (iJ == 16) {
                    int iA = C3140g.a(c3134a, 16);
                    int[] iArr3 = this.f22563b;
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
                    this.f22563b = iArr4;
                } else if (iJ == 18) {
                    iB = c3134a.b(c3134a.g());
                    int iB3 = c3134a.b();
                    int i11 = 0;
                    while (c3134a.a() > 0) {
                        c3134a.g();
                        i11++;
                    }
                    c3134a.e(iB3);
                    int[] iArr5 = this.f22563b;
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
                    this.f22563b = iArr6;
                } else if (!c3134a.f(iJ)) {
                    break;
                }
                c3134a.f21705g = iB;
                c3134a.k();
            } else {
                int iA2 = C3140g.a(c3134a, 8);
                int[] iArr7 = this.f22562a;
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
                this.f22562a = iArr8;
            }
        }
        return this;
    }
}
