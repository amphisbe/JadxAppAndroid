package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzgei implements Runnable {
    zzgel zza;

    public zzgei(zzgel zzgelVar) {
        this.zza = zzgelVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j6.c cVar;
        zzgel zzgelVar = this.zza;
        if (zzgelVar == null || (cVar = zzgelVar.zza) == null) {
            return;
        }
        this.zza = null;
        if (cVar.isDone()) {
            zzgelVar.zzn(cVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = zzgelVar.zzb;
            zzgelVar.zzb = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    zzgelVar.zzd(new zzgej(str, null));
                    throw th;
                }
            }
            zzgelVar.zzd(new zzgej(str + ": " + cVar.toString(), null));
        } finally {
            cVar.cancel(true);
        }
    }
}
