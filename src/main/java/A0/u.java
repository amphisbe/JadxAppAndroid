package A0;

import java.nio.charset.Charset;
import java.util.Arrays;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f69b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f70c;

    public u() {
        this.f70c = A.f12f;
    }

    public int a() {
        return this.f69b - this.f68a;
    }

    public void b(int i7) {
        byte[] bArr = this.f70c;
        if (i7 > bArr.length) {
            this.f70c = Arrays.copyOf(bArr, i7);
        }
    }

    public void c(byte[] bArr, int i7, int i9) {
        System.arraycopy(this.f70c, this.f68a, bArr, i7, i9);
        this.f68a += i9;
    }

    public int d() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        int i10 = (bArr[i7] & 255) << 24;
        int i11 = i7 + 2;
        this.f68a = i11;
        int i12 = ((bArr[i9] & 255) << 16) | i10;
        int i13 = i7 + 3;
        this.f68a = i13;
        int i14 = i12 | ((bArr[i11] & 255) << 8);
        this.f68a = i7 + 4;
        return (bArr[i13] & 255) | i14;
    }

    public String e() {
        if (a() == 0) {
            return null;
        }
        int i7 = this.f68a;
        while (i7 < this.f69b) {
            byte b8 = this.f70c[i7];
            int i9 = A.f7a;
            if (b8 == 10 || b8 == 13) {
                break;
            }
            i7++;
        }
        int i10 = this.f68a;
        if (i7 - i10 >= 3) {
            byte[] bArr = this.f70c;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f68a = i10 + 3;
            }
        }
        byte[] bArr2 = this.f70c;
        int i11 = this.f68a;
        int i12 = A.f7a;
        String str = new String(bArr2, i11, i7 - i11, g6.d.f32332c);
        this.f68a = i7;
        int i13 = this.f69b;
        if (i7 == i13) {
            return str;
        }
        byte[] bArr3 = this.f70c;
        if (bArr3[i7] == 13) {
            int i14 = i7 + 1;
            this.f68a = i14;
            if (i14 == i13) {
                return str;
            }
        }
        int i15 = this.f68a;
        if (bArr3[i15] == 10) {
            this.f68a = i15 + 1;
        }
        return str;
    }

    public int f() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i7 + 2;
        this.f68a = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        int i13 = i7 + 3;
        this.f68a = i13;
        int i14 = i12 | ((bArr[i11] & 255) << 16);
        this.f68a = i7 + 4;
        return ((bArr[i13] & 255) << 24) | i14;
    }

    public long g() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        long j = ((long) bArr[i7]) & 255;
        int i10 = i7 + 2;
        this.f68a = i10;
        long j9 = j | ((((long) bArr[i9]) & 255) << 8);
        int i11 = i7 + 3;
        this.f68a = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 16);
        this.f68a = i7 + 4;
        return ((((long) bArr[i11]) & 255) << 24) | j10;
    }

    public int h() {
        int iF = f();
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException(AbstractC4653o.a(29, iF, "Top bit not zero: "));
    }

    public int i() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        int i10 = bArr[i7] & 255;
        this.f68a = i7 + 2;
        return ((bArr[i9] & 255) << 8) | i10;
    }

    public long j() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        long j = (((long) bArr[i7]) & 255) << 56;
        int i10 = i7 + 2;
        this.f68a = i10;
        long j9 = j | ((((long) bArr[i9]) & 255) << 48);
        int i11 = i7 + 3;
        this.f68a = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 40);
        int i12 = i7 + 4;
        this.f68a = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 32);
        int i13 = i7 + 5;
        this.f68a = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 24);
        int i14 = i7 + 6;
        this.f68a = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 16);
        int i15 = i7 + 7;
        this.f68a = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 8);
        this.f68a = i7 + 8;
        return (((long) bArr[i15]) & 255) | j14;
    }

    public String k() {
        if (a() == 0) {
            return null;
        }
        int i7 = this.f68a;
        while (i7 < this.f69b && this.f70c[i7] != 0) {
            i7++;
        }
        byte[] bArr = this.f70c;
        int i9 = this.f68a;
        int i10 = A.f7a;
        String str = new String(bArr, i9, i7 - i9, g6.d.f32332c);
        this.f68a = i7;
        if (i7 < this.f69b) {
            this.f68a = i7 + 1;
        }
        return str;
    }

    public String l(int i7) {
        if (i7 == 0) {
            return "";
        }
        int i9 = this.f68a;
        int i10 = (i9 + i7) - 1;
        int i11 = (i10 >= this.f69b || this.f70c[i10] != 0) ? i7 : i7 - 1;
        byte[] bArr = this.f70c;
        int i12 = A.f7a;
        String str = new String(bArr, i9, i11, g6.d.f32332c);
        this.f68a += i7;
        return str;
    }

    public String m(int i7, Charset charset) {
        String str = new String(this.f70c, this.f68a, i7, charset);
        this.f68a += i7;
        return str;
    }

    public int n() {
        return (o() << 21) | (o() << 14) | (o() << 7) | o();
    }

    public int o() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        this.f68a = i7 + 1;
        return bArr[i7] & 255;
    }

    public long p() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        long j = (((long) bArr[i7]) & 255) << 24;
        int i10 = i7 + 2;
        this.f68a = i10;
        long j9 = j | ((((long) bArr[i9]) & 255) << 16);
        int i11 = i7 + 3;
        this.f68a = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 8);
        this.f68a = i7 + 4;
        return (((long) bArr[i11]) & 255) | j10;
    }

    public int q() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        int i10 = (bArr[i7] & 255) << 16;
        int i11 = i7 + 2;
        this.f68a = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        this.f68a = i7 + 3;
        return (bArr[i11] & 255) | i12;
    }

    public int r() {
        int iD = d();
        if (iD >= 0) {
            return iD;
        }
        throw new IllegalStateException(AbstractC4653o.a(29, iD, "Top bit not zero: "));
    }

    public long s() {
        long j = j();
        if (j >= 0) {
            return j;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Top bit not zero: ");
        sb2.append(j);
        throw new IllegalStateException(sb2.toString());
    }

    public int t() {
        byte[] bArr = this.f70c;
        int i7 = this.f68a;
        int i9 = i7 + 1;
        this.f68a = i9;
        int i10 = (bArr[i7] & 255) << 8;
        this.f68a = i7 + 2;
        return (bArr[i9] & 255) | i10;
    }

    public long u() {
        int i7;
        int i9;
        long j = this.f70c[this.f68a];
        int i10 = 7;
        while (true) {
            if (i10 < 0) {
                break;
            }
            int i11 = 1 << i10;
            if ((((long) i11) & j) != 0) {
                i10--;
            } else if (i10 < 6) {
                j &= (long) (i11 - 1);
                i9 = 7 - i10;
            } else if (i10 == 7) {
                i9 = 1;
            }
        }
        i9 = 0;
        if (i9 == 0) {
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j);
            throw new NumberFormatException(sb2.toString());
        }
        for (i7 = 1; i7 < i9; i7++) {
            byte b8 = this.f70c[this.f68a + i7];
            if ((b8 & 192) != 128) {
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j);
                throw new NumberFormatException(sb3.toString());
            }
            j = (j << 6) | ((long) (b8 & 63));
        }
        this.f68a += i9;
        return j;
    }

    public void v(int i7) {
        byte[] bArr = this.f70c;
        if (bArr.length < i7) {
            bArr = new byte[i7];
        }
        w(bArr, i7);
    }

    public void w(byte[] bArr, int i7) {
        this.f70c = bArr;
        this.f69b = i7;
        this.f68a = 0;
    }

    public void x(int i7) {
        b.e(i7 >= 0 && i7 <= this.f70c.length);
        this.f69b = i7;
    }

    public void y(int i7) {
        b.e(i7 >= 0 && i7 <= this.f69b);
        this.f68a = i7;
    }

    public void z(int i7) {
        y(this.f68a + i7);
    }

    public u(int i7) {
        this.f70c = new byte[i7];
        this.f69b = i7;
    }

    public u(byte[] bArr) {
        this.f70c = bArr;
        this.f69b = bArr.length;
    }

    public u(byte[] bArr, int i7) {
        this.f70c = bArr;
        this.f69b = i7;
    }
}
