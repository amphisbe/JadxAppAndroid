package com.bykv.vk.openvk.preload.geckox.utils;

import com.applovin.impl.N;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.InputStream;
import java.security.MessageDigest;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static char[] f17108a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void a(InputStream inputStream, String str) throws Exception {
        if (str == null) {
            throw new RuntimeException("md5 check failed: md5 == null");
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            try {
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i7 = inputStream.read(bArr, 0, 4096);
                        if (i7 == -1) {
                            break;
                        } else {
                            messageDigest.update(bArr, 0, i7);
                        }
                    }
                    try {
                        byte[] bArrDigest = messageDigest.digest();
                        String strA = a(bArrDigest, bArrDigest.length);
                        if (!str.equals(strA)) {
                            throw new RuntimeException(AbstractC4549a.h("md5 check failed file: local md5:", strA, " expect md5:", str));
                        }
                    } catch (Exception e2) {
                        throw new RuntimeException(N.l(e2, new StringBuilder("md5 check failed:")), e2);
                    }
                } finally {
                    CloseableUtils.close(inputStream);
                }
            } catch (Exception e10) {
                throw new RuntimeException("md5 check failed:" + e10.getMessage(), e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException(N.l(e11, new StringBuilder("md5 check failed:")), e11);
        }
    }

    private static String a(byte[] bArr, int i7) {
        if (bArr != null) {
            if (i7 <= bArr.length) {
                int i9 = i7 << 1;
                char[] cArr = new char[i9];
                int i10 = 0;
                for (int i11 = 0; i11 < i7; i11++) {
                    byte b8 = bArr[i11];
                    int i12 = i10 + 1;
                    char[] cArr2 = f17108a;
                    cArr[i10] = cArr2[(b8 & 255) >> 4];
                    i10 += 2;
                    cArr[i12] = cArr2[b8 & 15];
                }
                return new String(cArr, 0, i9);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }
}
