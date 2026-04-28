package A0;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import R0.C0624g;
import com.ss.ttm.player.MediaPlayer;
import java.io.IOException;
import java.io.OutputStream;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class x implements R0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f76c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f77d;

    public static int a(int i7, int i9) {
        return c(i9) + j(i7);
    }

    public static int b(int i7, int i9) {
        return c(i9) + j(i7);
    }

    public static int c(int i7) {
        if (i7 >= 0) {
            return h(i7);
        }
        return 10;
    }

    public static int e(int i7, AbstractC0495b abstractC0495b) {
        return f(abstractC0495b) + j(i7);
    }

    public static int f(AbstractC0495b abstractC0495b) {
        int iA = abstractC0495b.a();
        return h(iA) + iA;
    }

    public static int h(int i7) {
        if ((i7 & (-128)) == 0) {
            return 1;
        }
        if ((i7 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i7) == 0) {
            return 3;
        }
        return (i7 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int i(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int j(int i7) {
        return h(i7 << 3);
    }

    public static x n(OutputStream outputStream, int i7) {
        byte[] bArr = new byte[i7];
        x xVar = new x();
        xVar.f77d = outputStream;
        xVar.f76c = bArr;
        xVar.f75b = 0;
        xVar.f74a = bArr.length;
        return xVar;
    }

    public void A(long j) throws IOException {
        w(((int) j) & 255);
        w(((int) (j >> 8)) & 255);
        w(((int) (j >> 16)) & 255);
        w(((int) (j >> 24)) & 255);
        w(((int) (j >> 32)) & 255);
        w(((int) (j >> 40)) & 255);
        w(((int) (j >> 48)) & 255);
        w(((int) (j >> 56)) & 255);
    }

    public void B(int i7) throws IOException {
        while ((i7 & (-128)) != 0) {
            w((i7 & 127) | 128);
            i7 >>>= 7;
        }
        w(i7);
    }

    public void C(long j) throws IOException {
        while (((-128) & j) != 0) {
            w((((int) j) & 127) | 128);
            j >>>= 7;
        }
        w((int) j);
    }

    public void D(int i7, int i9) throws IOException {
        B((i7 << 3) | i9);
    }

    @Override // R0.h
    public C0624g d(R0.k kVar, long j) {
        long j9 = kVar.f6869d;
        int iMin = (int) Math.min(this.f75b, kVar.f6868c - j9);
        u uVar = (u) this.f77d;
        uVar.v(iMin);
        kVar.peekFully(uVar.f70c, 0, iMin, false);
        int i7 = uVar.f69b;
        long j10 = -1;
        long j11 = -1;
        long j12 = -9223372036854775807L;
        while (uVar.a() >= 188) {
            byte[] bArr = uVar.f70c;
            int i9 = uVar.f68a;
            while (i9 < i7 && bArr[i9] != 71) {
                i9++;
            }
            int i10 = i9 + MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION;
            if (i10 > i7) {
                break;
            }
            long jI = S3.b.I(uVar, i9, this.f74a);
            if (jI != -9223372036854775807L) {
                long jB = ((y) this.f76c).b(jI);
                if (jB > j) {
                    return j12 == -9223372036854775807L ? new C0624g(-1, jB, j9) : new C0624g(0, -9223372036854775807L, j9 + j11);
                }
                if (100000 + jB > j) {
                    return new C0624g(0, -9223372036854775807L, j9 + ((long) i9));
                }
                j11 = i9;
                j12 = jB;
            }
            uVar.y(i10);
            j10 = i10;
        }
        return j12 != -9223372036854775807L ? new C0624g(-2, j12, j9 + j10) : C0624g.f6849d;
    }

    @Override // R0.h
    public void g() {
        byte[] bArr = A.f12f;
        u uVar = (u) this.f77d;
        uVar.getClass();
        uVar.w(bArr, bArr.length);
    }

    public void k() {
        int length = ((Object[]) this.f77d).length;
        if (this.f75b < length) {
            return;
        }
        int i7 = length * 2;
        long[] jArr = new long[i7];
        Object[] objArr = new Object[i7];
        int i9 = this.f74a;
        int i10 = length - i9;
        System.arraycopy((long[]) this.f76c, i9, jArr, 0, i10);
        System.arraycopy((Object[]) this.f77d, this.f74a, objArr, 0, i10);
        int i11 = this.f74a;
        if (i11 > 0) {
            System.arraycopy((long[]) this.f76c, 0, jArr, i10, i11);
            System.arraycopy((Object[]) this.f77d, 0, objArr, i10, this.f74a);
        }
        this.f76c = jArr;
        this.f77d = objArr;
        this.f74a = 0;
    }

    public void l() throws IOException {
        if (((OutputStream) this.f77d) != null) {
            p();
        }
    }

    public void m(int i7, int i9, int i10, int i11) {
        if (i7 < 0) {
            int i12 = this.f74a;
            i7 += i12;
            i9 += 4 - ((i12 + 4) % 8);
        }
        int i13 = this.f75b;
        if (i9 < 0) {
            i9 += i13;
            i7 += 4 - ((i13 + 4) % 8);
        }
        ((byte[]) this.f77d)[(i7 * i13) + i9] = (byte) ((((String) this.f76c).charAt(i10) & (1 << (8 - i11))) == 0 ? 0 : 1);
    }

    public Object o() {
        b.g(this.f75b > 0);
        Object[] objArr = (Object[]) this.f77d;
        int i7 = this.f74a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f74a = (i7 + 1) % objArr.length;
        this.f75b--;
        return obj;
    }

    public void p() throws IOException {
        OutputStream outputStream = (OutputStream) this.f77d;
        if (outputStream == null) {
            throw new B0.a("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
        outputStream.write((byte[]) this.f76c, 0, this.f75b);
        this.f75b = 0;
    }

    public void q(int i7, int i9, int i10) {
        int i11 = i7 - 2;
        int i12 = i9 - 2;
        m(i11, i12, i10, 1);
        int i13 = i9 - 1;
        m(i11, i13, i10, 2);
        int i14 = i7 - 1;
        m(i14, i12, i10, 3);
        m(i14, i13, i10, 4);
        m(i14, i9, i10, 5);
        m(i7, i12, i10, 6);
        m(i7, i13, i10, 7);
        m(i7, i9, i10, 8);
    }

    public void r(int i7, int i9) throws IOException {
        D(i7, 0);
        t(i9);
    }

    public void s(int i7, int i9) throws IOException {
        D(i7, 0);
        t(i9);
    }

    public void t(int i7) throws IOException {
        if (i7 >= 0) {
            B(i7);
        } else {
            C(i7);
        }
    }

    public void u(int i7, AbstractC0495b abstractC0495b) throws IOException {
        D(i7, 2);
        v(abstractC0495b);
    }

    public void v(AbstractC0495b abstractC0495b) throws IOException {
        B(abstractC0495b.a());
        abstractC0495b.d(this);
    }

    public void w(int i7) throws IOException {
        byte b8 = (byte) i7;
        if (this.f75b == this.f74a) {
            p();
        }
        int i9 = this.f75b;
        this.f75b = i9 + 1;
        ((byte[]) this.f76c)[i9] = b8;
    }

    public void x(AbstractC0498e abstractC0498e) throws IOException {
        int size = abstractC0498e.size();
        int i7 = this.f75b;
        int i9 = this.f74a;
        int i10 = i9 - i7;
        byte[] bArr = (byte[]) this.f76c;
        if (i10 >= size) {
            abstractC0498e.g(bArr, 0, i7, size);
            this.f75b += size;
            return;
        }
        abstractC0498e.g(bArr, 0, i7, i10);
        int i11 = size - i10;
        this.f75b = i9;
        p();
        if (i11 <= i9) {
            abstractC0498e.g(bArr, i10, 0, i11);
            this.f75b = i11;
        } else {
            if (i10 < 0) {
                throw new IndexOutOfBoundsException(AbstractC4653o.a(30, i10, "Source offset < 0: "));
            }
            if (i11 < 0) {
                throw new IndexOutOfBoundsException(AbstractC4653o.a(23, i11, "Length < 0: "));
            }
            int i12 = i10 + i11;
            if (i12 > abstractC0498e.size()) {
                throw new IndexOutOfBoundsException(AbstractC4653o.a(39, i12, "Source end offset exceeded: "));
            }
            if (i11 > 0) {
                abstractC0498e.r((OutputStream) this.f77d, i10, i11);
            }
        }
    }

    public void y(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i7 = this.f75b;
        int i9 = this.f74a;
        int i10 = i9 - i7;
        byte[] bArr2 = (byte[]) this.f76c;
        if (i10 >= length) {
            System.arraycopy(bArr, 0, bArr2, i7, length);
            this.f75b += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i7, i10);
        int i11 = length - i10;
        this.f75b = i9;
        p();
        if (i11 > i9) {
            ((OutputStream) this.f77d).write(bArr, i10, i11);
        } else {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            this.f75b = i11;
        }
    }

    public void z(int i7) throws IOException {
        w(i7 & 255);
        w((i7 >> 8) & 255);
        w((i7 >> 16) & 255);
        w((i7 >> 24) & 255);
    }
}
