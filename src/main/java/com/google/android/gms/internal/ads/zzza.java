package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzza extends zzzd {
    public abstract Pair zzd(zzyz zzyzVar, int[][][] iArr, int[] iArr2, zzvh zzvhVar, zzbl zzblVar) throws zzin;

    @Override // com.google.android.gms.internal.ads.zzzd
    public final zzze zzo(zzmd[] zzmdVarArr, zzxk zzxkVar, zzvh zzvhVar, zzbl zzblVar) throws zzin {
        List[] listArr;
        boolean z3;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzbm[][] zzbmVarArr = new zzbm[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i7 = 0; i7 < 3; i7++) {
            int i9 = zzxkVar.zzb;
            zzbmVarArr[i7] = new zzbm[i9];
            iArr3[i7] = new int[i9][];
        }
        int i10 = 2;
        int[] iArr4 = new int[2];
        for (int i11 = 0; i11 < 2; i11++) {
            iArr4[i11] = zzmdVarArr[i11].zze();
        }
        int i12 = 0;
        while (i12 < zzxkVar.zzb) {
            zzbm zzbmVarZzb = zzxkVar.zzb(i12);
            int i13 = zzbmVarZzb.zzc;
            int i14 = i10;
            int i15 = 0;
            int i16 = 0;
            boolean z7 = true;
            while (i15 < i10) {
                zzmd zzmdVar = zzmdVarArr[i15];
                int iMax = 0;
                for (int i17 = 0; i17 < zzbmVarZzb.zza; i17++) {
                    iMax = Math.max(iMax, zzmdVar.zzZ(zzbmVarZzb.zzb(i17)) & 7);
                }
                boolean z10 = iArr2[i15] == 0;
                if (iMax > i16) {
                    z7 = z10;
                    i14 = i15;
                    i16 = iMax;
                } else if (iMax == i16 && i13 == 5 && !z7 && z10) {
                    i14 = i15;
                    i16 = iMax;
                    z7 = true;
                }
                i15++;
                i10 = 2;
            }
            if (i14 == i10) {
                iArr = new int[zzbmVarZzb.zza];
            } else {
                zzmd zzmdVar2 = zzmdVarArr[i14];
                int i18 = zzbmVarZzb.zza;
                int[] iArr5 = new int[i18];
                for (int i19 = 0; i19 < i18; i19++) {
                    iArr5[i19] = zzmdVar2.zzZ(zzbmVarZzb.zzb(i19));
                }
                iArr = iArr5;
            }
            int i20 = iArr2[i14];
            zzbmVarArr[i14][i20] = zzbmVarZzb;
            iArr3[i14][i20] = iArr;
            iArr2[i14] = i20 + 1;
            i12++;
            i10 = 2;
        }
        int i21 = i10;
        boolean z11 = true;
        zzxk[] zzxkVarArr = new zzxk[i21];
        String[] strArr = new String[i21];
        int[] iArr6 = new int[i21];
        int i22 = 0;
        while (i22 < i21) {
            int i23 = iArr2[i22];
            zzxkVarArr[i22] = new zzxk((zzbm[]) zzex.zzQ(zzbmVarArr[i22], i23));
            iArr3[i22] = (int[][]) zzex.zzQ(iArr3[i22], i23);
            strArr[i22] = zzmdVarArr[i22].zzV();
            iArr6[i22] = zzmdVarArr[i22].zzb();
            i22++;
            i21 = 2;
        }
        int i24 = i21;
        zzyz zzyzVar = new zzyz(strArr, iArr6, zzxkVarArr, iArr4, iArr3, new zzxk((zzbm[]) zzex.zzQ(zzbmVarArr[i24], iArr2[i24])));
        Pair pairZzd = zzd(zzyzVar, iArr3, iArr4, zzvhVar, zzblVar);
        zzzb[] zzzbVarArr = (zzzb[]) pairZzd.second;
        List[] listArr2 = new List[zzzbVarArr.length];
        for (int i25 = 0; i25 < zzzbVarArr.length; i25++) {
            zzzb zzzbVar = zzzbVarArr[i25];
            listArr2[i25] = zzzbVar != null ? zzfyq.zzo(zzzbVar) : zzfyq.zzn();
        }
        zzfyn zzfynVar = new zzfyn();
        int i26 = 0;
        for (int i27 = 2; i26 < i27; i27 = 2) {
            zzxk zzxkVarZzd = zzyzVar.zzd(i26);
            List list = listArr2[i26];
            int i28 = 0;
            while (i28 < zzxkVarZzd.zzb) {
                zzbm zzbmVarZzb2 = zzxkVarZzd.zzb(i28);
                boolean z12 = zzyzVar.zza(i26, i28, false) != 0 ? z11 : false;
                int i29 = zzbmVarZzb2.zza;
                int[] iArr7 = new int[i29];
                boolean[] zArr = new boolean[i29];
                int i30 = 0;
                while (i30 < i29) {
                    iArr7[i30] = zzyzVar.zzb(i26, i28, i30) & 7;
                    int i31 = 0;
                    while (true) {
                        if (i31 >= list.size()) {
                            listArr = listArr2;
                            z3 = false;
                            break;
                        }
                        zzzb zzzbVar2 = (zzzb) list.get(i31);
                        listArr = listArr2;
                        if (zzzbVar2.zzc().equals(zzbmVarZzb2) && zzzbVar2.zzg(i30) != -1) {
                            z3 = true;
                            break;
                        }
                        i31++;
                        listArr2 = listArr;
                    }
                    zArr[i30] = z3;
                    i30++;
                    listArr2 = listArr;
                }
                zzfynVar.zzf(new zzbs(zzbmVarZzb2, z12, iArr7, zArr));
                i28++;
                z11 = true;
            }
            i26++;
            z11 = true;
        }
        zzxk zzxkVarZze = zzyzVar.zze();
        for (int i32 = 0; i32 < zzxkVarZze.zzb; i32++) {
            zzbm zzbmVarZzb3 = zzxkVarZze.zzb(i32);
            int i33 = zzbmVarZzb3.zza;
            int[] iArr8 = new int[i33];
            Arrays.fill(iArr8, 0);
            zzfynVar.zzf(new zzbs(zzbmVarZzb3, false, iArr8, new boolean[i33]));
        }
        return new zzze((zzme[]) pairZzd.first, (zzyw[]) pairZzd.second, new zzbt(zzfynVar.zzi()), zzyzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    public final void zzp(@Nullable Object obj) {
    }
}
