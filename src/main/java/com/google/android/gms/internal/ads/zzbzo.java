package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbzo extends com.google.android.gms.ads.internal.util.zzb {
    final /* synthetic */ zzbzs zza;

    public zzbzo(zzbzs zzbzsVar) {
        Objects.requireNonNull(zzbzsVar);
        this.zza = zzbzsVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        zzbzs zzbzsVar = this.zza;
        zzbdh zzbdhVar = new zzbdh(zzbzsVar.zze, zzbzsVar.zzf.afmaVersion);
        synchronized (zzbzsVar.zza) {
            try {
                com.google.android.gms.ads.internal.zzv.zze();
                zzbdk.zza(zzbzsVar.zzh, zzbdhVar);
            } catch (IllegalArgumentException e2) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Cannot config CSI reporter.", e2);
            }
        }
    }
}
