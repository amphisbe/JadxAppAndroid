package com.google.android.gms.internal.ads;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzcp {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final short[] zzi;
    private short[] zzj;
    private int zzk;
    private short[] zzl;
    private int zzm;
    private short[] zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;
    private double zzw;

    public zzcp(int i7, int i9, float f5, float f10, int i10) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = f5;
        this.zzd = f10;
        this.zze = i7 / i10;
        this.zzf = i7 / 400;
        int i11 = i7 / 65;
        this.zzg = i11;
        int i12 = i11 + i11;
        this.zzh = i12;
        this.zzi = new short[i12];
        int i13 = i12 * i9;
        this.zzj = new short[i13];
        this.zzl = new short[i13];
        this.zzn = new short[i13];
    }

    private final int zzg(short[] sArr, int i7, int i9, int i10) {
        int i11 = 1;
        int i12 = 255;
        int i13 = 0;
        int i14 = 0;
        while (i9 <= i10) {
            int iAbs = 0;
            for (int i15 = 0; i15 < i9; i15++) {
                int i16 = this.zzb * i7;
                iAbs += Math.abs(sArr[i16 + i15] - sArr[(i16 + i9) + i15]);
            }
            int i17 = iAbs * i13;
            int i18 = i11 * i9;
            if (i17 < i18) {
                i11 = iAbs;
            }
            if (i17 < i18) {
                i13 = i9;
            }
            int i19 = iAbs * i12;
            int i20 = i14 * i9;
            if (i19 > i20) {
                i14 = iAbs;
            }
            if (i19 > i20) {
                i12 = i9;
            }
            i9++;
        }
        this.zzu = i11 / i13;
        this.zzv = i14 / i12;
        return i13;
    }

    private final void zzh(short[] sArr, int i7, int i9) {
        short[] sArrZzl = zzl(this.zzl, this.zzm, i9);
        this.zzl = sArrZzl;
        int i10 = this.zzm;
        int i11 = this.zzb;
        System.arraycopy(sArr, i7 * i11, sArrZzl, i10 * i11, i9 * i11);
        this.zzm += i9;
    }

    private final void zzi(short[] sArr, int i7, int i9) {
        int i10;
        for (int i11 = 0; i11 < this.zzh / i9; i11++) {
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = this.zzb;
                i10 = i14 * i9;
                if (i12 < i10) {
                    i13 += sArr[(i10 * i11) + (i14 * i7) + i12];
                    i12++;
                }
            }
            this.zzi[i11] = (short) (i13 / i10);
        }
    }

    private static void zzj(int i7, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = (i11 * i9) + i13;
            int i15 = (i12 * i9) + i13;
            int i16 = (i10 * i9) + i13;
            for (int i17 = 0; i17 < i7; i17++) {
                sArr[i16] = (short) (((sArr3[i15] * i17) + ((i7 - i17) * sArr2[i14])) / i7);
                i16 += i9;
                i14 += i9;
                i15 += i9;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzk() {
        /*
            Method dump skipped, instruction units count: 665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcp.zzk():void");
    }

    private final short[] zzl(short[] sArr, int i7, int i9) {
        int length = sArr.length;
        int i10 = this.zzb;
        int i11 = length / i10;
        return i7 + i9 <= i11 ? sArr : Arrays.copyOf(sArr, (((i11 * 3) / 2) + i9) * i10);
    }

    public final int zza() {
        zzdd.zzf(this.zzm >= 0);
        int i7 = this.zzm * this.zzb;
        return i7 + i7;
    }

    public final int zzb() {
        int i7 = this.zzk * this.zzb;
        return i7 + i7;
    }

    public final void zzc() {
        this.zzk = 0;
        this.zzm = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = 0;
        this.zzv = 0;
        this.zzw = 0.0d;
    }

    public final void zzd(ShortBuffer shortBuffer) {
        zzdd.zzf(this.zzm >= 0);
        int iRemaining = shortBuffer.remaining();
        int i7 = this.zzb;
        int iMin = Math.min(iRemaining / i7, this.zzm);
        int i9 = iMin * i7;
        shortBuffer.put(this.zzl, 0, i9);
        int i10 = this.zzm - iMin;
        this.zzm = i10;
        short[] sArr = this.zzl;
        System.arraycopy(sArr, i9, sArr, 0, i10 * i7);
    }

    public final void zze() {
        int i7 = this.zzk;
        int i9 = this.zzr;
        int i10 = this.zzm;
        float f5 = this.zzc;
        float f10 = this.zzd;
        int i11 = i10 + ((int) ((((((((double) (i7 - i9)) / ((double) (f5 / f10))) + ((double) i9)) + this.zzw) + ((double) this.zzo)) / ((double) (this.zze * f10))) + 0.5d));
        this.zzw = 0.0d;
        int i12 = this.zzh;
        int i13 = i12 + i12;
        this.zzj = zzl(this.zzj, i7, i7 + i13);
        int i14 = 0;
        while (true) {
            int i15 = this.zzb;
            if (i14 >= i13 * i15) {
                break;
            }
            this.zzj[(i15 * i7) + i14] = 0;
            i14++;
        }
        this.zzk += i13;
        zzk();
        if (this.zzm > i11) {
            this.zzm = Math.max(i11, 0);
        }
        this.zzk = 0;
        this.zzr = 0;
        this.zzo = 0;
    }

    public final void zzf(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i7 = this.zzb;
        int i9 = iRemaining / i7;
        int i10 = i9 * i7;
        short[] sArrZzl = zzl(this.zzj, this.zzk, i9);
        this.zzj = sArrZzl;
        shortBuffer.get(sArrZzl, this.zzk * i7, (i10 + i10) / 2);
        this.zzk += i9;
        zzk();
    }
}
