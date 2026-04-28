package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgcb;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzged extends zzgcb.zzf implements Runnable {
    private final Runnable zza;

    public zzged(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzd(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final String zza() {
        return AbstractC4549a.g("task=[", this.zza.toString(), "]");
    }
}
