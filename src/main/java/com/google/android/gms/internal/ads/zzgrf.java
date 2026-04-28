package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgrf {
    public static byte[] zza(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        int i7 = 0;
        while (i7 < 16) {
            int i9 = i7 + 1;
            byte b8 = bArr[i7];
            byte b10 = (byte) ((b8 + b8) & 254);
            bArr2[i7] = b10;
            if (i7 < 15) {
                bArr2[i7] = (byte) (((bArr[i9] >> 7) & 1) | b10);
            }
            i7 = i9;
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }
}
