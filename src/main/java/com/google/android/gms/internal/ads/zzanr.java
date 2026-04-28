package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzanr {
    public byte[] zza;
    public int zzb;
    private final int zzc;
    private boolean zzd;
    private boolean zze;

    public zzanr(int i7, int i9) {
        this.zzc = i7;
        byte[] bArr = new byte[131];
        this.zza = bArr;
        bArr[2] = 1;
    }

    public final void zza(byte[] bArr, int i7, int i9) {
        if (this.zzd) {
            int i10 = i9 - i7;
            byte[] bArr2 = this.zza;
            int length = bArr2.length;
            int i11 = this.zzb + i10;
            if (length < i11) {
                this.zza = Arrays.copyOf(bArr2, i11 + i11);
            }
            System.arraycopy(bArr, i7, this.zza, this.zzb, i10);
            this.zzb += i10;
        }
    }

    public final void zzb() {
        this.zzd = false;
        this.zze = false;
    }

    public final void zzc(int i7) {
        zzdd.zzf(!this.zzd);
        boolean z3 = i7 == this.zzc;
        this.zzd = z3;
        if (z3) {
            this.zzb = 3;
            this.zze = false;
        }
    }

    public final boolean zzd(int i7) {
        if (!this.zzd) {
            return false;
        }
        this.zzb -= i7;
        this.zzd = false;
        this.zze = true;
        return true;
    }

    public final boolean zze() {
        return this.zze;
    }
}
