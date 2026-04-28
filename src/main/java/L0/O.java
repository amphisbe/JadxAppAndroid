package L0;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f5094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.u f5096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F0.W f5097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F0.W f5098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F0.W f5099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5100g;

    public O(O0.c cVar) {
        this.f5094a = cVar;
        int i7 = cVar.f6002b;
        this.f5095b = i7;
        this.f5096c = new A0.u(32);
        F0.W w9 = new F0.W(0L, i7);
        this.f5097d = w9;
        this.f5098e = w9;
        this.f5099f = w9;
    }

    public static F0.W c(F0.W w9, long j, ByteBuffer byteBuffer, int i7) {
        while (j >= w9.f2733b) {
            w9 = (F0.W) w9.f2736e;
        }
        while (i7 > 0) {
            int iMin = Math.min(i7, (int) (w9.f2733b - j));
            O0.a aVar = (O0.a) w9.f2735d;
            byteBuffer.put(aVar.f5996a, ((int) (j - w9.f2732a)) + aVar.f5997b, iMin);
            i7 -= iMin;
            j += (long) iMin;
            if (j == w9.f2733b) {
                w9 = (F0.W) w9.f2736e;
            }
        }
        return w9;
    }

    public static F0.W d(F0.W w9, long j, byte[] bArr, int i7) {
        while (j >= w9.f2733b) {
            w9 = (F0.W) w9.f2736e;
        }
        int i9 = i7;
        while (i9 > 0) {
            int iMin = Math.min(i9, (int) (w9.f2733b - j));
            O0.a aVar = (O0.a) w9.f2735d;
            System.arraycopy(aVar.f5996a, ((int) (j - w9.f2732a)) + aVar.f5997b, bArr, i7 - i9, iMin);
            i9 -= iMin;
            j += (long) iMin;
            if (j == w9.f2733b) {
                w9 = (F0.W) w9.f2736e;
            }
        }
        return w9;
    }

    public static F0.W e(F0.W w9, E0.f fVar, P p7, A0.u uVar) {
        int iT;
        if (fVar.f(1073741824)) {
            long j = p7.f5102b;
            uVar.v(1);
            F0.W wD = d(w9, j, uVar.f70c, 1);
            long j9 = j + 1;
            byte b8 = uVar.f70c[0];
            boolean z3 = (b8 & ByteCompanionObject.MIN_VALUE) != 0;
            int i7 = b8 & ByteCompanionObject.MAX_VALUE;
            E0.b bVar = fVar.f2058c;
            byte[] bArr = bVar.f2049a;
            if (bArr == null) {
                bVar.f2049a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            w9 = d(wD, j9, bVar.f2049a, i7);
            long j10 = j9 + ((long) i7);
            if (z3) {
                uVar.v(2);
                w9 = d(w9, j10, uVar.f70c, 2);
                j10 += 2;
                iT = uVar.t();
            } else {
                iT = 1;
            }
            int[] iArr = bVar.f2052d;
            if (iArr == null || iArr.length < iT) {
                iArr = new int[iT];
            }
            int[] iArr2 = bVar.f2053e;
            if (iArr2 == null || iArr2.length < iT) {
                iArr2 = new int[iT];
            }
            if (z3) {
                int i9 = iT * 6;
                uVar.v(i9);
                w9 = d(w9, j10, uVar.f70c, i9);
                j10 += (long) i9;
                uVar.y(0);
                for (int i10 = 0; i10 < iT; i10++) {
                    iArr[i10] = uVar.t();
                    iArr2[i10] = uVar.r();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = p7.f5101a - ((int) (j10 - p7.f5102b));
            }
            R0.D d9 = (R0.D) p7.f5103c;
            int i11 = A0.A.f7a;
            byte[] bArr2 = d9.f6792b;
            byte[] bArr3 = bVar.f2049a;
            bVar.f2054f = iT;
            bVar.f2052d = iArr;
            bVar.f2053e = iArr2;
            bVar.f2050b = bArr2;
            bVar.f2049a = bArr3;
            int i12 = d9.f6791a;
            bVar.f2051c = i12;
            int i13 = d9.f6793c;
            bVar.f2055g = i13;
            int i14 = d9.f6794d;
            bVar.f2056h = i14;
            MediaCodec.CryptoInfo cryptoInfo = bVar.f2057i;
            cryptoInfo.numSubSamples = iT;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i12;
            if (A0.A.f7a >= 24) {
                C4015c c4015c = bVar.j;
                c4015c.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) c4015c.f34896c;
                pattern.set(i13, i14);
                ((MediaCodec.CryptoInfo) c4015c.f34895b).setPattern(pattern);
            }
            long j11 = p7.f5102b;
            int i15 = (int) (j10 - j11);
            p7.f5102b = j11 + ((long) i15);
            p7.f5101a -= i15;
        }
        if (!fVar.f(com.ss.ttm.player.C.ENCODING_PCM_MU_LAW)) {
            fVar.q(p7.f5101a);
            return c(w9, p7.f5102b, fVar.f2059d, p7.f5101a);
        }
        uVar.v(4);
        F0.W wD2 = d(w9, p7.f5102b, uVar.f70c, 4);
        int iR = uVar.r();
        p7.f5102b += 4;
        p7.f5101a -= 4;
        fVar.q(iR);
        F0.W wC = c(wD2, p7.f5102b, fVar.f2059d, iR);
        p7.f5102b += (long) iR;
        int i16 = p7.f5101a - iR;
        p7.f5101a = i16;
        ByteBuffer byteBuffer = fVar.f2062g;
        if (byteBuffer == null || byteBuffer.capacity() < i16) {
            fVar.f2062g = ByteBuffer.allocate(i16);
        } else {
            fVar.f2062g.clear();
        }
        return c(wC, p7.f5102b, fVar.f2062g, p7.f5101a);
    }

    public final void a(long j) {
        F0.W w9;
        if (j == -1) {
            return;
        }
        while (true) {
            w9 = this.f5097d;
            if (j < w9.f2733b) {
                break;
            }
            O0.c cVar = this.f5094a;
            O0.a aVar = (O0.a) w9.f2735d;
            synchronized (cVar) {
                O0.a[] aVarArr = cVar.f6003c;
                aVarArr[0] = aVar;
                cVar.a(aVarArr);
            }
            F0.W w10 = this.f5097d;
            w10.f2735d = null;
            F0.W w11 = (F0.W) w10.f2736e;
            w10.f2736e = null;
            this.f5097d = w11;
        }
        if (this.f5098e.f2732a < w9.f2732a) {
            this.f5098e = w9;
        }
    }

    public final int b(int i7) {
        O0.a aVar;
        F0.W w9 = this.f5099f;
        if (!w9.f2734c) {
            O0.c cVar = this.f5094a;
            synchronized (cVar) {
                try {
                    cVar.f6005e++;
                    int i9 = cVar.f6006f;
                    if (i9 > 0) {
                        O0.a[] aVarArr = cVar.f6007g;
                        int i10 = i9 - 1;
                        cVar.f6006f = i10;
                        aVar = aVarArr[i10];
                        aVar.getClass();
                        cVar.f6007g[cVar.f6006f] = null;
                    } else {
                        aVar = new O0.a(new byte[cVar.f6002b], 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            F0.W w10 = new F0.W(this.f5099f.f2733b, this.f5095b);
            w9.f2735d = aVar;
            w9.f2736e = w10;
            w9.f2734c = true;
        }
        return Math.min(i7, (int) (this.f5099f.f2733b - this.f5100g));
    }
}
