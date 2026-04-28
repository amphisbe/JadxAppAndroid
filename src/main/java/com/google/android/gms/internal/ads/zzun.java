package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzun implements zzvs, zzsd {
    final /* synthetic */ zzup zza;
    private final Object zzb;
    private zzvr zzc;
    private zzsc zzd;

    public zzun(zzup zzupVar, Object obj) {
        Objects.requireNonNull(zzupVar);
        this.zza = zzupVar;
        this.zzc = zzupVar.zze(null);
        this.zzd = zzupVar.zzc(null);
        this.zzb = obj;
    }

    private final zzvd zzf(zzvd zzvdVar, @Nullable zzvh zzvhVar) {
        zzup zzupVar = this.zza;
        Object obj = this.zzb;
        zzupVar.zzx(obj, zzvdVar.zzc, zzvhVar);
        zzupVar.zzx(obj, zzvdVar.zzd, zzvhVar);
        return zzvdVar;
    }

    private final boolean zzg(int i7, @Nullable zzvh zzvhVar) {
        zzvh zzvhVarZzy;
        if (zzvhVar != null) {
            zzvhVarZzy = this.zza.zzy(this.zzb, zzvhVar);
            if (zzvhVarZzy == null) {
                return false;
            }
        } else {
            zzvhVarZzy = null;
        }
        zzup zzupVar = this.zza;
        zzupVar.zzw(this.zzb, 0);
        zzvr zzvrVar = this.zzc;
        int i9 = zzvrVar.zza;
        if (!Objects.equals(zzvrVar.zzb, zzvhVarZzy)) {
            this.zzc = zzupVar.zzf(0, zzvhVarZzy);
        }
        zzsc zzscVar = this.zzd;
        int i10 = zzscVar.zza;
        if (Objects.equals(zzscVar.zzb, zzvhVarZzy)) {
            return true;
        }
        this.zzd = zzupVar.zzd(0, zzvhVarZzy);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzag(int i7, @Nullable zzvh zzvhVar, zzvd zzvdVar) {
        if (zzg(0, zzvhVar)) {
            zzvr zzvrVar = this.zzc;
            zzf(zzvdVar, zzvhVar);
            zzvrVar.zzd(zzvdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzah(int i7, @Nullable zzvh zzvhVar, zzuy zzuyVar, zzvd zzvdVar) {
        if (zzg(0, zzvhVar)) {
            zzvr zzvrVar = this.zzc;
            zzf(zzvdVar, zzvhVar);
            zzvrVar.zze(zzuyVar, zzvdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzai(int i7, @Nullable zzvh zzvhVar, zzuy zzuyVar, zzvd zzvdVar) {
        if (zzg(0, zzvhVar)) {
            zzvr zzvrVar = this.zzc;
            zzf(zzvdVar, zzvhVar);
            zzvrVar.zzf(zzuyVar, zzvdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzaj(int i7, @Nullable zzvh zzvhVar, zzuy zzuyVar, zzvd zzvdVar, IOException iOException, boolean z3) {
        if (zzg(0, zzvhVar)) {
            zzvr zzvrVar = this.zzc;
            zzf(zzvdVar, zzvhVar);
            zzvrVar.zzg(zzuyVar, zzvdVar, iOException, z3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzak(int i7, @Nullable zzvh zzvhVar, zzuy zzuyVar, zzvd zzvdVar, int i9) {
        if (zzg(0, zzvhVar)) {
            zzvr zzvrVar = this.zzc;
            zzf(zzvdVar, zzvhVar);
            zzvrVar.zzh(zzuyVar, zzvdVar, i9);
        }
    }
}
