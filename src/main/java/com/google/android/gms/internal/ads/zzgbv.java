package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbv {
    private static final byte[] zza;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i7 = 0; i7 < 10; i7++) {
            bArr[i7 + 48] = (byte) i7;
        }
        for (int i9 = 0; i9 < 26; i9++) {
            byte b8 = (byte) (i9 + 10);
            bArr[i9 + 65] = b8;
            bArr[i9 + 97] = b8;
        }
        zza = bArr;
    }

    public static int zza(char c5) {
        if (c5 < 128) {
            return zza[c5];
        }
        return -1;
    }
}
