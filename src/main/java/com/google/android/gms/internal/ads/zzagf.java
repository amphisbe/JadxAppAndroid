package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzagf {
    protected final zzafb zza;

    public zzagf(zzafb zzafbVar) {
        this.zza = zzafbVar;
    }

    public abstract boolean zza(zzen zzenVar) throws zzaz;

    public abstract boolean zzb(zzen zzenVar, long j) throws zzaz;

    public final boolean zzf(zzen zzenVar, long j) throws zzaz {
        return zza(zzenVar) && zzb(zzenVar, j);
    }
}
