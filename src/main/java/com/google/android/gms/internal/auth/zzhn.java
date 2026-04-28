package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
final class zzhn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhl zzb;

    static {
        if (zzhj.zzu() && zzhj.zzv()) {
            int i7 = zzds.zza;
        }
        zzb = new zzhm();
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i7, int i9) {
        int i10 = i9 - i7;
        byte b8 = bArr[i7 - 1];
        if (i10 != 0) {
            if (i10 == 1) {
                byte b10 = bArr[i7];
                if (b8 <= -12 && b10 <= -65) {
                    return b8 ^ (b10 << 8);
                }
            } else {
                if (i10 != 2) {
                    throw new AssertionError();
                }
                byte b11 = bArr[i7];
                byte b12 = bArr[i7 + 1];
                if (b8 <= -12 && b11 <= -65 && b12 <= -65) {
                    return ((b11 << 8) ^ b8) ^ (b12 << 16);
                }
            }
        } else if (b8 <= -12) {
            return b8;
        }
        return -1;
    }

    public static boolean zzb(byte[] bArr) {
        return zzb.zzb(bArr, 0, bArr.length);
    }

    public static boolean zzc(byte[] bArr, int i7, int i9) {
        return zzb.zzb(bArr, i7, i9);
    }
}
