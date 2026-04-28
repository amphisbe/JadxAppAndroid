package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcki implements zzhgr {
    private final zzhha zza;

    private zzcki(zzhha zzhhaVar) {
        this.zza = zzhhaVar;
    }

    public static zzcki zza(zzhha zzhhaVar) {
        return new zzcki(zzhhaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfot(((zzchl) this.zza).zza(), com.google.android.gms.ads.internal.zzv.zzv().zzb());
    }
}
