package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbzi implements Runnable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzcak zzb;

    public zzbzi(zzbzj zzbzjVar, Context context, zzcak zzcakVar) {
        this.zza = context;
        this.zzb = zzcakVar;
        Objects.requireNonNull(zzbzjVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzc(AdvertisingIdClient.getAdvertisingIdInfo(this.zza));
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e2) {
            this.zzb.zzd(e2);
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Exception while getting advertising Id info", e2);
        }
    }
}
