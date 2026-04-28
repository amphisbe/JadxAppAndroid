package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzyp {
    public final int zza;
    public final zzbm zzb;
    public final int zzc;
    public final zzz zzd;

    public zzyp(int i7, zzbm zzbmVar, int i9) {
        this.zza = i7;
        this.zzb = zzbmVar;
        this.zzc = i9;
        this.zzd = zzbmVar.zzb(i9);
    }

    public abstract int zzb();

    public abstract boolean zzc(zzyp zzypVar);
}
