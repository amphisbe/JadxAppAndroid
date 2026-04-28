package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0732i extends P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Logger f9821h = Logger.getLogger(C0732i.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f9822i = q0.f9850e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f9823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f9824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k0.s f9827g;

    public C0732i(k0.s sVar, int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i7, 20);
        this.f9824d = new byte[iMax];
        this.f9825e = iMax;
        this.f9827g = sVar;
    }

    public static int A(int i7, AbstractC0724a abstractC0724a, a0 a0Var) {
        return abstractC0724a.b(a0Var) + (K(i7) * 2);
    }

    public static int B(int i7, int i9) {
        return C(i9) + K(i7);
    }

    public static int C(int i7) {
        if (i7 >= 0) {
            return M(i7);
        }
        return 10;
    }

    public static int D(int i7, long j) {
        return O(j) + K(i7);
    }

    public static int E(int i7) {
        return K(i7) + 4;
    }

    public static int F(int i7) {
        return K(i7) + 8;
    }

    public static int G(int i7, int i9) {
        return M((i9 >> 31) ^ (i9 << 1)) + K(i7);
    }

    public static int H(int i7, long j) {
        return O((j >> 63) ^ (j << 1)) + K(i7);
    }

    public static int I(int i7, String str) {
        return J(str) + K(i7);
    }

    public static int J(String str) {
        int length;
        try {
            length = t0.b(str);
        } catch (s0 unused) {
            length = str.getBytes(AbstractC0746x.f9860a).length;
        }
        return M(length) + length;
    }

    public static int K(int i7) {
        return M(i7 << 3);
    }

    public static int L(int i7, int i9) {
        return M(i9) + K(i7);
    }

    public static int M(int i7) {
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

    public static int N(int i7, long j) {
        return O(j) + K(i7);
    }

    public static int O(long j) {
        int i7;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i7 = 6;
        } else {
            i7 = 2;
        }
        if (((-2097152) & j) != 0) {
            i7 += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i7 + 1 : i7;
    }

    public static int s(int i7) {
        return K(i7) + 1;
    }

    public static int t(int i7, C0729f c0729f) {
        return u(c0729f) + K(i7);
    }

    public static int u(C0729f c0729f) {
        int size = c0729f.size();
        return M(size) + size;
    }

    public static int v(int i7) {
        return K(i7) + 8;
    }

    public static int w(int i7, int i9) {
        return C(i9) + K(i7);
    }

    public static int x(int i7) {
        return K(i7) + 4;
    }

    public static int y(int i7) {
        return K(i7) + 8;
    }

    public static int z(int i7) {
        return K(i7) + 4;
    }

    public final void P() throws IOException {
        this.f9827g.write(this.f9824d, 0, this.f9826f);
        this.f9826f = 0;
    }

    public final void Q(int i7) throws IOException {
        if (this.f9825e - this.f9826f < i7) {
            P();
        }
    }

    public final void R(byte b8) throws IOException {
        if (this.f9826f == this.f9825e) {
            P();
        }
        int i7 = this.f9826f;
        this.f9826f = i7 + 1;
        this.f9824d[i7] = b8;
    }

    public final void S(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = this.f9826f;
        int i11 = this.f9825e;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f9824d;
        if (i12 >= i9) {
            System.arraycopy(bArr, i7, bArr2, i10, i9);
            this.f9826f += i9;
            return;
        }
        System.arraycopy(bArr, i7, bArr2, i10, i12);
        int i13 = i7 + i12;
        int i14 = i9 - i12;
        this.f9826f = i11;
        P();
        if (i14 > i11) {
            this.f9827g.write(bArr, i13, i14);
        } else {
            System.arraycopy(bArr, i13, bArr2, 0, i14);
            this.f9826f = i14;
        }
    }

    public final void T(int i7, boolean z3) throws IOException {
        Q(11);
        p(i7, 0);
        byte b8 = z3 ? (byte) 1 : (byte) 0;
        int i9 = this.f9826f;
        this.f9826f = i9 + 1;
        this.f9824d[i9] = b8;
    }

    public final void U(int i7, C0729f c0729f) throws IOException {
        e0(i7, 2);
        V(c0729f);
    }

    public final void V(C0729f c0729f) throws IOException {
        g0(c0729f.size());
        m(c0729f.f9802b, c0729f.c(), c0729f.size());
    }

    public final void W(int i7, int i9) throws IOException {
        Q(14);
        p(i7, 5);
        n(i9);
    }

    public final void X(int i7) throws IOException {
        Q(4);
        n(i7);
    }

    public final void Y(int i7, long j) throws IOException {
        Q(18);
        p(i7, 1);
        o(j);
    }

    public final void Z(long j) throws IOException {
        Q(8);
        o(j);
    }

    public final void a0(int i7, int i9) throws IOException {
        Q(20);
        p(i7, 0);
        if (i9 >= 0) {
            q(i9);
        } else {
            r(i9);
        }
    }

    public final void b0(int i7) throws IOException {
        if (i7 >= 0) {
            g0(i7);
        } else {
            i0(i7);
        }
    }

    public final void c0(int i7, String str) throws IOException {
        e0(i7, 2);
        d0(str);
    }

    public final void d0(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM = M(length);
            int i7 = iM + length;
            int i9 = this.f9825e;
            if (i7 > i9) {
                byte[] bArr = new byte[length];
                int iG = t0.f9859a.g(str, bArr, 0, length);
                g0(iG);
                S(bArr, 0, iG);
                return;
            }
            if (i7 > i9 - this.f9826f) {
                P();
            }
            int iM2 = M(str.length());
            int i10 = this.f9826f;
            byte[] bArr2 = this.f9824d;
            try {
                if (iM2 == iM) {
                    int i11 = i10 + iM2;
                    this.f9826f = i11;
                    int iG2 = t0.f9859a.g(str, bArr2, i11, i9 - i11);
                    this.f9826f = i10;
                    q((iG2 - i10) - iM2);
                    this.f9826f = iG2;
                } else {
                    int iB = t0.b(str);
                    q(iB);
                    this.f9826f = t0.f9859a.g(str, bArr2, this.f9826f, iB);
                }
            } catch (s0 e2) {
                this.f9826f = i10;
                throw e2;
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new C0731h(e10);
            }
        } catch (s0 e11) {
            f9821h.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e11);
            byte[] bytes = str.getBytes(AbstractC0746x.f9860a);
            try {
                g0(bytes.length);
                m(bytes, 0, bytes.length);
            } catch (C0731h e12) {
                throw e12;
            } catch (IndexOutOfBoundsException e13) {
                throw new C0731h(e13);
            }
        }
    }

    public final void e0(int i7, int i9) {
        g0((i7 << 3) | i9);
    }

    public final void f0(int i7, int i9) throws IOException {
        Q(20);
        p(i7, 0);
        q(i9);
    }

    public final void g0(int i7) throws IOException {
        Q(5);
        q(i7);
    }

    public final void h0(int i7, long j) throws IOException {
        Q(20);
        p(i7, 0);
        r(j);
    }

    public final void i0(long j) throws IOException {
        Q(10);
        r(j);
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public final void m(byte[] bArr, int i7, int i9) throws IOException {
        S(bArr, i7, i9);
    }

    public final void n(int i7) {
        int i9 = this.f9826f;
        int i10 = i9 + 1;
        this.f9826f = i10;
        byte[] bArr = this.f9824d;
        bArr[i9] = (byte) (i7 & 255);
        int i11 = i9 + 2;
        this.f9826f = i11;
        bArr[i10] = (byte) ((i7 >> 8) & 255);
        int i12 = i9 + 3;
        this.f9826f = i12;
        bArr[i11] = (byte) ((i7 >> 16) & 255);
        this.f9826f = i9 + 4;
        bArr[i12] = (byte) ((i7 >> 24) & 255);
    }

    public final void o(long j) {
        int i7 = this.f9826f;
        int i9 = i7 + 1;
        this.f9826f = i9;
        byte[] bArr = this.f9824d;
        bArr[i7] = (byte) (j & 255);
        int i10 = i7 + 2;
        this.f9826f = i10;
        bArr[i9] = (byte) ((j >> 8) & 255);
        int i11 = i7 + 3;
        this.f9826f = i11;
        bArr[i10] = (byte) ((j >> 16) & 255);
        int i12 = i7 + 4;
        this.f9826f = i12;
        bArr[i11] = (byte) (255 & (j >> 24));
        int i13 = i7 + 5;
        this.f9826f = i13;
        bArr[i12] = (byte) (((int) (j >> 32)) & 255);
        int i14 = i7 + 6;
        this.f9826f = i14;
        bArr[i13] = (byte) (((int) (j >> 40)) & 255);
        int i15 = i7 + 7;
        this.f9826f = i15;
        bArr[i14] = (byte) (((int) (j >> 48)) & 255);
        this.f9826f = i7 + 8;
        bArr[i15] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void p(int i7, int i9) {
        q((i7 << 3) | i9);
    }

    public final void q(int i7) {
        boolean z3 = f9822i;
        byte[] bArr = this.f9824d;
        if (z3) {
            while ((i7 & (-128)) != 0) {
                int i9 = this.f9826f;
                this.f9826f = i9 + 1;
                q0.m(bArr, i9, (byte) ((i7 & 127) | 128));
                i7 >>>= 7;
            }
            int i10 = this.f9826f;
            this.f9826f = i10 + 1;
            q0.m(bArr, i10, (byte) i7);
            return;
        }
        while ((i7 & (-128)) != 0) {
            int i11 = this.f9826f;
            this.f9826f = i11 + 1;
            bArr[i11] = (byte) ((i7 & 127) | 128);
            i7 >>>= 7;
        }
        int i12 = this.f9826f;
        this.f9826f = i12 + 1;
        bArr[i12] = (byte) i7;
    }

    public final void r(long j) {
        boolean z3 = f9822i;
        byte[] bArr = this.f9824d;
        if (z3) {
            while ((j & (-128)) != 0) {
                int i7 = this.f9826f;
                this.f9826f = i7 + 1;
                q0.m(bArr, i7, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i9 = this.f9826f;
            this.f9826f = i9 + 1;
            q0.m(bArr, i9, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i10 = this.f9826f;
            this.f9826f = i10 + 1;
            bArr[i10] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i11 = this.f9826f;
        this.f9826f = i11 + 1;
        bArr[i11] = (byte) j;
    }
}
