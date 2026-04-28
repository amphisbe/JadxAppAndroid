package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfw {
    private byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    public zzfw(byte[] bArr, int i7, int i9) {
        this.zza = bArr;
        this.zzc = i7;
        this.zzb = i9;
        zzj();
    }

    private final int zzi() {
        int i7 = 0;
        while (!zzh()) {
            i7++;
        }
        return ((1 << i7) - 1) + (i7 > 0 ? zza(i7) : 0);
    }

    private final void zzj() {
        int i7;
        int i9 = this.zzc;
        boolean z3 = false;
        if (i9 >= 0 && (i9 < (i7 = this.zzb) || (i9 == i7 && this.zzd == 0))) {
            z3 = true;
        }
        zzdd.zzf(z3);
    }

    private final boolean zzk(int i7) {
        if (i7 < 2 || i7 >= this.zzb) {
            return false;
        }
        byte[] bArr = this.zza;
        return bArr[i7] == 3 && bArr[i7 + (-2)] == 0 && bArr[i7 + (-1)] == 0;
    }

    public final int zza(int i7) {
        int i9;
        this.zzd += i7;
        int i10 = 0;
        while (true) {
            i9 = this.zzd;
            if (i9 <= 8) {
                break;
            }
            int i11 = i9 - 8;
            this.zzd = i11;
            byte[] bArr = this.zza;
            int i12 = this.zzc;
            i10 |= (bArr[i12] & 255) << i11;
            if (true != zzk(i12 + 1)) {
                i = 1;
            }
            this.zzc = i12 + i;
        }
        byte[] bArr2 = this.zza;
        int i13 = this.zzc;
        int i14 = i10 | ((bArr2[i13] & 255) >> (8 - i9));
        int i15 = 32 - i7;
        if (i9 == 8) {
            this.zzd = 0;
            this.zzc = i13 + (true != zzk(i13 + 1) ? 1 : 2);
        }
        int i16 = ((-1) >>> i15) & i14;
        zzj();
        return i16;
    }

    public final int zzb() {
        int iZzi = zzi();
        int i7 = iZzi % 2;
        return ((iZzi + 1) / 2) * (i7 == 0 ? -1 : 1);
    }

    public final int zzc() {
        return zzi();
    }

    public final void zzd() {
        int i7 = this.zzd;
        if (i7 > 0) {
            zzf(8 - i7);
        }
    }

    public final void zze() {
        int i7 = this.zzd + 1;
        this.zzd = i7;
        if (i7 == 8) {
            this.zzd = 0;
            int i9 = this.zzc;
            this.zzc = i9 + (true == zzk(i9 + 1) ? 2 : 1);
        }
        zzj();
    }

    public final void zzf(int i7) {
        int i9 = this.zzc;
        int i10 = i7 / 8;
        int i11 = i9 + i10;
        this.zzc = i11;
        int i12 = (i7 - (i10 * 8)) + this.zzd;
        this.zzd = i12;
        if (i12 > 7) {
            this.zzc = i11 + 1;
            this.zzd = i12 - 8;
        }
        while (true) {
            i9++;
            if (i9 > this.zzc) {
                zzj();
                return;
            } else if (zzk(i9)) {
                this.zzc++;
                i9 += 2;
            }
        }
    }

    public final boolean zzg(int i7) {
        int i9 = this.zzc;
        int i10 = i7 / 8;
        int i11 = i9 + i10;
        int i12 = (this.zzd + i7) - (i10 * 8);
        if (i12 > 7) {
            i11++;
            i12 -= 8;
        }
        while (true) {
            i9++;
            if (i9 > i11 || i11 >= this.zzb) {
                break;
            }
            if (zzk(i9)) {
                i11++;
                i9 += 2;
            }
        }
        int i13 = this.zzb;
        if (i11 >= i13) {
            return i11 == i13 && i12 == 0;
        }
        return true;
    }

    public final boolean zzh() {
        int i7 = this.zza[this.zzc] & (128 >> this.zzd);
        zze();
        return i7 != 0;
    }
}
