package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzyn extends zzyp implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    public zzyn(int i7, zzbm zzbmVar, int i9, zzyi zzyiVar, int i10, @Nullable String str, @Nullable String str2) {
        int iZzc;
        super(i7, zzbmVar, i9);
        int i11 = 0;
        this.zzf = zzmb.zza(i10, false);
        int i12 = this.zzd.zze;
        int i13 = zzyiVar.zzy;
        this.zzg = 1 == (i12 & 1);
        this.zzh = (i12 & 2) != 0;
        zzfyq zzfyqVarZzo = str2 != null ? zzfyq.zzo(str2) : zzyiVar.zzv.isEmpty() ? zzfyq.zzo("") : zzyiVar.zzv;
        int i14 = 0;
        while (true) {
            if (i14 >= zzfyqVarZzo.size()) {
                i14 = Integer.MAX_VALUE;
                iZzc = 0;
                break;
            } else {
                iZzc = zzyu.zzc(this.zzd, (String) zzfyqVarZzo.get(i14), false);
                if (iZzc > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.zzi = i14;
        this.zzj = iZzc;
        int iZzb = zzyu.zzb(this.zzd.zzf, str2 != null ? 1088 : 0);
        this.zzk = iZzb;
        this.zzm = (1088 & this.zzd.zzf) != 0;
        int iZzc2 = zzyu.zzc(this.zzd, str, zzyu.zzh(str) == null);
        this.zzl = iZzc2;
        boolean z3 = iZzc > 0 || (zzyiVar.zzv.isEmpty() && iZzb > 0) || this.zzg || (this.zzh && iZzc2 > 0);
        if (zzmb.zza(i10, zzyiVar.zzR) && z3) {
            i11 = 1;
        }
        this.zze = i11;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzyn zzynVar) {
        zzfyf zzfyfVarZzc = zzfyf.zzj().zzd(this.zzf, zzynVar.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzynVar.zzi), zzgab.zzc().zza());
        int i7 = this.zzj;
        zzfyf zzfyfVarZzb = zzfyfVarZzc.zzb(i7, zzynVar.zzj);
        int i9 = this.zzk;
        zzfyf zzfyfVarZzb2 = zzfyfVarZzb.zzb(i9, zzynVar.zzk).zzd(this.zzg, zzynVar.zzg).zzc(Boolean.valueOf(this.zzh), Boolean.valueOf(zzynVar.zzh), i7 == 0 ? zzgab.zzc() : zzgab.zzc().zza()).zzb(this.zzl, zzynVar.zzl);
        if (i9 == 0) {
            zzfyfVarZzb2 = zzfyfVarZzb2.zze(this.zzm, zzynVar.zzm);
        }
        return zzfyfVarZzb2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzypVar) {
        return false;
    }
}
