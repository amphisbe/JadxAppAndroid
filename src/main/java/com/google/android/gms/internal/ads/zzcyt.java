package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
final class zzcyt implements Runnable {
    private final WeakReference zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzcyv zzcyvVar = (zzcyv) this.zza.get();
        if (zzcyvVar != null) {
            zzcyvVar.zzq(new zzdbs() { // from class: com.google.android.gms.internal.ads.zzcyr
                @Override // com.google.android.gms.internal.ads.zzdbs
                public final void zza(Object obj) throws ExecutionException, InterruptedException {
                    ((zzcyp) obj).zzb();
                }
            });
        }
    }
}
