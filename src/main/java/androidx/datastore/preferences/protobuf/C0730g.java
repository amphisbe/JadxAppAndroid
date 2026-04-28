package androidx.datastore.preferences.protobuf;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.jvm.internal.ByteCompanionObject;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0730g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E5.h f9807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FileInputStream f9808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f9809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9814i;
    public int j = Integer.MAX_VALUE;

    public C0730g(FileInputStream fileInputStream) {
        Charset charset = AbstractC0746x.f9860a;
        this.f9808c = fileInputStream;
        this.f9809d = new byte[4096];
        this.f9810e = 0;
        this.f9812g = 0;
        this.f9814i = 0;
    }

    public final int A() {
        return s();
    }

    public final long B() {
        return t();
    }

    public final void C() {
        int i7 = this.f9810e + this.f9811f;
        this.f9810e = i7;
        int i9 = this.f9814i + i7;
        int i10 = this.j;
        if (i9 <= i10) {
            this.f9811f = 0;
            return;
        }
        int i11 = i9 - i10;
        this.f9811f = i11;
        this.f9810e = i7 - i11;
    }

    public final void D(int i7) {
        if (G(i7)) {
            return;
        }
        if (i7 <= (Integer.MAX_VALUE - this.f9814i) - this.f9812g) {
            throw C0748z.f();
        }
        throw new C0748z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final boolean E(int i7) throws C0748z {
        int iZ;
        int i9 = i7 & 7;
        int i10 = 0;
        if (i9 == 0) {
            int i11 = this.f9810e - this.f9812g;
            byte[] bArr = this.f9809d;
            if (i11 >= 10) {
                while (i10 < 10) {
                    int i12 = this.f9812g;
                    this.f9812g = i12 + 1;
                    if (bArr[i12] < 0) {
                        i10++;
                    }
                }
                throw C0748z.c();
            }
            while (i10 < 10) {
                if (this.f9812g == this.f9810e) {
                    D(1);
                }
                int i13 = this.f9812g;
                this.f9812g = i13 + 1;
                if (bArr[i13] < 0) {
                    i10++;
                }
            }
            throw C0748z.c();
            return true;
        }
        if (i9 == 1) {
            F(8);
            return true;
        }
        if (i9 == 2) {
            F(s());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw C0748z.b();
            }
            F(4);
            return true;
        }
        do {
            iZ = z();
            if (iZ == 0) {
                break;
            }
        } while (E(iZ));
        a(((i7 >>> 3) << 3) | 4);
        return true;
    }

    public final void F(int i7) throws C0748z {
        int i9 = this.f9810e;
        int i10 = this.f9812g;
        int i11 = i9 - i10;
        if (i7 <= i11 && i7 >= 0) {
            this.f9812g = i10 + i7;
            return;
        }
        FileInputStream fileInputStream = this.f9808c;
        if (i7 < 0) {
            throw C0748z.d();
        }
        int i12 = this.f9814i;
        int i13 = i12 + i10;
        int i14 = i13 + i7;
        int i15 = this.j;
        if (i14 > i15) {
            F((i15 - i12) - i10);
            throw C0748z.f();
        }
        this.f9814i = i13;
        this.f9810e = 0;
        this.f9812g = 0;
        while (i11 < i7) {
            long j = i7 - i11;
            try {
                long jSkip = fileInputStream.skip(j);
                if (jSkip < 0 || jSkip > j) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                }
                if (jSkip == 0) {
                    break;
                } else {
                    i11 += (int) jSkip;
                }
            } finally {
                this.f9814i += i11;
                C();
            }
        }
        if (i11 >= i7) {
            return;
        }
        int i16 = this.f9810e;
        int i17 = i16 - this.f9812g;
        this.f9812g = i16;
        D(1);
        while (true) {
            int i18 = i7 - i17;
            int i19 = this.f9810e;
            if (i18 <= i19) {
                this.f9812g = i18;
                return;
            } else {
                i17 += i19;
                this.f9812g = i19;
                D(1);
            }
        }
    }

    public final boolean G(int i7) throws IOException {
        int i9 = this.f9812g;
        int i10 = i9 + i7;
        int i11 = this.f9810e;
        if (i10 <= i11) {
            throw new IllegalStateException(AbstractC4549a.e(i7, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i12 = this.f9814i;
        if (i7 > (Integer.MAX_VALUE - i12) - i9 || i12 + i9 + i7 > this.j) {
            return false;
        }
        byte[] bArr = this.f9809d;
        if (i9 > 0) {
            if (i11 > i9) {
                System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
            }
            this.f9814i += i9;
            this.f9810e -= i9;
            this.f9812g = 0;
        }
        int i13 = this.f9810e;
        int iMin = Math.min(bArr.length - i13, (Integer.MAX_VALUE - this.f9814i) - i13);
        FileInputStream fileInputStream = this.f9808c;
        int i14 = fileInputStream.read(bArr, i13, iMin);
        if (i14 == 0 || i14 < -1 || i14 > bArr.length) {
            throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i14 + "\nThe InputStream implementation is buggy.");
        }
        if (i14 <= 0) {
            return false;
        }
        this.f9810e += i14;
        C();
        if (this.f9810e >= i7) {
            return true;
        }
        return G(i7);
    }

    public final void a(int i7) {
        if (this.f9813h != i7) {
            throw new C0748z("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        return this.f9814i + this.f9812g;
    }

    public final boolean c() {
        return this.f9812g == this.f9810e && !G(1);
    }

    public final void d(int i7) {
        this.j = i7;
        C();
    }

    public final int e(int i7) {
        if (i7 < 0) {
            throw C0748z.d();
        }
        int i9 = this.f9814i + this.f9812g + i7;
        int i10 = this.j;
        if (i9 > i10) {
            throw C0748z.f();
        }
        this.j = i9;
        C();
        return i10;
    }

    public final boolean f() {
        return t() != 0;
    }

    public final double g() {
        return Double.longBitsToDouble(r());
    }

    public final int h() {
        return s();
    }

    public final int i() {
        return q();
    }

    public final long j() {
        return r();
    }

    public final float k() {
        return Float.intBitsToFloat(q());
    }

    public final int l() {
        return s();
    }

    public final long m() {
        return t();
    }

    public final byte[] n(int i7) {
        byte[] bArrO = o(i7);
        if (bArrO != null) {
            return bArrO;
        }
        int i9 = this.f9812g;
        int i10 = this.f9810e;
        int length = i10 - i9;
        this.f9814i += i10;
        this.f9812g = 0;
        this.f9810e = 0;
        ArrayList<byte[]> arrayListP = p(i7 - length);
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f9809d, i9, bArr, 0, length);
        for (byte[] bArr2 : arrayListP) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] o(int i7) {
        if (i7 == 0) {
            return AbstractC0746x.f9861b;
        }
        if (i7 < 0) {
            throw C0748z.d();
        }
        int i9 = this.f9814i;
        int i10 = this.f9812g;
        int i11 = i9 + i10 + i7;
        if (i11 - Integer.MAX_VALUE > 0) {
            throw new C0748z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i12 = this.j;
        if (i11 > i12) {
            F((i12 - i9) - i10);
            throw C0748z.f();
        }
        int i13 = this.f9810e - i10;
        int i14 = i7 - i13;
        FileInputStream fileInputStream = this.f9808c;
        if (i14 >= 4096 && i14 > fileInputStream.available()) {
            return null;
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f9809d, this.f9812g, bArr, 0, i13);
        this.f9814i += this.f9810e;
        this.f9812g = 0;
        this.f9810e = 0;
        while (i13 < i7) {
            int i15 = fileInputStream.read(bArr, i13, i7 - i13);
            if (i15 == -1) {
                throw C0748z.f();
            }
            this.f9814i += i15;
            i13 += i15;
        }
        return bArr;
    }

    public final ArrayList p(int i7) {
        ArrayList arrayList = new ArrayList();
        while (i7 > 0) {
            int iMin = Math.min(i7, 4096);
            byte[] bArr = new byte[iMin];
            int i9 = 0;
            while (i9 < iMin) {
                int i10 = this.f9808c.read(bArr, i9, iMin - i9);
                if (i10 == -1) {
                    throw C0748z.f();
                }
                this.f9814i += i10;
                i9 += i10;
            }
            i7 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int q() {
        int i7 = this.f9812g;
        if (this.f9810e - i7 < 4) {
            D(4);
            i7 = this.f9812g;
        }
        this.f9812g = i7 + 4;
        byte[] bArr = this.f9809d;
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    public final long r() {
        int i7 = this.f9812g;
        if (this.f9810e - i7 < 8) {
            D(8);
            i7 = this.f9812g;
        }
        this.f9812g = i7 + 8;
        byte[] bArr = this.f9809d;
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    public final int s() {
        int i7;
        int i9 = this.f9812g;
        int i10 = this.f9810e;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.f9809d;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.f9812g = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                if (i13 < 0) {
                    i7 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        i7 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i7 = (-2080896) ^ i17;
                        } else {
                            i14 = i9 + 5;
                            byte b10 = bArr[i16];
                            int i18 = (i17 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i7 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i18;
                            }
                            i7 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.f9812g = i12;
                return i7;
            }
        }
        return (int) u();
    }

    public final long t() {
        long j;
        long j9;
        long j10;
        long j11;
        int i7 = this.f9812g;
        int i9 = this.f9810e;
        if (i9 != i7) {
            int i10 = i7 + 1;
            byte[] bArr = this.f9809d;
            byte b8 = bArr[i7];
            if (b8 >= 0) {
                this.f9812g = i10;
                return b8;
            }
            if (i9 - i10 >= 9) {
                int i11 = i7 + 2;
                int i12 = (bArr[i10] << 7) ^ b8;
                if (i12 < 0) {
                    j = i12 ^ (-128);
                } else {
                    int i13 = i7 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        j = i14 ^ 16256;
                        i11 = i13;
                    } else {
                        int i15 = i7 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            j11 = (-2080896) ^ i16;
                        } else {
                            long j12 = i16;
                            i11 = i7 + 5;
                            long j13 = j12 ^ (((long) bArr[i15]) << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                i15 = i7 + 6;
                                long j14 = j13 ^ (((long) bArr[i11]) << 35);
                                if (j14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    i11 = i7 + 7;
                                    j13 = j14 ^ (((long) bArr[i15]) << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i15 = i7 + 8;
                                        j14 = j13 ^ (((long) bArr[i11]) << 49);
                                        if (j14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i11 = i7 + 9;
                                            long j15 = (j14 ^ (((long) bArr[i15]) << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                int i17 = i7 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i11 = i17;
                                                }
                                            }
                                            j = j15;
                                        }
                                    }
                                }
                                j11 = j9 ^ j14;
                            }
                            j = j10 ^ j13;
                        }
                        i11 = i15;
                        j = j11;
                    }
                }
                this.f9812g = i11;
                return j;
            }
        }
        return u();
    }

    public final long u() throws C0748z {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            if (this.f9812g == this.f9810e) {
                D(1);
            }
            int i9 = this.f9812g;
            this.f9812g = i9 + 1;
            byte b8 = this.f9809d[i9];
            j |= ((long) (b8 & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((b8 & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw C0748z.c();
    }

    public final int v() {
        return q();
    }

    public final long w() {
        return r();
    }

    public final int x() {
        int iS = s();
        return (-(iS & 1)) ^ (iS >>> 1);
    }

    public final long y() {
        long jT = t();
        return (-(jT & 1)) ^ (jT >>> 1);
    }

    public final int z() {
        if (c()) {
            this.f9813h = 0;
            return 0;
        }
        int iS = s();
        this.f9813h = iS;
        if ((iS >>> 3) != 0) {
            return iS;
        }
        throw new C0748z("Protocol message contained an invalid tag (zero).");
    }
}
