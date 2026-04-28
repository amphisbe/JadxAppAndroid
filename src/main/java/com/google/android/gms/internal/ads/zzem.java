package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzem {
    public byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;

    public zzem(byte[] bArr, int i7) {
        this.zza = bArr;
        this.zzd = i7;
    }

    private final void zzq() {
        int i7;
        int i9 = this.zzb;
        boolean z3 = false;
        if (i9 >= 0 && (i9 < (i7 = this.zzd) || (i9 == i7 && this.zzc == 0))) {
            z3 = true;
        }
        zzdd.zzf(z3);
    }

    public final int zza() {
        return ((this.zzd - this.zzb) * 8) - this.zzc;
    }

    public final int zzb() {
        zzdd.zzf(this.zzc == 0);
        return this.zzb;
    }

    public final int zzc() {
        return (this.zzb * 8) + this.zzc;
    }

    public final int zzd(int i7) {
        int i9;
        if (i7 == 0) {
            return 0;
        }
        this.zzc += i7;
        int i10 = 0;
        while (true) {
            i9 = this.zzc;
            if (i9 <= 8) {
                break;
            }
            int i11 = i9 - 8;
            this.zzc = i11;
            byte[] bArr = this.zza;
            int i12 = this.zzb;
            this.zzb = i12 + 1;
            i10 |= (bArr[i12] & 255) << i11;
        }
        byte[] bArr2 = this.zza;
        int i13 = this.zzb;
        int i14 = i10 | ((bArr2[i13] & 255) >> (8 - i9));
        int i15 = 32 - i7;
        if (i9 == 8) {
            this.zzc = 0;
            this.zzb = i13 + 1;
        }
        int i16 = ((-1) >>> i15) & i14;
        zzq();
        return i16;
    }

    public final long zze(int i7) {
        if (i7 <= 32) {
            int iZzd = zzd(i7);
            String str = zzex.zza;
            return 4294967295L & ((long) iZzd);
        }
        int iZzd2 = zzd(i7 - 32);
        int iZzd3 = zzd(32);
        String str2 = zzex.zza;
        return (4294967295L & ((long) iZzd3)) | ((((long) iZzd2) & 4294967295L) << 32);
    }

    public final void zzf() {
        if (this.zzc == 0) {
            return;
        }
        this.zzc = 0;
        this.zzb++;
        zzq();
    }

    public final void zzg(int i7, int i9) {
        int iMin = Math.min(8 - this.zzc, 14);
        int i10 = this.zzc;
        int i11 = (8 - i10) - iMin;
        byte[] bArr = this.zza;
        int i12 = this.zzb;
        byte b8 = (byte) (((65280 >> i10) | ((1 << i11) - 1)) & bArr[i12]);
        bArr[i12] = b8;
        int i13 = 14 - iMin;
        int i14 = i7 & 16383;
        bArr[i12] = (byte) (b8 | ((i14 >>> i13) << i11));
        int i15 = i12 + 1;
        while (i13 > 8) {
            i13 -= 8;
            this.zza[i15] = (byte) (i14 >>> i13);
            i15++;
        }
        byte[] bArr2 = this.zza;
        byte b10 = (byte) (bArr2[i15] & ((1 << r0) - 1));
        bArr2[i15] = b10;
        bArr2[i15] = (byte) (((i14 & ((1 << i13) - 1)) << (8 - i13)) | b10);
        zzn(14);
        zzq();
    }

    public final void zzh(byte[] bArr, int i7, int i9) {
        int i10;
        int i11 = 0;
        while (true) {
            i10 = i9 >> 3;
            if (i11 >= i10) {
                break;
            }
            byte[] bArr2 = this.zza;
            int i12 = this.zzb;
            int i13 = i12 + 1;
            this.zzb = i13;
            byte b8 = bArr2[i12];
            int i14 = this.zzc;
            byte b10 = (byte) (b8 << i14);
            bArr[i11] = b10;
            bArr[i11] = (byte) (((bArr2[i13] & 255) >> (8 - i14)) | b10);
            i11++;
        }
        int i15 = i9 & 7;
        if (i15 == 0) {
            return;
        }
        byte b11 = (byte) (bArr[i10] & (255 >> i15));
        bArr[i10] = b11;
        int i16 = this.zzc;
        if (i16 + i15 > 8) {
            byte[] bArr3 = this.zza;
            int i17 = this.zzb;
            this.zzb = i17 + 1;
            b11 = (byte) (b11 | ((bArr3[i17] & 255) << i16));
            bArr[i10] = b11;
            i16 -= 8;
        }
        int i18 = i16 + i15;
        this.zzc = i18;
        byte[] bArr4 = this.zza;
        int i19 = this.zzb;
        bArr[i10] = (byte) (((byte) (((255 & bArr4[i19]) >> (8 - i18)) << (8 - i15))) | b11);
        if (i18 == 8) {
            this.zzc = 0;
            this.zzb = i19 + 1;
        }
        zzq();
    }

    public final void zzi(byte[] bArr, int i7, int i9) {
        zzdd.zzf(this.zzc == 0);
        System.arraycopy(this.zza, this.zzb, bArr, 0, i9);
        this.zzb += i9;
        zzq();
    }

    public final void zzj(zzen zzenVar) {
        zzk(zzenVar.zzN(), zzenVar.zzd());
        zzl(zzenVar.zzc() * 8);
    }

    public final void zzk(byte[] bArr, int i7) {
        this.zza = bArr;
        this.zzb = 0;
        this.zzc = 0;
        this.zzd = i7;
    }

    public final void zzl(int i7) {
        int i9 = i7 / 8;
        this.zzb = i9;
        this.zzc = i7 - (i9 * 8);
        zzq();
    }

    public final void zzm() {
        int i7 = this.zzc + 1;
        this.zzc = i7;
        if (i7 == 8) {
            this.zzc = 0;
            this.zzb++;
        }
        zzq();
    }

    public final void zzn(int i7) {
        int i9 = i7 / 8;
        int i10 = this.zzb + i9;
        this.zzb = i10;
        int i11 = (i7 - (i9 * 8)) + this.zzc;
        this.zzc = i11;
        if (i11 > 7) {
            this.zzb = i10 + 1;
            this.zzc = i11 - 8;
        }
        zzq();
    }

    public final void zzo(int i7) {
        zzdd.zzf(this.zzc == 0);
        this.zzb += i7;
        zzq();
    }

    public final boolean zzp() {
        int i7 = this.zza[this.zzb] & (128 >> this.zzc);
        zzm();
        return i7 != 0;
    }

    public zzem() {
        this.zza = zzex.zzb;
    }
}
