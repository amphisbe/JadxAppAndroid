package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafd {
    private final byte[] zza;
    private final int zzb;
    private int zzc;
    private int zzd;

    public zzafd(byte[] bArr) {
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    public final int zza() {
        return (this.zzc * 8) + this.zzd;
    }

    public final int zzb(int i7) {
        int i9 = this.zzc;
        int i10 = 8 - this.zzd;
        int i11 = i9 + 1;
        byte[] bArr = this.zza;
        int iMin = Math.min(i7, i10);
        int i12 = ((bArr[i9] & 255) >> this.zzd) & (255 >> (8 - iMin));
        while (iMin < i7) {
            i12 |= (bArr[i11] & 255) << iMin;
            iMin += 8;
            i11++;
        }
        int i13 = i12 & ((-1) >>> (32 - i7));
        zzc(i7);
        return i13;
    }

    public final void zzc(int i7) {
        int i9;
        int i10 = i7 / 8;
        int i11 = this.zzc + i10;
        this.zzc = i11;
        int i12 = (i7 - (i10 * 8)) + this.zzd;
        this.zzd = i12;
        if (i12 > 7) {
            i11++;
            this.zzc = i11;
            i12 -= 8;
            this.zzd = i12;
        }
        boolean z3 = false;
        if (i11 >= 0 && (i11 < (i9 = this.zzb) || (i11 == i9 && i12 == 0))) {
            z3 = true;
        }
        zzdd.zzf(z3);
    }

    public final boolean zzd() {
        int i7 = (this.zza[this.zzc] & 255) >> this.zzd;
        zzc(1);
        return 1 == (i7 & 1);
    }
}
