package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes2.dex */
final class zzeot {
    public final j6.c zza;
    private final long zzb;
    private final Clock zzc;

    public zzeot(j6.c cVar, long j, Clock clock) {
        this.zza = cVar;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}
