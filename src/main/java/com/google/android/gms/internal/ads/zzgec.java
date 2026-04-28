package com.google.android.gms.internal.ads;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzgec extends zzgdh implements zzgdx {
    private final ScheduledFuture zza;

    public zzgec(j6.c cVar, ScheduledFuture scheduledFuture) {
        super(cVar);
        this.zza = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzgdg, java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean zCancel = zzb().cancel(z3);
        if (zCancel) {
            this.zza.cancel(z3);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.zza.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.zza.getDelay(timeUnit);
    }
}
