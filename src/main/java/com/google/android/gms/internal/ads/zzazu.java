package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzazu implements Runnable {
    final /* synthetic */ zzazv zza;

    public zzazu(zzazv zzazvVar) {
        Objects.requireNonNull(zzazvVar);
        this.zza = zzazvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzazv zzazvVar = this.zza;
        synchronized (zzazvVar.zzc) {
            if (zzazvVar.zzd && zzazvVar.zze) {
                zzazvVar.zzd = false;
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("App went background");
                Iterator it = zzazvVar.zzf.iterator();
                while (it.hasNext()) {
                    try {
                        ((zzazw) it.next()).zza(false);
                    } catch (Exception e2) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("", e2);
                    }
                }
            } else {
                int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("App is still foreground");
            }
        }
    }
}
