package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzul implements zzvf, zzve {
    public final zzvf zza;
    long zzb;

    @Nullable
    private zzve zzc;
    private zzuk[] zzd = new zzuk[0];
    private long zze = 0;

    public zzul(zzvf zzvfVar, boolean z3, long j, long j9) {
        this.zza = zzvfVar;
        this.zzb = j9;
    }

    private static long zzr(long j, long j9, long j10) {
        long jMax = Math.max(j, j9);
        return j10 != Long.MIN_VALUE ? Math.min(jMax, j10) : jMax;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zza(long j, zzmi zzmiVar) {
        if (j == 0) {
            return 0L;
        }
        long j9 = zzmiVar.zzc;
        String str = zzex.zza;
        long jMax = Math.max(0L, Math.min(j9, j));
        long j10 = zzmiVar.zzd;
        long j11 = this.zzb;
        long jMax2 = Math.max(0L, Math.min(j10, j11 == Long.MIN_VALUE ? Long.MAX_VALUE : j11 - j));
        if (jMax != j9 || jMax2 != j10) {
            zzmiVar = new zzmi(jMax, jMax2);
        }
        return this.zza.zza(j, zzmiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final long zzb() {
        long jZzb = this.zza.zzb();
        if (jZzb != Long.MIN_VALUE) {
            long j = this.zzb;
            if (j == Long.MIN_VALUE || jZzb < j) {
                return jZzb;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final long zzc() {
        long jZzc = this.zza.zzc();
        if (jZzc != Long.MIN_VALUE) {
            long j = this.zzb;
            if (j == Long.MIN_VALUE || jZzc < j) {
                return jZzc;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zzd() {
        if (zzq()) {
            long j = this.zze;
            this.zze = -9223372036854775807L;
            long jZzd = zzd();
            return jZzd != -9223372036854775807L ? jZzd : j;
        }
        long jZzd2 = this.zza.zzd();
        if (jZzd2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return zzr(jZzd2, 0L, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zze(long j) {
        this.zze = -9223372036854775807L;
        for (zzuk zzukVar : this.zzd) {
            if (zzukVar != null) {
                zzukVar.zzc();
            }
        }
        return zzr(this.zza.zze(j), 0L, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zzf(zzyw[] zzywVarArr, boolean[] zArr, zzwz[] zzwzVarArr, boolean[] zArr2, long j) {
        int length = zzwzVarArr.length;
        this.zzd = new zzuk[length];
        zzwz[] zzwzVarArr2 = new zzwz[length];
        int i7 = 0;
        while (true) {
            zzwz zzwzVar = null;
            if (i7 >= zzwzVarArr.length) {
                break;
            }
            zzuk[] zzukVarArr = this.zzd;
            zzuk zzukVar = (zzuk) zzwzVarArr[i7];
            zzukVarArr[i7] = zzukVar;
            if (zzukVar != null) {
                zzwzVar = zzukVar.zza;
            }
            zzwzVarArr2[i7] = zzwzVar;
            i7++;
        }
        long jZzf = this.zza.zzf(zzywVarArr, zArr, zzwzVarArr2, zArr2, j);
        long jZzr = zzr(jZzf, j, this.zzb);
        long j9 = -9223372036854775807L;
        if (zzq()) {
            if (jZzf < j) {
                j9 = jZzr;
                break;
            }
            if (jZzf != 0) {
                for (zzyw zzywVar : zzywVarArr) {
                    if (zzywVar != null) {
                        zzz zzzVarZzb = zzywVar.zzb();
                        if (!zzay.zzf(zzzVarZzb.zzo, zzzVarZzb.zzk)) {
                            j9 = jZzr;
                            break;
                        }
                    }
                }
            }
        }
        this.zze = j9;
        for (int i9 = 0; i9 < zzwzVarArr.length; i9++) {
            zzwz zzwzVar2 = zzwzVarArr2[i9];
            if (zzwzVar2 == null) {
                this.zzd[i9] = null;
            } else {
                zzuk[] zzukVarArr2 = this.zzd;
                zzuk zzukVar2 = zzukVarArr2[i9];
                if (zzukVar2 == null || zzukVar2.zza != zzwzVar2) {
                    zzukVarArr2[i9] = new zzuk(this, zzwzVar2);
                }
            }
            zzwzVarArr[i9] = this.zzd[i9];
        }
        return jZzr;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final zzxk zzg() {
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzh(long j, boolean z3) {
        this.zza.zzh(j, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzi() throws IOException {
        this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    public final /* bridge */ /* synthetic */ void zzj(zzxb zzxbVar) {
        zzve zzveVar = this.zzc;
        zzveVar.getClass();
        zzveVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzk(zzve zzveVar, long j) {
        this.zzc = zzveVar;
        this.zza.zzk(this, j);
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void zzl(zzvf zzvfVar) {
        zzve zzveVar = this.zzc;
        zzveVar.getClass();
        zzveVar.zzl(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final void zzm(long j) {
        this.zza.zzm(j);
    }

    public final void zzn(long j, long j9) {
        this.zzb = j9;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final boolean zzo(zzla zzlaVar) {
        return this.zza.zzo(zzlaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final boolean zzp() {
        return this.zza.zzp();
    }

    public final boolean zzq() {
        return this.zze != -9223372036854775807L;
    }
}
