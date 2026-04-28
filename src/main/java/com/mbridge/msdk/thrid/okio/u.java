package com.mbridge.msdk.thrid.okio;

import java.nio.charset.Charset;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f28778a = Charset.forName("UTF-8");

    public static int a(int i7) {
        return ((i7 & 255) << 24) | (((-16777216) & i7) >>> 24) | ((16711680 & i7) >>> 8) | ((65280 & i7) << 8);
    }

    private static <T extends Throwable> void b(Throwable th) throws Throwable {
        throw th;
    }

    public static short a(short s3) {
        return (short) (((s3 & 255) << 8) | ((65280 & s3) >>> 8));
    }

    public static void a(long j, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j || j - j9 < j10) {
            StringBuilder sbR = AbstractC3879d.r(j, "size=", " offset=");
            sbR.append(j9);
            sbR.append(" byteCount=");
            sbR.append(j10);
            throw new ArrayIndexOutOfBoundsException(sbR.toString());
        }
    }

    public static void a(Throwable th) throws Throwable {
        b(th);
    }

    public static boolean a(byte[] bArr, int i7, byte[] bArr2, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i7] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }
}
