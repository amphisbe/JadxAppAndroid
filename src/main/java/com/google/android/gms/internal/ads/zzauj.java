package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzauj {
    private final byte[] zza = new byte[256];
    private int zzb;
    private int zzc;

    public zzauj(byte[] bArr) {
        for (int i7 = 0; i7 < 256; i7++) {
            this.zza[i7] = (byte) i7;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            byte[] bArr2 = this.zza;
            byte b8 = bArr2[i10];
            i9 = (i9 + b8 + bArr[i10 % bArr.length]) & 255;
            bArr2[i10] = bArr2[i9];
            bArr2[i9] = b8;
        }
        this.zzb = 0;
        this.zzc = 0;
    }

    public final void zza(byte[] bArr) {
        int i7 = this.zzb;
        int i9 = this.zzc;
        for (int i10 = 0; i10 < 256; i10++) {
            byte[] bArr2 = this.zza;
            i7 = (i7 + 1) & 255;
            byte b8 = bArr2[i7];
            i9 = (i9 + b8) & 255;
            bArr2[i7] = bArr2[i9];
            bArr2[i9] = b8;
            bArr[i10] = (byte) (bArr2[(bArr2[i7] + b8) & 255] ^ bArr[i10]);
        }
        this.zzb = i7;
        this.zzc = i9;
    }
}
