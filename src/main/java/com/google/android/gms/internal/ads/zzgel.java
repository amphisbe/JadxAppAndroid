package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzgel extends zzgdd {
    private j6.c zza;
    private ScheduledFuture zzb;

    private zzgel(j6.c cVar) {
        cVar.getClass();
        this.zza = cVar;
    }

    public static j6.c zzf(j6.c cVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzgel zzgelVar = new zzgel(cVar);
        zzgei zzgeiVar = new zzgei(zzgelVar);
        zzgelVar.zzb = scheduledExecutorService.schedule(zzgeiVar, j, timeUnit);
        cVar.addListener(zzgeiVar, zzgdb.INSTANCE);
        return zzgelVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final String zza() {
        j6.c cVar = this.zza;
        ScheduledFuture scheduledFuture = this.zzb;
        if (cVar == null) {
            return null;
        }
        String strG = AbstractC4549a.g("inputFuture=[", cVar.toString(), "]");
        if (scheduledFuture == null) {
            return strG;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strG;
        }
        return strG + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzb() {
        zzl(this.zza);
        ScheduledFuture scheduledFuture = this.zzb;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zza = null;
        this.zzb = null;
    }
}
