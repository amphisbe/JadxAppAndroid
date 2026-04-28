package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzana {
    private static final byte[] zzd = {0, 0, 1};
    public int zza;
    public int zzb;
    public byte[] zzc = new byte[128];
    private boolean zze;

    public zzana(int i7) {
    }

    public final void zza(byte[] bArr, int i7, int i9) {
        if (this.zze) {
            int i10 = i9 - i7;
            byte[] bArr2 = this.zzc;
            int length = bArr2.length;
            int i11 = this.zza + i10;
            if (length < i11) {
                this.zzc = Arrays.copyOf(bArr2, i11 + i11);
            }
            System.arraycopy(bArr, i7, this.zzc, this.zza, i10);
            this.zza += i10;
        }
    }

    public final void zzb() {
        this.zze = false;
        this.zza = 0;
        this.zzb = 0;
    }

    public final boolean zzc(int i7, int i9) {
        if (this.zze) {
            int i10 = this.zza - i9;
            this.zza = i10;
            if (this.zzb != 0 || i7 != 181) {
                this.zze = false;
                return true;
            }
            this.zzb = i10;
        } else if (i7 == 179) {
            this.zze = true;
        }
        zza(zzd, 0, 3);
        return false;
    }
}
