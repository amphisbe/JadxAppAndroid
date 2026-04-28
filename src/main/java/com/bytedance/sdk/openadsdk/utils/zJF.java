package com.bytedance.sdk.openadsdk.utils;

import java.security.SecureRandom;
import java.util.UUID;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class zJF {
    private static final ThreadLocal<SecureRandom> ZAy = new ThreadLocal<>();

    public static String ZAy() {
        byte[] bArr = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = ZAy;
        SecureRandom secureRandom = threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set(secureRandom);
        }
        secureRandom.nextBytes(bArr);
        byte b8 = (byte) (bArr[6] & 15);
        bArr[6] = b8;
        bArr[6] = (byte) (b8 | 64);
        byte b10 = (byte) (bArr[8] & 63);
        bArr[8] = b10;
        bArr[8] = (byte) (b10 | ByteCompanionObject.MIN_VALUE);
        long j = 0;
        long j9 = 0;
        for (int i7 = 0; i7 < 8; i7++) {
            j9 = (j9 << 8) | ((long) (bArr[i7] & 255));
        }
        for (int i9 = 8; i9 < 16; i9++) {
            j = (j << 8) | ((long) (bArr[i9] & 255));
        }
        return new UUID(j9, j).toString();
    }
}
