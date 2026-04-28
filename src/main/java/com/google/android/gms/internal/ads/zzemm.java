package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemm implements zzeuc {
    private final j6.c zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzemm(j6.c cVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = cVar;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 6;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzemk
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzgdn.zzh(new zzemn((String) obj));
            }
        };
        j6.c cVar = this.zza;
        Executor executor = this.zzb;
        j6.c cVarZzn = zzgdn.zzn(cVar, zzgcuVar, executor);
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmS)).intValue() > 0) {
            cVarZzn = zzgdn.zzo(cVarZzn, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgdn.zzf(cVarZzn, Throwable.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzeml
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return ((Throwable) obj) instanceof TimeoutException ? zzgdn.zzh(new zzemn(Integer.toString(17))) : zzgdn.zzh(new zzemn(null));
            }
        }, executor);
    }
}
