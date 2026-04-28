package com.mbridge.msdk.foundation.tools;

import com.ss.ttm.player.MediaPlayer;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f25842c;

    public a0(int i7) {
        this(new byte[i7], 0);
    }

    public static int b(String str) {
        int length = str.length();
        int i7 = 0;
        int i9 = 0;
        while (i7 < length) {
            int i10 = i7 + 1;
            char cCharAt = str.charAt(i7);
            if (cCharAt < 128) {
                i9++;
            } else if (cCharAt < 2048) {
                i9 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i9 += 3;
            } else {
                i7 += 2;
                i9 += 4;
            }
            i7 = i10;
        }
        return i9;
    }

    public static int f(int i7) {
        if ((i7 >> 7) == 0) {
            return 1;
        }
        if ((i7 >> 14) == 0) {
            return 2;
        }
        if ((i7 >> 21) == 0) {
            return 3;
        }
        return (i7 >> 28) == 0 ? 4 : 5;
    }

    public byte a() {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        this.f25841b = i7 + 1;
        return bArr[i7];
    }

    public float c() {
        return Float.intBitsToFloat(d());
    }

    public long d(int i7) {
        byte[] bArr = this.f25840a;
        int i9 = i7 + 6;
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i9]) & 255) << 48) | (((long) bArr[i7 + 7]) << 56);
    }

    public long e() {
        long jD = d(this.f25841b);
        this.f25841b += 8;
        return jD;
    }

    public int g() {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        int i9 = i7 + 1;
        this.f25841b = i9;
        byte b8 = bArr[i7];
        if ((b8 >> 7) == 0) {
            return b8;
        }
        int i10 = b8 & ByteCompanionObject.MAX_VALUE;
        int i11 = i7 + 2;
        this.f25841b = i11;
        int i12 = (bArr[i9] << 7) | i10;
        if ((i12 >> 14) == 0) {
            return i12;
        }
        int i13 = i7 + 3;
        this.f25841b = i13;
        int i14 = (i12 & 16383) | (bArr[i11] << 14);
        if ((i14 >> 21) == 0) {
            return i14;
        }
        int i15 = i7 + 4;
        this.f25841b = i15;
        int i16 = (i14 & 2097151) | (bArr[i13] << 21);
        if ((i16 >> 28) == 0) {
            return i16;
        }
        this.f25841b = i7 + 5;
        return (bArr[i15] << 28) | (i16 & 268435455);
    }

    public void h(int i7) {
        this.f25841b = c(this.f25841b, i7);
    }

    public a0(byte[] bArr, int i7) {
        this.f25842c = null;
        this.f25840a = bArr;
        this.f25841b = i7;
    }

    private char[] c(int i7) {
        char[] cArr = this.f25842c;
        if (cArr == null) {
            if (i7 <= 256) {
                this.f25842c = new char[256];
            } else {
                this.f25842c = new char[2048];
            }
        } else if (cArr.length < i7) {
            this.f25842c = new char[2048];
        }
        return this.f25842c;
    }

    public long a(int i7, int i9) {
        long jD = 0;
        if (i9 <= 0) {
            return 0L;
        }
        int i10 = i9 >> 3;
        int i11 = i9 & 7;
        int i12 = 0;
        int i13 = i7;
        for (int i14 = 0; i14 < i10; i14++) {
            jD ^= d(i13);
            i13 += 8;
        }
        int i15 = i11 << 3;
        while (i12 < i15) {
            jD ^= (((long) this.f25840a[i13]) & 255) << i12;
            i12 += 8;
            i13++;
        }
        int i16 = (i7 & 7) << 3;
        return (jD >>> (64 - i16)) | (jD << i16);
    }

    public int d() {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        int i9 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        int i10 = i7 + 3;
        int i11 = i9 | ((bArr[i7 + 2] & 255) << 16);
        this.f25841b = i7 + 4;
        return (bArr[i10] << 24) | i11;
    }

    public short f() {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        int i9 = i7 + 1;
        int i10 = bArr[i7] & 255;
        this.f25841b = i7 + 2;
        return (short) ((bArr[i9] << 8) | i10);
    }

    public byte[] b(int i7) {
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f25840a, this.f25841b, bArr, 0, i7);
        this.f25841b += i7;
        return bArr;
    }

    public String e(int i7) {
        if (i7 < 0) {
            return null;
        }
        if (i7 == 0) {
            return "";
        }
        String strA = a(i7);
        this.f25841b += i7;
        return strA;
    }

    private String a(int i7) {
        if (i7 > 2048) {
            return new String(this.f25840a, this.f25841b, i7, StandardCharsets.UTF_8);
        }
        char[] cArrC = c(i7);
        byte[] bArr = this.f25840a;
        int i9 = this.f25841b;
        int i10 = i7 + i9;
        int i11 = 0;
        while (i9 < i10) {
            int i12 = i9 + 1;
            byte b8 = bArr[i9];
            if (b8 > 0) {
                cArrC[i11] = (char) b8;
                i11++;
                i9 = i12;
            } else if (b8 < -32) {
                i9 += 2;
                cArrC[i11] = (char) ((bArr[i12] & 63) | ((b8 & 31) << 6));
                i11++;
            } else if (b8 < -16) {
                int i13 = i9 + 2;
                i9 += 3;
                cArrC[i11] = (char) (((bArr[i12] & 63) << 6) | ((b8 & 15) << 12) | (bArr[i13] & 63));
                i11++;
            } else {
                byte b10 = bArr[i12];
                int i14 = i9 + 3;
                byte b11 = bArr[i9 + 2];
                i9 += 4;
                int i15 = ((b10 & 63) << 12) | ((b8 & 7) << 18) | ((b11 & 63) << 6) | (bArr[i14] & 63);
                int i16 = i11 + 1;
                cArrC[i11] = (char) ((i15 >>> 10) + 55232);
                i11 += 2;
                cArrC[i16] = (char) ((i15 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD) + 56320);
            }
        }
        if (i9 <= i10) {
            return new String(cArrC, 0, i11);
        }
        throw new IllegalArgumentException("Invalid String");
    }

    public a0(byte[] bArr) {
        this(bArr, 0);
    }

    public double b() {
        return Double.longBitsToDouble(e());
    }

    public void g(int i7) {
        byte[] bArr = this.f25840a;
        int i9 = this.f25841b;
        bArr[i9] = (byte) i7;
        bArr[i9 + 1] = (byte) (i7 >> 8);
        bArr[i9 + 2] = (byte) (i7 >> 16);
        this.f25841b = i9 + 4;
        bArr[i9 + 3] = (byte) (i7 >> 24);
    }

    public void b(int i7, int i9) {
        byte[] bArr = this.f25840a;
        bArr[i7] = (byte) i9;
        bArr[i7 + 1] = (byte) (i9 >> 8);
        bArr[i7 + 2] = (byte) (i9 >> 16);
        bArr[i7 + 3] = (byte) (i9 >> 24);
    }

    public void c(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a(str);
    }

    public int c(int i7, int i9) {
        while ((i9 & (-128)) != 0) {
            this.f25840a[i7] = (byte) ((i9 & 127) | 128);
            i9 >>>= 7;
            i7++;
        }
        int i10 = i7 + 1;
        this.f25840a[i7] = (byte) i9;
        return i10;
    }

    public final void a(byte b8) {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        this.f25841b = i7 + 1;
        bArr[i7] = b8;
    }

    public void a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.f25840a, this.f25841b, length);
            this.f25841b += length;
        }
    }

    public void a(long j) {
        a(this.f25841b, j);
        this.f25841b += 8;
    }

    public void a(int i7, long j) {
        byte[] bArr = this.f25840a;
        bArr[i7] = (byte) j;
        bArr[i7 + 1] = (byte) (j >> 8);
        bArr[i7 + 2] = (byte) (j >> 16);
        bArr[i7 + 3] = (byte) (j >> 24);
        bArr[i7 + 4] = (byte) (j >> 32);
        bArr[i7 + 5] = (byte) (j >> 40);
        bArr[i7 + 6] = (byte) (j >> 48);
        bArr[i7 + 7] = (byte) (j >> 56);
    }

    public void a(short s3) {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        bArr[i7] = (byte) s3;
        this.f25841b = i7 + 2;
        bArr[i7 + 1] = (byte) (s3 >> 8);
    }

    private void a(String str) {
        byte[] bArr = this.f25840a;
        int i7 = this.f25841b;
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            int i10 = i9 + 1;
            char cCharAt = str.charAt(i9);
            if (cCharAt < 128) {
                bArr[i7] = (byte) cCharAt;
                i7++;
            } else if (cCharAt < 2048) {
                int i11 = i7 + 1;
                bArr[i7] = (byte) ((cCharAt >>> 6) | 192);
                i7 += 2;
                bArr[i11] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                i9 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i10)) - 56613888;
                bArr[i7] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i7 + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i12 = i7 + 3;
                bArr[i7 + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i7 += 4;
                bArr[i12] = (byte) ((iCharAt & 63) | 128);
            } else {
                bArr[i7] = (byte) ((cCharAt >>> '\f') | 224);
                int i13 = i7 + 2;
                bArr[i7 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i7 += 3;
                bArr[i13] = (byte) ((cCharAt & '?') | 128);
            }
            i9 = i10;
        }
        this.f25841b = i7;
    }
}
