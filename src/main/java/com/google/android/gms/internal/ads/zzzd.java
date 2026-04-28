package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzzd {

    @Nullable
    private zzzc zza;

    @Nullable
    private zzzl zzb;

    @Nullable
    public zzmc zze() {
        throw null;
    }

    public void zzj() {
        this.zza = null;
        this.zzb = null;
    }

    public void zzk(zze zzeVar) {
        throw null;
    }

    public boolean zzn() {
        throw null;
    }

    public abstract zzze zzo(zzmd[] zzmdVarArr, zzxk zzxkVar, zzvh zzvhVar, zzbl zzblVar) throws zzin;

    public abstract void zzp(@Nullable Object obj);

    public final zzzl zzq() {
        zzzl zzzlVar = this.zzb;
        zzdd.zzb(zzzlVar);
        return zzzlVar;
    }

    public final void zzr(zzzc zzzcVar, zzzl zzzlVar) {
        zzdd.zzf(this.zza == null);
        this.zza = zzzcVar;
        this.zzb = zzzlVar;
    }

    public final void zzs() {
        zzzc zzzcVar = this.zza;
        if (zzzcVar != null) {
            zzzcVar.zzm();
        }
    }
}
