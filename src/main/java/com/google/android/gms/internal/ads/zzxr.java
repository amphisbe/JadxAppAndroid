package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxr extends zzxt {
    public zzxr(zzbm zzbmVar, int[] iArr, int i7, zzzl zzzlVar, long j, long j9, long j10, int i9, int i10, float f5, float f10, List list, zzdj zzdjVar) {
        super(zzbmVar, iArr, 0);
        zzfyq.zzl(list);
    }

    public static /* bridge */ /* synthetic */ zzfyq zzd(zzyv[] zzyvVarArr) {
        int i7;
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                break;
            }
            zzyv zzyvVar = zzyvVarArr[i10];
            if (zzyvVar == null || zzyvVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                int i11 = zzfyq.zzd;
                zzfyn zzfynVar = new zzfyn();
                zzfynVar.zzf(new zzxp(0L, 0L));
                arrayList.add(zzfynVar);
            }
            i10++;
        }
        long[][] jArr = new long[2][];
        for (int i12 = 0; i12 < 2; i12++) {
            zzyv zzyvVar2 = zzyvVarArr[i12];
            if (zzyvVar2 == null) {
                jArr[i12] = new long[0];
            } else {
                int[] iArr2 = zzyvVar2.zzb;
                jArr[i12] = new long[iArr2.length];
                for (int i13 = 0; i13 < iArr2.length; i13++) {
                    long j = zzyvVar2.zza.zzb(iArr2[i13]).zzj;
                    long[] jArr2 = jArr[i12];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i13] = j;
                }
                Arrays.sort(jArr[i12]);
            }
        }
        int[] iArr3 = new int[2];
        long[] jArr3 = new long[2];
        for (int i14 = 0; i14 < 2; i14++) {
            long[] jArr4 = jArr[i14];
            jArr3[i14] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        zzi(arrayList, jArr3);
        zzfzb zzfzbVarZza = zzfzw.zzc(zzgab.zzc()).zzb(2).zza();
        int i15 = 0;
        for (i7 = 2; i15 < i7; i7 = 2) {
            int length = jArr[i15].length;
            if (length <= 1) {
                iArr = iArr3;
            } else {
                double[] dArr = new double[length];
                int i16 = i9;
                while (true) {
                    long[] jArr5 = jArr[i15];
                    double dLog = 0.0d;
                    if (i16 >= jArr5.length) {
                        break;
                    }
                    int[] iArr4 = iArr3;
                    long j9 = jArr5[i16];
                    if (j9 != -1) {
                        dLog = Math.log(j9);
                    }
                    dArr[i16] = dLog;
                    i16++;
                    iArr3 = iArr4;
                }
                iArr = iArr3;
                int i17 = length - 1;
                double d9 = dArr[i17] - dArr[i9];
                int i18 = i9;
                while (i18 < i17) {
                    double d10 = dArr[i18];
                    i18++;
                    zzfzbVarZza.zzq(Double.valueOf(d9 == 0.0d ? 1.0d : (((d10 + dArr[i18]) * 0.5d) - dArr[i9]) / d9), Integer.valueOf(i15));
                    i9 = 0;
                }
            }
            i15++;
            iArr3 = iArr;
            i9 = 0;
        }
        int[] iArr5 = iArr3;
        zzfyq zzfyqVarZzl = zzfyq.zzl(zzfzbVarZza.zzr());
        for (int i19 = 0; i19 < zzfyqVarZzl.size(); i19++) {
            int iIntValue = ((Integer) zzfyqVarZzl.get(i19)).intValue();
            int i20 = iArr5[iIntValue] + 1;
            iArr5[iIntValue] = i20;
            jArr3[iIntValue] = jArr[iIntValue][i20];
            zzi(arrayList, jArr3);
        }
        for (int i21 = 0; i21 < 2; i21++) {
            if (arrayList.get(i21) != null) {
                long j10 = jArr3[i21];
                jArr3[i21] = j10 + j10;
            }
        }
        zzi(arrayList, jArr3);
        zzfyn zzfynVar2 = new zzfyn();
        for (int i22 = 0; i22 < arrayList.size(); i22++) {
            zzfyn zzfynVar3 = (zzfyn) arrayList.get(i22);
            zzfynVar2.zzf(zzfynVar3 == null ? zzfyq.zzn() : zzfynVar3.zzi());
        }
        return zzfynVar2.zzi();
    }

    private static void zzi(List list, long[] jArr) {
        long j = 0;
        for (int i7 = 0; i7 < 2; i7++) {
            j += jArr[i7];
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            zzfyn zzfynVar = (zzfyn) list.get(i9);
            if (zzfynVar != null) {
                zzfynVar.zzf(new zzxp(j, jArr[i9]));
            }
        }
    }
}
