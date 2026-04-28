package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzadg {
    protected final zzada zza;
    protected final zzadf zzb;

    @Nullable
    protected zzadc zzc;
    private final int zzd;

    public zzadg(zzadd zzaddVar, zzadf zzadfVar, long j, long j9, long j10, long j11, long j12, long j13, int i7) {
        this.zzb = zzadfVar;
        this.zzd = i7;
        this.zza = new zzada(zzaddVar, j, 0L, j10, j11, j12, j13);
    }

    public static final int zzf(zzadw zzadwVar, long j, zzaer zzaerVar) {
        if (j == zzadwVar.zzf()) {
            return 0;
        }
        zzaerVar.zza = j;
        return 1;
    }

    public static final boolean zzg(zzadw zzadwVar, long j) throws IOException {
        long jZzf = j - zzadwVar.zzf();
        if (jZzf < 0 || jZzf > 262144) {
            return false;
        }
        zzadwVar.zzk((int) jZzf);
        return true;
    }

    public final int zza(zzadw zzadwVar, zzaer zzaerVar) throws IOException {
        while (true) {
            zzadc zzadcVar = this.zzc;
            zzdd.zzb(zzadcVar);
            long j = zzadcVar.zzf;
            long j9 = zzadcVar.zzg;
            long j10 = zzadcVar.zzh;
            if (j9 - j <= this.zzd) {
                zzc(false, j);
                return zzf(zzadwVar, j, zzaerVar);
            }
            if (!zzg(zzadwVar, j10)) {
                return zzf(zzadwVar, j10, zzaerVar);
            }
            zzadwVar.zzj();
            zzade zzadeVarZza = this.zzb.zza(zzadwVar, zzadcVar.zzb);
            int i7 = zzadeVarZza.zzb;
            if (i7 == -3) {
                zzc(false, j10);
                return zzf(zzadwVar, j10, zzaerVar);
            }
            if (i7 == -2) {
                zzadc.zzh(zzadcVar, zzadeVarZza.zzc, zzadeVarZza.zzd);
            } else {
                if (i7 != -1) {
                    zzg(zzadwVar, zzadeVarZza.zzd);
                    zzc(true, zzadeVarZza.zzd);
                    return zzf(zzadwVar, zzadeVarZza.zzd, zzaerVar);
                }
                zzadc.zzg(zzadcVar, zzadeVarZza.zzc, zzadeVarZza.zzd);
            }
        }
    }

    public final zzaeu zzb() {
        return this.zza;
    }

    public final void zzc(boolean z3, long j) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final void zzd(long j) {
        zzadc zzadcVar = this.zzc;
        if (zzadcVar == null || zzadcVar.zza != j) {
            zzada zzadaVar = this.zza;
            this.zzc = new zzadc(j, zzadaVar.zzf(j), 0L, zzadaVar.zzc, zzadaVar.zzd, zzadaVar.zze, zzadaVar.zzf);
        }
    }

    public final boolean zze() {
        return this.zzc != null;
    }
}
