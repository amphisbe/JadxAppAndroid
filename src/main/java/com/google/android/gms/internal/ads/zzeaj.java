package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeaj {
    private final zzbvk zza;

    public zzeaj(zzbvk zzbvkVar) {
        this.zza = zzbvkVar;
    }

    public final void zza() {
        j6.c cVarZza = this.zza.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzia)).booleanValue()) {
            zzcai.zzb(cVarZza, "persistFlags");
        } else {
            zzcai.zza(cVarZza, "persistFlags");
        }
    }
}
