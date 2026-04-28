package com.bytedance.sdk.component.ed.ZAy.ed;

import Z1.a;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class ZAy implements JXf, ed, Cloneable, ByteChannel {
    private static final byte[] JXf = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    ys ZAy;
    long ed;

    public String JXf() {
        try {
            return ZAy(this.ed, JEb.ZAy);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean ZAy() {
        return this.ed == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public byte ed() {
        long j = this.ed;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        ys ysVar = this.ZAy;
        int i7 = ysVar.ed;
        int i9 = ysVar.JXf;
        int i10 = i7 + 1;
        byte b8 = ysVar.ZAy[i7];
        this.ed = j - 1;
        if (i10 == i9) {
            this.ZAy = ysVar.ed();
            HFI.ZAy(ysVar);
        } else {
            ysVar.ed = i10;
        }
        return b8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZAy)) {
            return false;
        }
        ZAy zAy = (ZAy) obj;
        long j = this.ed;
        if (j != zAy.ed) {
            return false;
        }
        long j9 = 0;
        if (j == 0) {
            return true;
        }
        ys ysVar = this.ZAy;
        ys ysVar2 = zAy.ZAy;
        int i7 = ysVar.ed;
        int i9 = ysVar2.ed;
        while (j9 < this.ed) {
            long jMin = Math.min(ysVar.JXf - i7, ysVar2.JXf - i9);
            int i10 = 0;
            while (i10 < jMin) {
                int i11 = i7 + 1;
                int i12 = i9 + 1;
                if (ysVar.ZAy[i7] != ysVar2.ZAy[i9]) {
                    return false;
                }
                i10++;
                i7 = i11;
                i9 = i12;
            }
            if (i7 == ysVar.JXf) {
                ysVar = ysVar.HFI;
                i7 = ysVar.ed;
            }
            if (i9 == ysVar2.JXf) {
                ysVar2 = ysVar2.HFI;
                i9 = ysVar2.ed;
            }
            j9 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        ys ysVar = this.ZAy;
        if (ysVar == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i9 = ysVar.JXf;
            for (int i10 = ysVar.ed; i10 < i9; i10++) {
                i7 = (i7 * 31) + ysVar.ZAy[i10];
            }
            ysVar = ysVar.HFI;
        } while (ysVar != this.ZAy);
        return i7;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public ZAy clone() {
        ZAy zAy = new ZAy();
        if (this.ed == 0) {
            return zAy;
        }
        ys ysVarZAy = this.ZAy.ZAy();
        zAy.ZAy = ysVarZAy;
        ysVarZAy.qQ = ysVarZAy;
        ysVarZAy.HFI = ysVarZAy;
        ys ysVar = this.ZAy;
        while (true) {
            ysVar = ysVar.HFI;
            if (ysVar == this.ZAy) {
                zAy.ed = this.ed;
                return zAy;
            }
            zAy.ZAy.qQ.ZAy(ysVar.ZAy());
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        ys ysVar = this.ZAy;
        if (ysVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), ysVar.JXf - ysVar.ed);
        byteBuffer.put(ysVar.ZAy, ysVar.ed, iMin);
        int i7 = ysVar.ed + iMin;
        ysVar.ed = i7;
        this.ed -= (long) iMin;
        if (i7 == ysVar.JXf) {
            this.ZAy = ysVar.ed();
            HFI.ZAy(ysVar);
        }
        return iMin;
    }

    public String toString() {
        return ys().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            ys ysVarJXf = JXf(1);
            int iMin = Math.min(i7, 8192 - ysVarJXf.JXf);
            byteBuffer.get(ysVarJXf.ZAy, ysVarJXf.JXf, iMin);
            i7 -= iMin;
            ysVarJXf.JXf += iMin;
        }
        this.ed += (long) iRemaining;
        return iRemaining;
    }

    public final pc ys() {
        long j = this.ed;
        if (j <= 2147483647L) {
            return pc((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.ed);
    }

    public String ZAy(long j, Charset charset) throws EOFException {
        JEb.ZAy(this.ed, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        ys ysVar = this.ZAy;
        int i7 = ysVar.ed;
        if (((long) i7) + j > ysVar.JXf) {
            return new String(ZAy(j), charset);
        }
        String str = new String(ysVar.ZAy, i7, (int) j, charset);
        int i9 = (int) (((long) ysVar.ed) + j);
        ysVar.ed = i9;
        this.ed -= j;
        if (i9 == ysVar.JXf) {
            this.ZAy = ysVar.ed();
            HFI.ZAy(ysVar);
        }
        return str;
    }

    public ys JXf(int i7) {
        if (i7 > 0 && i7 <= 8192) {
            ys ysVar = this.ZAy;
            if (ysVar == null) {
                ys ysVarZAy = HFI.ZAy();
                this.ZAy = ysVarZAy;
                ysVarZAy.qQ = ysVarZAy;
                ysVarZAy.HFI = ysVarZAy;
                return ysVarZAy;
            }
            ys ysVar2 = ysVar.qQ;
            return (ysVar2.JXf + i7 > 8192 || !ysVar2.ys) ? ysVar2.ZAy(HFI.ZAy()) : ysVar2;
        }
        throw new IllegalArgumentException();
    }

    public final pc pc(int i7) {
        if (i7 == 0) {
            return pc.JXf;
        }
        return new qQ(this, i7);
    }

    public ZAy ed(byte[] bArr, int i7, int i9) {
        if (bArr != null) {
            long j = i9;
            JEb.ZAy(bArr.length, i7, j);
            int i10 = i9 + i7;
            while (i7 < i10) {
                ys ysVarJXf = JXf(1);
                int iMin = Math.min(i10 - i7, 8192 - ysVarJXf.JXf);
                System.arraycopy(bArr, i7, ysVarJXf.ZAy, ysVarJXf.JXf, iMin);
                i7 += iMin;
                ysVarJXf.JXf += iMin;
            }
            this.ed += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] ZAy(long j) throws EOFException {
        JEb.ZAy(this.ed, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            ZAy(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public void ZAy(byte[] bArr) throws EOFException {
        int i7 = 0;
        while (i7 < bArr.length) {
            int iZAy = ZAy(bArr, i7, bArr.length - i7);
            if (iZAy == -1) {
                throw new EOFException();
            }
            i7 += iZAy;
        }
    }

    public ZAy ed(int i7) {
        ys ysVarJXf = JXf(1);
        byte[] bArr = ysVarJXf.ZAy;
        int i9 = ysVarJXf.JXf;
        ysVarJXf.JXf = i9 + 1;
        bArr[i9] = (byte) i7;
        this.ed++;
        return this;
    }

    public int ZAy(byte[] bArr, int i7, int i9) {
        JEb.ZAy(bArr.length, i7, i9);
        ys ysVar = this.ZAy;
        if (ysVar == null) {
            return -1;
        }
        int iMin = Math.min(i9, ysVar.JXf - ysVar.ed);
        System.arraycopy(ysVar.ZAy, ysVar.ed, bArr, i7, iMin);
        int i10 = ysVar.ed + iMin;
        ysVar.ed = i10;
        this.ed -= (long) iMin;
        if (i10 == ysVar.JXf) {
            this.ZAy = ysVar.ed();
            HFI.ZAy(ysVar);
        }
        return iMin;
    }

    public ZAy ed(long j) {
        if (j == 0) {
            return ed(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        ys ysVarJXf = JXf(iNumberOfTrailingZeros);
        byte[] bArr = ysVarJXf.ZAy;
        int i7 = ysVarJXf.JXf;
        for (int i9 = (i7 + iNumberOfTrailingZeros) - 1; i9 >= i7; i9--) {
            bArr[i9] = JXf[(int) (15 & j)];
            j >>>= 4;
        }
        ysVarJXf.JXf += iNumberOfTrailingZeros;
        this.ed += (long) iNumberOfTrailingZeros;
        return this;
    }

    public ZAy ZAy(String str) {
        return ZAy(str, 0, str.length());
    }

    public ZAy ZAy(String str, int i7, int i9) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i7)));
        }
        if (i9 >= i7) {
            if (i9 > str.length()) {
                StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex > string.length: ", " > ");
                sbQ.append(str.length());
                throw new IllegalArgumentException(sbQ.toString());
            }
            while (i7 < i9) {
                char cCharAt2 = str.charAt(i7);
                if (cCharAt2 < 128) {
                    ys ysVarJXf = JXf(1);
                    byte[] bArr = ysVarJXf.ZAy;
                    int i10 = ysVarJXf.JXf - i7;
                    int iMin = Math.min(i9, 8192 - i10);
                    int i11 = i7 + 1;
                    bArr[i7 + i10] = (byte) cCharAt2;
                    while (true) {
                        i7 = i11;
                        if (i7 >= iMin || (cCharAt = str.charAt(i7)) >= 128) {
                            break;
                        }
                        i11 = i7 + 1;
                        bArr[i7 + i10] = (byte) cCharAt;
                    }
                    int i12 = ysVarJXf.JXf;
                    int i13 = (i10 + i7) - i12;
                    ysVarJXf.JXf = i12 + i13;
                    this.ed += (long) i13;
                } else {
                    if (cCharAt2 < 2048) {
                        ed((cCharAt2 >> 6) | 192);
                        ed((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i14 = i7 + 1;
                        char cCharAt3 = i14 < i9 ? str.charAt(i14) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i15 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            ed((i15 >> 18) | 240);
                            ed(((i15 >> 12) & 63) | 128);
                            ed(((i15 >> 6) & 63) | 128);
                            ed((i15 & 63) | 128);
                            i7 += 2;
                        } else {
                            ed(63);
                            i7 = i14;
                        }
                    } else {
                        ed((cCharAt2 >> '\f') | 224);
                        ed(((cCharAt2 >> 6) & 63) | 128);
                        ed((cCharAt2 & '?') | 128);
                    }
                    i7++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(a.e(i9, i7, "endIndex < beginIndex: ", " < "));
    }

    public ZAy ZAy(int i7) {
        if (i7 < 128) {
            ed(i7);
        } else if (i7 < 2048) {
            ed((i7 >> 6) | 192);
            ed((i7 & 63) | 128);
        } else if (i7 < 65536) {
            if (i7 >= 55296 && i7 <= 57343) {
                ed(63);
            } else {
                ed((i7 >> 12) | 224);
                ed(((i7 >> 6) & 63) | 128);
                ed((i7 & 63) | 128);
            }
        } else if (i7 <= 1114111) {
            ed((i7 >> 18) | 240);
            ed(((i7 >> 12) & 63) | 128);
            ed(((i7 >> 6) & 63) | 128);
            ed((i7 & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i7));
        }
        return this;
    }

    public ZAy ZAy(String str, int i7, int i9, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i7 < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i7)));
        }
        if (i9 >= i7) {
            if (i9 > str.length()) {
                StringBuilder sbQ = AbstractC3879d.q(i9, "endIndex > string.length: ", " > ");
                sbQ.append(str.length());
                throw new IllegalArgumentException(sbQ.toString());
            }
            if (charset != null) {
                if (charset.equals(JEb.ZAy)) {
                    return ZAy(str, i7, i9);
                }
                byte[] bytes = str.substring(i7, i9).getBytes(charset);
                return ed(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException(a.e(i9, i7, "endIndex < beginIndex: ", " < "));
    }
}
