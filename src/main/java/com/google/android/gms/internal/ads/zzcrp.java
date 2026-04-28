package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcrp {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final j6.c zzc;
    private volatile boolean zzd = true;

    public zzcrp(Executor executor, ScheduledExecutorService scheduledExecutorService, j6.c cVar) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = cVar;
    }

    public static /* synthetic */ j6.c zza(zzcrp zzcrpVar, zzgdj zzgdjVar, j6.c cVar, zzcra zzcraVar) {
        if (zzcraVar != null) {
            zzgdjVar.zzb(zzcraVar);
        }
        return zzgdn.zzo(cVar, ((Long) zzbfr.zza.zze()).longValue(), TimeUnit.MILLISECONDS, zzcrpVar.zzb);
    }

    public static /* bridge */ /* synthetic */ void zzc(final zzcrp zzcrpVar, List list, final zzgdj zzgdjVar) {
        if (list == null || list.isEmpty()) {
            zzcrpVar.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcrk
                @Override // java.lang.Runnable
                public final void run() {
                    zzgdjVar.zza(new zzdwm(3));
                }
            });
            return;
        }
        j6.c cVarZzh = zzgdn.zzh(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final j6.c cVar = (j6.c) it.next();
            zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcrl
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final j6.c zza(Object obj) {
                    zzgdjVar.zza((Throwable) obj);
                    return zzgdn.zzh(null);
                }
            };
            Executor executor = zzcrpVar.zza;
            cVarZzh = zzgdn.zzn(zzgdn.zzf(cVarZzh, Throwable.class, zzgcuVar, executor), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzcrm
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final j6.c zza(Object obj) {
                    return zzcrp.zza(this.zza, zzgdjVar, cVar, (zzcra) obj);
                }
            }, executor);
        }
        zzgdn.zzr(cVarZzh, new zzcro(zzcrpVar, zzgdjVar), zzcrpVar.zza);
    }

    public final void zze(zzgdj zzgdjVar) {
        zzgdn.zzr(this.zzc, new zzcrn(this, zzgdjVar), this.zza);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
