package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfl implements Runnable {
    final /* synthetic */ zzfm zza;

    public zzfl(zzfm zzfmVar) {
        Objects.requireNonNull(zzfmVar);
        this.zza = zzfmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfm zzfmVar = this.zza;
        if (zzfmVar.zza != null) {
            try {
                zzfmVar.zza.zze(1);
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Could not notify onAdFailedToLoad event.", e2);
            }
        }
    }
}
