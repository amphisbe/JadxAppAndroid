package com.bytedance.sdk.component.utils;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private static final byte[] ZAy = ZAy("VP8X");

    private static byte[] ZAy(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static boolean ZAy(byte[] bArr, int i7) {
        try {
            boolean zZAy = ZAy(bArr, i7 + 12, ZAy);
            int i9 = i7 + 20;
            if (bArr.length <= i9) {
                return false;
            }
            boolean z3 = (bArr[i9] & 2) == 2;
            if (zZAy && z3) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean ZAy(byte[] bArr, int i7, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i7 > bArr.length) {
            return false;
        }
        for (int i9 = 0; i9 < bArr2.length; i9++) {
            if (bArr[i9 + i7] != bArr2[i9]) {
                return false;
            }
        }
        return true;
    }
}
