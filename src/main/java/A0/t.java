package A0;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f64b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67e;

    public t() {
        this.f63a = 0;
        this.f64b = A.f12f;
    }

    public void a() {
        int i7;
        int i9;
        switch (this.f63a) {
            case 0:
                int i10 = this.f65c;
                b.g(i10 >= 0 && (i10 < (i7 = this.f67e) || (i10 == i7 && this.f66d == 0)));
                break;
            default:
                int i11 = this.f66d;
                b.g(i11 >= 0 && (i11 < (i9 = this.f65c) || (i11 == i9 && this.f67e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f67e - this.f65c) * 8) - this.f66d;
    }

    public void c() {
        if (this.f66d == 0) {
            return;
        }
        this.f66d = 0;
        this.f65c++;
        a();
    }

    public boolean d(int i7) {
        int i9 = this.f66d;
        int i10 = i7 / 8;
        int i11 = i9 + i10;
        int i12 = (this.f67e + i7) - (i10 * 8);
        if (i12 > 7) {
            i11++;
            i12 -= 8;
        }
        while (true) {
            i9++;
            if (i9 > i11 || i11 >= this.f65c) {
                break;
            }
            if (o(i9)) {
                i11++;
                i9 += 2;
            }
        }
        int i13 = this.f65c;
        if (i11 >= i13) {
            return i11 == i13 && i12 == 0;
        }
        return true;
    }

    public boolean e() {
        int i7 = this.f66d;
        int i9 = this.f67e;
        int i10 = 0;
        while (this.f66d < this.f65c && !g()) {
            i10++;
        }
        boolean z3 = this.f66d == this.f65c;
        this.f66d = i7;
        this.f67e = i9;
        return !z3 && d((i10 * 2) + 1);
    }

    public int f() {
        b.g(this.f66d == 0);
        return this.f65c;
    }

    public boolean g() {
        switch (this.f63a) {
            case 0:
                boolean z3 = (this.f64b[this.f65c] & (128 >> this.f66d)) != 0;
                p();
                return z3;
            case 1:
                boolean z7 = (this.f64b[this.f66d] & (128 >> this.f67e)) != 0;
                p();
                return z7;
            default:
                boolean z10 = (((this.f64b[this.f66d] & 255) >> this.f67e) & 1) == 1;
                q(1);
                return z10;
        }
    }

    public int h(int i7) {
        switch (this.f63a) {
            case 0:
                if (i7 == 0) {
                    return 0;
                }
                this.f66d += i7;
                int i9 = 0;
                while (true) {
                    int i10 = this.f66d;
                    if (i10 <= 8) {
                        byte[] bArr = this.f64b;
                        int i11 = this.f65c;
                        int i12 = ((-1) >>> (32 - i7)) & (i9 | ((bArr[i11] & 255) >> (8 - i10)));
                        if (i10 == 8) {
                            this.f66d = 0;
                            this.f65c = i11 + 1;
                        }
                        a();
                        return i12;
                    }
                    int i13 = i10 - 8;
                    this.f66d = i13;
                    byte[] bArr2 = this.f64b;
                    int i14 = this.f65c;
                    this.f65c = i14 + 1;
                    i9 |= (bArr2[i14] & 255) << i13;
                }
                break;
            case 1:
                this.f67e += i7;
                int i15 = 0;
                while (true) {
                    int i16 = this.f67e;
                    if (i16 <= 8) {
                        byte[] bArr3 = this.f64b;
                        int i17 = this.f66d;
                        int i18 = ((-1) >>> (32 - i7)) & (i15 | ((bArr3[i17] & 255) >> (8 - i16)));
                        if (i16 == 8) {
                            this.f67e = 0;
                            this.f66d = i17 + (o(i17 + 1) ? 2 : 1);
                        }
                        a();
                        return i18;
                    }
                    int i19 = i16 - 8;
                    this.f67e = i19;
                    byte[] bArr4 = this.f64b;
                    int i20 = this.f66d;
                    i15 |= (bArr4[i20] & 255) << i19;
                    if (!o(i20 + 1)) {
                        i = 1;
                    }
                    this.f66d = i20 + i;
                }
                break;
            default:
                int i21 = this.f66d;
                int iMin = Math.min(i7, 8 - this.f67e);
                int i22 = i21 + 1;
                byte[] bArr5 = this.f64b;
                int i23 = ((bArr5[i21] & 255) >> this.f67e) & (255 >> (8 - iMin));
                while (iMin < i7) {
                    i23 |= (bArr5[i22] & 255) << iMin;
                    iMin += 8;
                    i22++;
                }
                int i24 = i23 & ((-1) >>> (32 - i7));
                q(i7);
                return i24;
        }
    }

    public void i(int i7, byte[] bArr) {
        int i9 = i7 >> 3;
        for (int i10 = 0; i10 < i9; i10++) {
            byte[] bArr2 = this.f64b;
            int i11 = this.f65c;
            int i12 = i11 + 1;
            this.f65c = i12;
            byte b8 = bArr2[i11];
            int i13 = this.f66d;
            byte b10 = (byte) (b8 << i13);
            bArr[i10] = b10;
            bArr[i10] = (byte) (((255 & bArr2[i12]) >> (8 - i13)) | b10);
        }
        int i14 = i7 & 7;
        if (i14 == 0) {
            return;
        }
        byte b11 = (byte) (bArr[i9] & (255 >> i14));
        bArr[i9] = b11;
        int i15 = this.f66d;
        if (i15 + i14 > 8) {
            byte[] bArr3 = this.f64b;
            int i16 = this.f65c;
            this.f65c = i16 + 1;
            bArr[i9] = (byte) (b11 | ((bArr3[i16] & 255) << i15));
            this.f66d = i15 - 8;
        }
        int i17 = this.f66d + i14;
        this.f66d = i17;
        byte[] bArr4 = this.f64b;
        int i18 = this.f65c;
        bArr[i9] = (byte) (((byte) (((255 & bArr4[i18]) >> (8 - i17)) << (8 - i14))) | bArr[i9]);
        if (i17 == 8) {
            this.f66d = 0;
            this.f65c = i18 + 1;
        }
        a();
    }

    public void j(int i7, byte[] bArr) {
        b.g(this.f66d == 0);
        System.arraycopy(this.f64b, this.f65c, bArr, 0, i7);
        this.f65c += i7;
        a();
    }

    public int k() {
        int i7 = 0;
        while (!g()) {
            i7++;
        }
        return ((1 << i7) - 1) + (i7 > 0 ? h(i7) : 0);
    }

    public int l() {
        int iK = k();
        return ((iK + 1) / 2) * (iK % 2 == 0 ? -1 : 1);
    }

    public void m(byte[] bArr, int i7) {
        this.f64b = bArr;
        this.f65c = 0;
        this.f66d = 0;
        this.f67e = i7;
    }

    public void n(int i7) {
        int i9 = i7 / 8;
        this.f65c = i9;
        this.f66d = i7 - (i9 * 8);
        a();
    }

    public boolean o(int i7) {
        if (2 <= i7 && i7 < this.f65c) {
            byte[] bArr = this.f64b;
            if (bArr[i7] == 3 && bArr[i7 - 2] == 0 && bArr[i7 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void p() {
        switch (this.f63a) {
            case 0:
                int i7 = this.f66d + 1;
                this.f66d = i7;
                if (i7 == 8) {
                    this.f66d = 0;
                    this.f65c++;
                }
                a();
                break;
            default:
                int i9 = this.f67e + 1;
                this.f67e = i9;
                if (i9 == 8) {
                    this.f67e = 0;
                    int i10 = this.f66d;
                    this.f66d = i10 + (o(i10 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void q(int i7) {
        int i9;
        switch (this.f63a) {
            case 0:
                int i10 = i7 / 8;
                int i11 = this.f65c + i10;
                this.f65c = i11;
                int i12 = (i7 - (i10 * 8)) + this.f66d;
                this.f66d = i12;
                if (i12 > 7) {
                    this.f65c = i11 + 1;
                    this.f66d = i12 - 8;
                }
                a();
                break;
            case 1:
                int i13 = this.f66d;
                int i14 = i7 / 8;
                int i15 = i13 + i14;
                this.f66d = i15;
                int i16 = (i7 - (i14 * 8)) + this.f67e;
                this.f67e = i16;
                if (i16 > 7) {
                    this.f66d = i15 + 1;
                    this.f67e = i16 - 8;
                }
                while (true) {
                    i13++;
                    if (i13 > this.f66d) {
                        a();
                        break;
                    } else if (o(i13)) {
                        this.f66d++;
                        i13 += 2;
                    }
                }
                break;
            default:
                int i17 = i7 / 8;
                int i18 = this.f66d + i17;
                this.f66d = i18;
                int i19 = (i7 - (i17 * 8)) + this.f67e;
                this.f67e = i19;
                boolean z3 = true;
                if (i19 > 7) {
                    this.f66d = i18 + 1;
                    this.f67e = i19 - 8;
                }
                int i20 = this.f66d;
                if (i20 < 0 || (i20 >= (i9 = this.f65c) && (i20 != i9 || this.f67e != 0))) {
                    z3 = false;
                }
                b.g(z3);
                break;
        }
    }

    public void r(int i7) {
        b.g(this.f66d == 0);
        this.f65c += i7;
        a();
    }

    public t(byte[] bArr) {
        this.f63a = 2;
        this.f64b = bArr;
        this.f65c = bArr.length;
    }

    public t(byte[] bArr, int i7, int i9) {
        this.f63a = 1;
        this.f64b = bArr;
        this.f66d = i7;
        this.f65c = i9;
        this.f67e = 0;
        a();
    }

    public t(byte[] bArr, int i7) {
        this.f63a = 0;
        this.f64b = bArr;
        this.f67e = i7;
    }

    public t(int i7, int i9) {
        this.f63a = 3;
        this.f65c = i7;
        this.f66d = i9;
        this.f64b = new byte[(i9 * 2) - 1];
        this.f67e = 0;
    }
}
