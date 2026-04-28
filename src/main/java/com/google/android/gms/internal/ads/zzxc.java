package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxc {
    private final Random zza;
    private final int[] zzb;
    private final int[] zzc;

    public zzxc(int i7) {
        this(0, new Random());
    }

    public final int zza() {
        int[] iArr = this.zzb;
        if (iArr.length > 0) {
            return iArr[0];
        }
        return -1;
    }

    public final int zzb() {
        int[] iArr = this.zzb;
        int length = iArr.length;
        if (length > 0) {
            return iArr[length - 1];
        }
        return -1;
    }

    public final int zzc() {
        return this.zzb.length;
    }

    public final int zzd(int i7) {
        int i9 = this.zzc[i7] + 1;
        int[] iArr = this.zzb;
        if (i9 < iArr.length) {
            return iArr[i9];
        }
        return -1;
    }

    public final int zze(int i7) {
        int i9 = this.zzc[i7] - 1;
        if (i9 >= 0) {
            return this.zzb[i9];
        }
        return -1;
    }

    public final zzxc zzf() {
        return new zzxc(0, new Random(this.zza.nextLong()));
    }

    public final zzxc zzg(int i7, int i9) {
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        int i10 = 0;
        while (i10 < i9) {
            Random random = this.zza;
            iArr[i10] = random.nextInt(this.zzb.length + 1);
            int i11 = i10 + 1;
            int iNextInt = random.nextInt(i11);
            iArr2[i10] = iArr2[iNextInt];
            iArr2[iNextInt] = i10;
            i10 = i11;
        }
        Arrays.sort(iArr);
        int[] iArr3 = this.zzb;
        int[] iArr4 = new int[iArr3.length + i9];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < iArr3.length + i9; i14++) {
            if (i12 >= i9 || i13 != iArr[i12]) {
                int i15 = i13 + 1;
                int i16 = iArr3[i13];
                iArr4[i14] = i16;
                if (i16 >= 0) {
                    iArr4[i14] = i16 + i9;
                }
                i13 = i15;
            } else {
                iArr4[i14] = iArr2[i12];
                i12++;
            }
        }
        return new zzxc(iArr4, new Random(this.zza.nextLong()));
    }

    public final zzxc zzh(int i7, int i9) {
        int[] iArr = this.zzb;
        int[] iArr2 = new int[iArr.length - i9];
        int i10 = 0;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            if (i12 < 0 || i12 >= i9) {
                int i13 = i11 - i10;
                if (i12 >= 0) {
                    i12 -= i9;
                }
                iArr2[i13] = i12;
            } else {
                i10++;
            }
        }
        return new zzxc(iArr2, new Random(this.zza.nextLong()));
    }

    private zzxc(int i7, Random random) {
        this(new int[0], random);
    }

    private zzxc(int[] iArr, Random random) {
        this.zzb = iArr;
        this.zza = random;
        this.zzc = new int[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            this.zzc[iArr[i7]] = i7;
        }
    }
}
