package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzov {
    final /* synthetic */ zzow zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzvh zze;
    private boolean zzf;
    private boolean zzg;

    public zzov(zzow zzowVar, String str, @Nullable int i7, zzvh zzvhVar) {
        Objects.requireNonNull(zzowVar);
        this.zza = zzowVar;
        this.zzb = str;
        this.zzc = i7;
        this.zzd = zzvhVar == null ? -1L : zzvhVar.zzd;
        if (zzvhVar == null || !zzvhVar.zzb()) {
            return;
        }
        this.zze = zzvhVar;
    }

    public final void zzg(int i7, @Nullable zzvh zzvhVar) {
        if (this.zzd == -1 && i7 == this.zzc && zzvhVar != null) {
            zzow zzowVar = this.zza;
            long j = zzvhVar.zzd;
            if (j >= zzowVar.zzl()) {
                this.zzd = j;
            }
        }
    }

    public final boolean zzj(int i7, @Nullable zzvh zzvhVar) {
        if (zzvhVar == null) {
            return i7 == this.zzc;
        }
        zzvh zzvhVar2 = this.zze;
        return zzvhVar2 == null ? !zzvhVar.zzb() && zzvhVar.zzd == this.zzd : zzvhVar.zzd == zzvhVar2.zzd && zzvhVar.zzb == zzvhVar2.zzb && zzvhVar.zzc == zzvhVar2.zzc;
    }

    public final boolean zzk(zzmp zzmpVar) {
        zzvh zzvhVar = zzmpVar.zzd;
        if (zzvhVar == null) {
            return this.zzc != zzmpVar.zzc;
        }
        long j = this.zzd;
        if (j == -1) {
            return false;
        }
        long j9 = zzvhVar.zzd;
        if (j9 > j) {
            return true;
        }
        if (this.zze == null) {
            return false;
        }
        zzbl zzblVar = zzmpVar.zzb;
        int iZza = zzblVar.zza(zzvhVar.zza);
        int iZza2 = zzblVar.zza(this.zze.zza);
        zzvh zzvhVar2 = this.zze;
        if (j9 < zzvhVar2.zzd || iZza < iZza2) {
            return false;
        }
        if (iZza > iZza2) {
            return true;
        }
        if (!zzvhVar.zzb()) {
            int i7 = zzvhVar.zze;
            return i7 == -1 || i7 > zzvhVar2.zzb;
        }
        int i9 = zzvhVar.zzb;
        int i10 = zzvhVar.zzc;
        int i11 = zzvhVar2.zzb;
        if (i9 <= i11) {
            return i9 == i11 && i10 > zzvhVar2.zzc;
        }
        return true;
    }

    public final boolean zzl(zzbl zzblVar, zzbl zzblVar2) {
        int i7 = this.zzc;
        if (i7 < zzblVar.zzc()) {
            zzow zzowVar = this.zza;
            zzblVar.zze(i7, zzowVar.zzc, 0L);
            for (int i9 = zzowVar.zzc.zzn; i9 <= zzowVar.zzc.zzo; i9++) {
                int iZza = zzblVar2.zza(zzblVar.zzf(i9));
                if (iZza != -1) {
                    i7 = zzblVar2.zzd(iZza, zzowVar.zzd, false).zzc;
                    break;
                }
            }
            i7 = -1;
        } else if (i7 >= zzblVar2.zzc()) {
            i7 = -1;
        }
        this.zzc = i7;
        if (i7 == -1) {
            return false;
        }
        zzvh zzvhVar = this.zze;
        return zzvhVar == null || zzblVar2.zza(zzvhVar.zza) != -1;
    }
}
