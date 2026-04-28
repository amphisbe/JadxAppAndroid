package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class ZAy {
    private static final String ZAy = JXf();
    private static final String ed = uLe.pc().JXf();

    private static String JXf() {
        char[] cArr = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] cArr2 = new char[24];
        for (int i7 = 23; i7 >= 0; i7--) {
            cArr2[23 - i7] = (char) (cArr[i7] ^ 255);
        }
        return new String(cArr2);
    }

    public static String ZAy() {
        return new String(Base64.decode(ZAy, 0)).substring(2);
    }

    public static String ed() {
        return new String(Base64.decode(ed, 0)).substring(2);
    }
}
