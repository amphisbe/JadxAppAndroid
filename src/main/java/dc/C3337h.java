package dc;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.AbstractC3930a;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: dc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3337h implements InterfaceC3339j, InterfaceC3338i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f31222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f31223b;

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i A(String str) {
        c0(str);
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final long B(J source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long j9 = source.read(this, 8192L);
            if (j9 == -1) {
                return j;
            }
            j += j9;
        }
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i C(long j) {
        W(j);
        return this;
    }

    @Override // dc.InterfaceC3339j
    public final byte[] D() {
        return s(this.f31223b);
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i F(C3340k c3340k) {
        P(c3340k);
        return this;
    }

    public final C3340k G() {
        long j = this.f31223b;
        if (j <= 2147483647L) {
            return I((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f31223b).toString());
    }

    public final C3340k I(int i7) {
        if (i7 == 0) {
            return C3340k.f31224d;
        }
        P4.f.i(this.f31223b, 0L, i7);
        E e2 = this.f31222a;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7) {
            Intrinsics.checkNotNull(e2);
            int i12 = e2.f31189c;
            int i13 = e2.f31188b;
            if (i12 == i13) {
                throw new AssertionError("s.limit == s.pos");
            }
            i10 += i12 - i13;
            i11++;
            e2 = e2.f31192f;
        }
        byte[][] bArr = new byte[i11][];
        int[] iArr = new int[i11 * 2];
        E e10 = this.f31222a;
        int i14 = 0;
        while (i9 < i7) {
            Intrinsics.checkNotNull(e10);
            bArr[i14] = e10.f31187a;
            i9 += e10.f31189c - e10.f31188b;
            iArr[i14] = Math.min(i9, i7);
            iArr[i14 + i11] = e10.f31188b;
            e10.f31190d = true;
            i14++;
            e10 = e10.f31192f;
        }
        return new G(bArr, iArr);
    }

    @Override // dc.InterfaceC3339j
    public final String J(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return w(this.f31223b, charset);
    }

    public final E K(int i7) {
        if (i7 < 1 || i7 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        E e2 = this.f31222a;
        if (e2 == null) {
            E eB = F.b();
            this.f31222a = eB;
            eB.f31193g = eB;
            eB.f31192f = eB;
            return eB;
        }
        Intrinsics.checkNotNull(e2);
        E e10 = e2.f31193g;
        Intrinsics.checkNotNull(e10);
        if (e10.f31189c + i7 <= 8192 && e10.f31191e) {
            return e10;
        }
        E eB2 = F.b();
        e10.b(eB2);
        return eB2;
    }

    @Override // dc.InterfaceC3339j
    public final int L(y options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iB = ec.a.b(this, options, false);
        if (iB == -1) {
            return -1;
        }
        skip(options.f31262a[iB].d());
        return iB;
    }

    @Override // dc.InterfaceC3339j
    public final C3340k M() {
        return x(this.f31223b);
    }

    @Override // dc.InterfaceC3339j
    public final boolean N(long j, C3340k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int iD = bytes.d();
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j < 0 || iD < 0 || this.f31223b - j < iD || bytes.d() < iD) {
            return false;
        }
        for (int i7 = 0; i7 < iD; i7++) {
            if (o(((long) i7) + j) != bytes.i(i7)) {
                return false;
            }
        }
        return true;
    }

    public final void P(C3340k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.s(this, byteString.d());
    }

    public final void Q(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        R(source, 0, source.length);
    }

    public final void R(byte[] source, int i7, int i9) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = i9;
        P4.f.i(source.length, i7, j);
        int i10 = i9 + i7;
        while (i7 < i10) {
            E eK = K(1);
            int iMin = Math.min(i10 - i7, 8192 - eK.f31189c);
            int i11 = i7 + iMin;
            Yb.d.K(source, eK.f31189c, i7, eK.f31187a, i11);
            eK.f31189c += iMin;
            i7 = i11;
        }
        this.f31223b += j;
    }

    @Override // dc.H
    public final void S(C3337h source, long j) {
        E e2;
        E eB;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        P4.f.i(source.f31223b, 0L, j);
        while (j > 0) {
            E e10 = source.f31222a;
            Intrinsics.checkNotNull(e10);
            int i7 = e10.f31189c;
            E e11 = source.f31222a;
            Intrinsics.checkNotNull(e11);
            long j9 = i7 - e11.f31188b;
            int i9 = 0;
            if (j < j9) {
                E e12 = this.f31222a;
                if (e12 != null) {
                    Intrinsics.checkNotNull(e12);
                    e2 = e12.f31193g;
                } else {
                    e2 = null;
                }
                if (e2 != null && e2.f31191e) {
                    if ((((long) e2.f31189c) + j) - ((long) (e2.f31190d ? 0 : e2.f31188b)) <= 8192) {
                        E e13 = source.f31222a;
                        Intrinsics.checkNotNull(e13);
                        e13.d(e2, (int) j);
                        source.f31223b -= j;
                        this.f31223b += j;
                        return;
                    }
                }
                E e14 = source.f31222a;
                Intrinsics.checkNotNull(e14);
                int i10 = (int) j;
                if (i10 <= 0) {
                    e14.getClass();
                } else if (i10 <= e14.f31189c - e14.f31188b) {
                    if (i10 >= 1024) {
                        eB = e14.c();
                    } else {
                        eB = F.b();
                        int i11 = e14.f31188b;
                        Yb.d.K(e14.f31187a, 0, i11, eB.f31187a, i11 + i10);
                    }
                    eB.f31189c = eB.f31188b + i10;
                    e14.f31188b += i10;
                    E e15 = e14.f31193g;
                    Intrinsics.checkNotNull(e15);
                    e15.b(eB);
                    source.f31222a = eB;
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            E e16 = source.f31222a;
            Intrinsics.checkNotNull(e16);
            long j10 = e16.f31189c - e16.f31188b;
            source.f31222a = e16.a();
            E e17 = this.f31222a;
            if (e17 == null) {
                this.f31222a = e16;
                e16.f31193g = e16;
                e16.f31192f = e16;
            } else {
                Intrinsics.checkNotNull(e17);
                E e18 = e17.f31193g;
                Intrinsics.checkNotNull(e18);
                e18.b(e16);
                E e19 = e16.f31193g;
                if (e19 == e16) {
                    throw new IllegalStateException("cannot compact");
                }
                Intrinsics.checkNotNull(e19);
                if (e19.f31191e) {
                    int i12 = e16.f31189c - e16.f31188b;
                    E e20 = e16.f31193g;
                    Intrinsics.checkNotNull(e20);
                    int i13 = 8192 - e20.f31189c;
                    E e21 = e16.f31193g;
                    Intrinsics.checkNotNull(e21);
                    if (!e21.f31190d) {
                        E e22 = e16.f31193g;
                        Intrinsics.checkNotNull(e22);
                        i9 = e22.f31188b;
                    }
                    if (i12 <= i13 + i9) {
                        E e23 = e16.f31193g;
                        Intrinsics.checkNotNull(e23);
                        e16.d(e23, i12);
                        e16.a();
                        F.a(e16);
                    }
                }
            }
            source.f31223b -= j10;
            this.f31223b += j10;
            j -= j10;
        }
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i T(int i7, int i9, byte[] bArr) {
        R(bArr, i7, i9);
        return this;
    }

    public final void U(int i7) {
        E eK = K(1);
        int i9 = eK.f31189c;
        eK.f31189c = i9 + 1;
        eK.f31187a[i9] = (byte) i7;
        this.f31223b++;
    }

    @Override // dc.InterfaceC3339j
    public final InputStream V() {
        return new C3336g(this, 0);
    }

    public final void W(long j) {
        boolean z3;
        byte[] bArr;
        if (j == 0) {
            U(48);
            return;
        }
        int i7 = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                c0("-9223372036854775808");
                return;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (j >= 100000000) {
            i7 = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i7 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i7 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i7 = 2;
        }
        if (z3) {
            i7++;
        }
        E eK = K(i7);
        int i9 = eK.f31189c + i7;
        while (true) {
            bArr = eK.f31187a;
            if (j == 0) {
                break;
            }
            long j9 = 10;
            i9--;
            bArr[i9] = ec.a.f31642a[(int) (j % j9)];
            j /= j9;
        }
        if (z3) {
            bArr[i9 - 1] = 45;
        }
        eK.f31189c += i7;
        this.f31223b += (long) i7;
    }

    public final void X(long j) {
        if (j == 0) {
            U(48);
            return;
        }
        long j9 = (j >>> 1) | j;
        long j10 = j9 | (j9 >>> 2);
        long j11 = j10 | (j10 >>> 4);
        long j12 = j11 | (j11 >>> 8);
        long j13 = j12 | (j12 >>> 16);
        long j14 = j13 | (j13 >>> 32);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i7 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        E eK = K(i7);
        int i9 = eK.f31189c;
        for (int i10 = (i9 + i7) - 1; i10 >= i9; i10--) {
            eK.f31187a[i10] = ec.a.f31642a[(int) (15 & j)];
            j >>>= 4;
        }
        eK.f31189c += i7;
        this.f31223b += (long) i7;
    }

    public final void Y(int i7) {
        E eK = K(4);
        int i9 = eK.f31189c;
        byte[] bArr = eK.f31187a;
        bArr[i9] = (byte) ((i7 >>> 24) & 255);
        bArr[i9 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i9 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i9 + 3] = (byte) (i7 & 255);
        eK.f31189c = i9 + 4;
        this.f31223b += 4;
    }

    public final void Z(int i7) {
        E eK = K(2);
        int i9 = eK.f31189c;
        byte[] bArr = eK.f31187a;
        bArr[i9] = (byte) ((i7 >>> 8) & 255);
        bArr[i9 + 1] = (byte) (i7 & 255);
        eK.f31189c = i9 + 2;
        this.f31223b += 2;
    }

    public final void a0(String string, int i7, int i9, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "beginIndex < 0: ").toString());
        }
        if (i9 < i7) {
            throw new IllegalArgumentException(Z1.a.e(i9, i7, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i9 > string.length()) {
            StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex > string.length: ", " > ");
            sbQ.append(string.length());
            throw new IllegalArgumentException(sbQ.toString().toString());
        }
        if (Intrinsics.areEqual(charset, AbstractC3930a.f34522a)) {
            b0(i7, i9, string);
            return;
        }
        String strSubstring = string.substring(i7, i9);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        R(bytes, 0, bytes.length);
    }

    public final void b0(int i7, int i9, String string) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "beginIndex < 0: ").toString());
        }
        if (i9 < i7) {
            throw new IllegalArgumentException(Z1.a.e(i9, i7, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i9 > string.length()) {
            StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex > string.length: ", " > ");
            sbQ.append(string.length());
            throw new IllegalArgumentException(sbQ.toString().toString());
        }
        while (i7 < i9) {
            char cCharAt2 = string.charAt(i7);
            if (cCharAt2 < 128) {
                E eK = K(1);
                int i10 = eK.f31189c - i7;
                int iMin = Math.min(i9, 8192 - i10);
                int i11 = i7 + 1;
                byte[] bArr = eK.f31187a;
                bArr[i7 + i10] = (byte) cCharAt2;
                while (true) {
                    i7 = i11;
                    if (i7 >= iMin || (cCharAt = string.charAt(i7)) >= 128) {
                        break;
                    }
                    i11 = i7 + 1;
                    bArr[i7 + i10] = (byte) cCharAt;
                }
                int i12 = eK.f31189c;
                int i13 = (i10 + i7) - i12;
                eK.f31189c = i12 + i13;
                this.f31223b += (long) i13;
            } else {
                if (cCharAt2 < 2048) {
                    E eK2 = K(2);
                    int i14 = eK2.f31189c;
                    byte[] bArr2 = eK2.f31187a;
                    bArr2[i14] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i14 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    eK2.f31189c = i14 + 2;
                    this.f31223b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    E eK3 = K(3);
                    int i15 = eK3.f31189c;
                    byte[] bArr3 = eK3.f31187a;
                    bArr3[i15] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i15 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i15 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    eK3.f31189c = i15 + 3;
                    this.f31223b += 3;
                } else {
                    int i16 = i7 + 1;
                    char cCharAt3 = i16 < i9 ? string.charAt(i16) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        U(63);
                        i7 = i16;
                    } else {
                        int i17 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        E eK4 = K(4);
                        int i18 = eK4.f31189c;
                        byte[] bArr4 = eK4.f31187a;
                        bArr4[i18] = (byte) ((i17 >> 18) | 240);
                        bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                        bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                        bArr4[i18 + 3] = (byte) ((i17 & 63) | 128);
                        eK4.f31189c = i18 + 4;
                        this.f31223b += 4;
                        i7 += 2;
                    }
                }
                i7++;
            }
        }
    }

    public final void c0(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        b0(0, string.length(), string);
    }

    public final Object clone() {
        C3337h c3337h = new C3337h();
        if (this.f31223b != 0) {
            E e2 = this.f31222a;
            Intrinsics.checkNotNull(e2);
            E eC = e2.c();
            c3337h.f31222a = eC;
            eC.f31193g = eC;
            eC.f31192f = eC;
            for (E e10 = e2.f31192f; e10 != e2; e10 = e10.f31192f) {
                E e11 = eC.f31193g;
                Intrinsics.checkNotNull(e11);
                Intrinsics.checkNotNull(e10);
                e11.b(e10.c());
            }
            c3337h.f31223b = this.f31223b;
        }
        return c3337h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, dc.H
    public final void close() {
    }

    public final void d0(int i7) {
        String str;
        int i9 = 0;
        if (i7 < 128) {
            U(i7);
            return;
        }
        if (i7 < 2048) {
            E eK = K(2);
            int i10 = eK.f31189c;
            byte[] bArr = eK.f31187a;
            bArr[i10] = (byte) ((i7 >> 6) | 192);
            bArr[1 + i10] = (byte) ((i7 & 63) | 128);
            eK.f31189c = i10 + 2;
            this.f31223b += 2;
            return;
        }
        if (55296 <= i7 && i7 < 57344) {
            U(63);
            return;
        }
        if (i7 < 65536) {
            E eK2 = K(3);
            int i11 = eK2.f31189c;
            byte[] bArr2 = eK2.f31187a;
            bArr2[i11] = (byte) ((i7 >> 12) | 224);
            bArr2[1 + i11] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[2 + i11] = (byte) ((i7 & 63) | 128);
            eK2.f31189c = i11 + 3;
            this.f31223b += 3;
            return;
        }
        if (i7 <= 1114111) {
            E eK3 = K(4);
            int i12 = eK3.f31189c;
            byte[] bArr3 = eK3.f31187a;
            bArr3[i12] = (byte) ((i7 >> 18) | 240);
            bArr3[1 + i12] = (byte) (((i7 >> 12) & 63) | 128);
            bArr3[2 + i12] = (byte) (((i7 >> 6) & 63) | 128);
            bArr3[3 + i12] = (byte) ((i7 & 63) | 128);
            eK3.f31189c = i12 + 4;
            this.f31223b += 4;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected code point: 0x");
        if (i7 != 0) {
            char[] cArr = ec.b.f31643a;
            char[] cArr2 = {cArr[(i7 >> 28) & 15], cArr[(i7 >> 24) & 15], cArr[(i7 >> 20) & 15], cArr[(i7 >> 16) & 15], cArr[(i7 >> 12) & 15], cArr[(i7 >> 8) & 15], cArr[(i7 >> 4) & 15], cArr[i7 & 15]};
            while (i9 < 8 && cArr2[i9] == '0') {
                i9++;
            }
            Intrinsics.checkNotNullParameter(cArr2, "<this>");
            if (i9 < 0) {
                throw new IndexOutOfBoundsException(AbstractC4549a.e(i9, "startIndex: ", ", endIndex: 8, size: 8"));
            }
            if (i9 > 8) {
                throw new IllegalArgumentException(AbstractC4549a.e(i9, "startIndex: ", " > endIndex: 8"));
            }
            str = new String(cArr2, i9, 8 - i9);
        } else {
            str = "0";
        }
        sb2.append(str);
        throw new IllegalArgumentException(sb2.toString());
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3337h) {
                long j = this.f31223b;
                C3337h c3337h = (C3337h) obj;
                if (j == c3337h.f31223b) {
                    if (j != 0) {
                        E e2 = this.f31222a;
                        Intrinsics.checkNotNull(e2);
                        E e10 = c3337h.f31222a;
                        Intrinsics.checkNotNull(e10);
                        int i7 = e2.f31188b;
                        int i9 = e10.f31188b;
                        long j9 = 0;
                        while (j9 < this.f31223b) {
                            long jMin = Math.min(e2.f31189c - i7, e10.f31189c - i9);
                            long j10 = 0;
                            while (j10 < jMin) {
                                int i10 = i7 + 1;
                                byte b8 = e2.f31187a[i7];
                                int i11 = i9 + 1;
                                if (b8 == e10.f31187a[i9]) {
                                    j10++;
                                    i9 = i11;
                                    i7 = i10;
                                }
                            }
                            if (i7 == e2.f31189c) {
                                E e11 = e2.f31192f;
                                Intrinsics.checkNotNull(e11);
                                i7 = e11.f31188b;
                                e2 = e11;
                            }
                            if (i9 == e10.f31189c) {
                                e10 = e10.f31192f;
                                Intrinsics.checkNotNull(e10);
                                i9 = e10.f31188b;
                            }
                            j9 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // dc.InterfaceC3338i, dc.H, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        E e2 = this.f31222a;
        if (e2 == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i9 = e2.f31189c;
            for (int i10 = e2.f31188b; i10 < i9; i10++) {
                i7 = (i7 * 31) + e2.f31187a[i10];
            }
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
        } while (e2 != this.f31222a);
        return i7;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void k() throws EOFException {
        skip(this.f31223b);
    }

    public final long l() {
        long j = this.f31223b;
        if (j == 0) {
            return 0L;
        }
        E e2 = this.f31222a;
        Intrinsics.checkNotNull(e2);
        E e10 = e2.f31193g;
        Intrinsics.checkNotNull(e10);
        int i7 = e10.f31189c;
        if (i7 < 8192 && e10.f31191e) {
            j -= (long) (i7 - e10.f31188b);
        }
        return j;
    }

    public final void m(C3337h out, long j, long j9) {
        Intrinsics.checkNotNullParameter(out, "out");
        P4.f.i(this.f31223b, j, j9);
        if (j9 == 0) {
            return;
        }
        out.f31223b += j9;
        E e2 = this.f31222a;
        while (true) {
            Intrinsics.checkNotNull(e2);
            long j10 = e2.f31189c - e2.f31188b;
            if (j < j10) {
                break;
            }
            j -= j10;
            e2 = e2.f31192f;
        }
        while (j9 > 0) {
            Intrinsics.checkNotNull(e2);
            E eC = e2.c();
            int i7 = eC.f31188b + ((int) j);
            eC.f31188b = i7;
            eC.f31189c = Math.min(i7 + ((int) j9), eC.f31189c);
            E e10 = out.f31222a;
            if (e10 == null) {
                eC.f31193g = eC;
                eC.f31192f = eC;
                out.f31222a = eC;
            } else {
                Intrinsics.checkNotNull(e10);
                E e11 = e10.f31193g;
                Intrinsics.checkNotNull(e11);
                e11.b(eC);
            }
            j9 -= (long) (eC.f31189c - eC.f31188b);
            e2 = e2.f31192f;
            j = 0;
        }
    }

    public final boolean n() {
        return this.f31223b == 0;
    }

    public final byte o(long j) {
        P4.f.i(this.f31223b, j, 1L);
        E e2 = this.f31222a;
        if (e2 == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        long j9 = this.f31223b;
        if (j9 - j < j) {
            while (j9 > j) {
                e2 = e2.f31193g;
                Intrinsics.checkNotNull(e2);
                j9 -= (long) (e2.f31189c - e2.f31188b);
            }
            Intrinsics.checkNotNull(e2);
            return e2.f31187a[(int) ((((long) e2.f31188b) + j) - j9)];
        }
        long j10 = 0;
        while (true) {
            long j11 = ((long) (e2.f31189c - e2.f31188b)) + j10;
            if (j11 > j) {
                Intrinsics.checkNotNull(e2);
                return e2.f31187a[(int) ((((long) e2.f31188b) + j) - j10)];
            }
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
            j10 = j11;
        }
    }

    public final long p(byte b8, long j, long j9) {
        E e2;
        long j10 = j;
        long j11 = j9;
        long j12 = 0;
        if (0 > j10 || j10 > j11) {
            StringBuilder sb2 = new StringBuilder("size=");
            sb2.append(this.f31223b);
            AbstractC4549a.p(sb2, " fromIndex=", j10, " toIndex=");
            sb2.append(j11);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        long j13 = this.f31223b;
        if (j11 > j13) {
            j11 = j13;
        }
        if (j10 != j11 && (e2 = this.f31222a) != null) {
            if (j13 - j10 < j10) {
                while (j13 > j10) {
                    e2 = e2.f31193g;
                    Intrinsics.checkNotNull(e2);
                    j13 -= (long) (e2.f31189c - e2.f31188b);
                }
                while (j13 < j11) {
                    byte[] bArr = e2.f31187a;
                    int iMin = (int) Math.min(e2.f31189c, (((long) e2.f31188b) + j11) - j13);
                    for (int i7 = (int) ((((long) e2.f31188b) + j10) - j13); i7 < iMin; i7++) {
                        if (bArr[i7] == b8) {
                            return ((long) (i7 - e2.f31188b)) + j13;
                        }
                    }
                    j13 += (long) (e2.f31189c - e2.f31188b);
                    e2 = e2.f31192f;
                    Intrinsics.checkNotNull(e2);
                    j10 = j13;
                }
            } else {
                while (true) {
                    long j14 = ((long) (e2.f31189c - e2.f31188b)) + j12;
                    if (j14 > j10) {
                        break;
                    }
                    e2 = e2.f31192f;
                    Intrinsics.checkNotNull(e2);
                    j12 = j14;
                }
                while (j12 < j11) {
                    byte[] bArr2 = e2.f31187a;
                    int iMin2 = (int) Math.min(e2.f31189c, (((long) e2.f31188b) + j11) - j12);
                    for (int i9 = (int) ((((long) e2.f31188b) + j10) - j12); i9 < iMin2; i9++) {
                        if (bArr2[i9] == b8) {
                            return ((long) (i9 - e2.f31188b)) + j12;
                        }
                    }
                    j12 += (long) (e2.f31189c - e2.f31188b);
                    e2 = e2.f31192f;
                    Intrinsics.checkNotNull(e2);
                    j10 = j12;
                }
            }
        }
        return -1L;
    }

    public final long q(C3340k targetBytes) {
        int i7;
        int i9;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        E e2 = this.f31222a;
        if (e2 == null) {
            return -1L;
        }
        long j = this.f31223b;
        long j9 = 0;
        if (j < 0) {
            while (j > 0) {
                e2 = e2.f31193g;
                Intrinsics.checkNotNull(e2);
                j -= (long) (e2.f31189c - e2.f31188b);
            }
            byte[] bArr = targetBytes.f31225a;
            if (bArr.length == 2) {
                byte b8 = bArr[0];
                byte b10 = bArr[1];
                while (j < this.f31223b) {
                    byte[] bArr2 = e2.f31187a;
                    i7 = (int) ((((long) e2.f31188b) + j9) - j);
                    int i10 = e2.f31189c;
                    while (i7 < i10) {
                        byte b11 = bArr2[i7];
                        if (b11 == b8 || b11 == b10) {
                            i9 = e2.f31188b;
                        } else {
                            i7++;
                        }
                    }
                    j9 = ((long) (e2.f31189c - e2.f31188b)) + j;
                    e2 = e2.f31192f;
                    Intrinsics.checkNotNull(e2);
                    j = j9;
                }
                return -1L;
            }
            while (j < this.f31223b) {
                byte[] bArr3 = e2.f31187a;
                i7 = (int) ((((long) e2.f31188b) + j9) - j);
                int i11 = e2.f31189c;
                while (i7 < i11) {
                    byte b12 = bArr3[i7];
                    for (byte b13 : bArr) {
                        if (b12 == b13) {
                            i9 = e2.f31188b;
                        }
                    }
                    i7++;
                }
                j9 = ((long) (e2.f31189c - e2.f31188b)) + j;
                e2 = e2.f31192f;
                Intrinsics.checkNotNull(e2);
                j = j9;
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j10 = ((long) (e2.f31189c - e2.f31188b)) + j;
            if (j10 > 0) {
                break;
            }
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
            j = j10;
        }
        byte[] bArr4 = targetBytes.f31225a;
        if (bArr4.length == 2) {
            byte b14 = bArr4[0];
            byte b15 = bArr4[1];
            while (j < this.f31223b) {
                byte[] bArr5 = e2.f31187a;
                i7 = (int) ((((long) e2.f31188b) + j9) - j);
                int i12 = e2.f31189c;
                while (i7 < i12) {
                    byte b16 = bArr5[i7];
                    if (b16 == b14 || b16 == b15) {
                        i9 = e2.f31188b;
                    } else {
                        i7++;
                    }
                }
                j9 = ((long) (e2.f31189c - e2.f31188b)) + j;
                e2 = e2.f31192f;
                Intrinsics.checkNotNull(e2);
                j = j9;
            }
            return -1L;
        }
        while (j < this.f31223b) {
            byte[] bArr6 = e2.f31187a;
            i7 = (int) ((((long) e2.f31188b) + j9) - j);
            int i13 = e2.f31189c;
            while (i7 < i13) {
                byte b17 = bArr6[i7];
                for (byte b18 : bArr4) {
                    if (b17 == b18) {
                        i9 = e2.f31188b;
                    }
                }
                i7++;
            }
            j9 = ((long) (e2.f31189c - e2.f31188b)) + j;
            e2 = e2.f31192f;
            Intrinsics.checkNotNull(e2);
            j = j9;
        }
        return -1L;
        return ((long) (i7 - i9)) + j;
    }

    @Override // dc.InterfaceC3339j
    public final boolean r(long j) {
        return this.f31223b >= j;
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount < 0: ").toString());
        }
        long j9 = this.f31223b;
        if (j9 == 0) {
            return -1L;
        }
        if (j > j9) {
            j = j9;
        }
        sink.S(this, j);
        return j;
    }

    @Override // dc.InterfaceC3339j
    public final byte readByte() throws EOFException {
        if (this.f31223b == 0) {
            throw new EOFException();
        }
        E e2 = this.f31222a;
        Intrinsics.checkNotNull(e2);
        int i7 = e2.f31188b;
        int i9 = e2.f31189c;
        int i10 = i7 + 1;
        byte b8 = e2.f31187a[i7];
        this.f31223b--;
        if (i10 == i9) {
            this.f31222a = e2.a();
            F.a(e2);
        } else {
            e2.f31188b = i10;
        }
        return b8;
    }

    @Override // dc.InterfaceC3339j
    public final int readInt() throws EOFException {
        if (this.f31223b < 4) {
            throw new EOFException();
        }
        E e2 = this.f31222a;
        Intrinsics.checkNotNull(e2);
        int i7 = e2.f31188b;
        int i9 = e2.f31189c;
        if (i9 - i7 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = e2.f31187a;
        int i10 = i7 + 3;
        int i11 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i12 = i7 + 4;
        int i13 = i11 | (bArr[i10] & 255);
        this.f31223b -= 4;
        if (i12 == i9) {
            this.f31222a = e2.a();
            F.a(e2);
        } else {
            e2.f31188b = i12;
        }
        return i13;
    }

    @Override // dc.InterfaceC3339j
    public final short readShort() throws EOFException {
        if (this.f31223b < 2) {
            throw new EOFException();
        }
        E e2 = this.f31222a;
        Intrinsics.checkNotNull(e2);
        int i7 = e2.f31188b;
        int i9 = e2.f31189c;
        if (i9 - i7 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i10 = i7 + 1;
        byte[] bArr = e2.f31187a;
        int i11 = (bArr[i7] & 255) << 8;
        int i12 = i7 + 2;
        int i13 = (bArr[i10] & 255) | i11;
        this.f31223b -= 2;
        if (i12 == i9) {
            this.f31222a = e2.a();
            F.a(e2);
        } else {
            e2.f31188b = i12;
        }
        return (short) i13;
    }

    public final byte[] s(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount: ").toString());
        }
        if (this.f31223b < j) {
            throw new EOFException();
        }
        int i7 = (int) j;
        byte[] sink = new byte[i7];
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i9 = 0;
        while (i9 < i7) {
            int i10 = read(sink, i9, i7 - i9);
            if (i10 == -1) {
                throw new EOFException();
            }
            i9 += i10;
        }
        return sink;
    }

    @Override // dc.InterfaceC3339j
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            E e2 = this.f31222a;
            if (e2 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, e2.f31189c - e2.f31188b);
            long j9 = iMin;
            this.f31223b -= j9;
            j -= j9;
            int i7 = e2.f31188b + iMin;
            e2.f31188b = i7;
            if (i7 == e2.f31189c) {
                this.f31222a = e2.a();
                F.a(e2);
            }
        }
    }

    @Override // dc.InterfaceC3339j
    public final long t(InterfaceC3338i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j = this.f31223b;
        if (j > 0) {
            sink.S(this, j);
        }
        return j;
    }

    @Override // dc.J
    public final L timeout() {
        return L.f31200d;
    }

    public final String toString() {
        return G().toString();
    }

    public final short u() throws EOFException {
        short s3 = readShort();
        return (short) (((s3 & 255) << 8) | ((65280 & s3) >>> 8));
    }

    @Override // dc.InterfaceC3339j
    public final void v(long j) throws EOFException {
        if (this.f31223b < j) {
            throw new EOFException();
        }
    }

    public final String w(long j, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount: ").toString());
        }
        if (this.f31223b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        E e2 = this.f31222a;
        Intrinsics.checkNotNull(e2);
        int i7 = e2.f31188b;
        if (((long) i7) + j > e2.f31189c) {
            return new String(s(j), charset);
        }
        int i9 = (int) j;
        String str = new String(e2.f31187a, i7, i9, charset);
        int i10 = e2.f31188b + i9;
        e2.f31188b = i10;
        this.f31223b -= j;
        if (i10 == e2.f31189c) {
            this.f31222a = e2.a();
            F.a(e2);
        }
        return str;
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i write(byte[] bArr) {
        Q(bArr);
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i writeByte(int i7) {
        U(i7);
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i writeInt(int i7) {
        Y(i7);
        return this;
    }

    @Override // dc.InterfaceC3338i
    public final /* bridge */ /* synthetic */ InterfaceC3338i writeShort(int i7) {
        Z(i7);
        return this;
    }

    @Override // dc.InterfaceC3339j
    public final C3340k x(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(Z1.a.f(j, "byteCount: ").toString());
        }
        if (this.f31223b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new C3340k(s(j));
        }
        C3340k c3340kI = I((int) j);
        skip(j);
        return c3340kI;
    }

    public final String y() {
        return w(this.f31223b, AbstractC3930a.f34522a);
    }

    @Override // dc.InterfaceC3339j
    public final C3337h z() {
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            E eK = K(1);
            int iMin = Math.min(i7, 8192 - eK.f31189c);
            source.get(eK.f31187a, eK.f31189c, iMin);
            i7 -= iMin;
            eK.f31189c += iMin;
        }
        this.f31223b += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        E e2 = this.f31222a;
        if (e2 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), e2.f31189c - e2.f31188b);
        sink.put(e2.f31187a, e2.f31188b, iMin);
        int i7 = e2.f31188b + iMin;
        e2.f31188b = i7;
        this.f31223b -= (long) iMin;
        if (i7 == e2.f31189c) {
            this.f31222a = e2.a();
            F.a(e2);
        }
        return iMin;
    }

    public final int read(byte[] sink, int i7, int i9) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        P4.f.i(sink.length, i7, i9);
        E e2 = this.f31222a;
        if (e2 == null) {
            return -1;
        }
        int iMin = Math.min(i9, e2.f31189c - e2.f31188b);
        int i10 = e2.f31188b;
        Yb.d.K(e2.f31187a, i7, i10, sink, i10 + iMin);
        int i11 = e2.f31188b + iMin;
        e2.f31188b = i11;
        this.f31223b -= (long) iMin;
        if (i11 == e2.f31189c) {
            this.f31222a = e2.a();
            F.a(e2);
        }
        return iMin;
    }
}
