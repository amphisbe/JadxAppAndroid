package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqe implements zzhgr {
    private final zzhha zza;

    private zzeqe(zzhha zzhhaVar, zzhha zzhhaVar2) {
        this.zza = zzhhaVar2;
    }

    public static zzeqe zza(zzhha zzhhaVar, zzhha zzhhaVar2) {
        return new zzeqe(zzhhaVar, zzhhaVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfyv zzfyvVarZzn;
        zzeow zzeowVarZzc = zzeoy.zzc();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zza.zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzet)).booleanValue()) {
            zzfyvVarZzn = zzfyv.zzo(new zzeso(zzeowVarZzc, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeu)).intValue(), scheduledExecutorService));
        } else {
            zzfyvVarZzn = zzfyv.zzn();
        }
        zzhgz.zzb(zzfyvVarZzn);
        return zzfyvVarZzn;
    }
}
