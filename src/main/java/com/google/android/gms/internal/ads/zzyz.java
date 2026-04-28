package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyz {
    private final int[] zza;
    private final zzxk[] zzb;
    private final int[] zzc;
    private final int[][][] zzd;
    private final zzxk zze;

    public zzyz(String[] strArr, int[] iArr, zzxk[] zzxkVarArr, int[] iArr2, int[][][] iArr3, zzxk zzxkVar) {
        this.zza = iArr;
        this.zzb = zzxkVarArr;
        this.zzd = iArr3;
        this.zzc = iArr2;
        this.zze = zzxkVar;
    }

    public final int zza(int i7, int i9, boolean z3) {
        zzxk[] zzxkVarArr = this.zzb;
        int i10 = zzxkVarArr[i7].zzb(i9).zza;
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            if ((this.zzd[i7][i9][i13] & 7) == 4) {
                iArr[i12] = i13;
                i12++;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
        String str = null;
        int i14 = 0;
        int iMin = 16;
        boolean z7 = false;
        while (i11 < iArrCopyOf.length) {
            String str2 = zzxkVarArr[i7].zzb(i9).zzb(iArrCopyOf[i11]).zzo;
            int i15 = i14 + 1;
            if (i14 == 0) {
                str = str2;
            } else {
                z7 |= !Objects.equals(str, str2);
            }
            iMin = Math.min(iMin, this.zzd[i7][i9][i11] & 24);
            i11++;
            i14 = i15;
        }
        return z7 ? Math.min(iMin, this.zzc[i7]) : iMin;
    }

    public final int zzb(int i7, int i9, int i10) {
        return this.zzd[i7][i9][i10];
    }

    public final int zzc(int i7) {
        return this.zza[i7];
    }

    public final zzxk zzd(int i7) {
        return this.zzb[i7];
    }

    public final zzxk zze() {
        return this.zze;
    }
}
