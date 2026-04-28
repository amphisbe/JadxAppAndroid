package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzegl {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final zzcrd zzc;
    private final zzehb zzd;
    private final zzfju zze;
    private final zzgeh zzf = zzgeh.zze();
    private final AtomicBoolean zzg = new AtomicBoolean();
    private zzegm zzh;
    private zzfcn zzi;

    public zzegl(Executor executor, ScheduledExecutorService scheduledExecutorService, zzcrd zzcrdVar, zzehb zzehbVar, zzfju zzfjuVar) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = zzcrdVar;
        this.zzd = zzehbVar;
        this.zze = zzfjuVar;
    }

    private final synchronized j6.c zzd(zzfca zzfcaVar) {
        Iterator it = zzfcaVar.zza.iterator();
        while (it.hasNext()) {
            zzedm zzedmVarZza = this.zzc.zza(zzfcaVar.zzb, (String) it.next());
            if (zzedmVarZza != null && zzedmVarZza.zzb(this.zzi, zzfcaVar)) {
                return zzgdn.zzo(zzedmVarZza.zza(this.zzi, zzfcaVar), zzfcaVar.zzR, TimeUnit.MILLISECONDS, this.zzb);
            }
        }
        return zzgdn.zzg(new zzdwm(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(@Nullable zzfca zzfcaVar) {
        j6.c cVarZzd = zzd(zzfcaVar);
        this.zzd.zzf(this.zzi, zzfcaVar, cVarZzd, this.zze);
        zzgdn.zzr(cVarZzd, new zzegk(this, zzfcaVar), this.zza);
    }

    public final synchronized j6.c zzb(zzfcn zzfcnVar) {
        try {
            if (!this.zzg.getAndSet(true)) {
                List list = zzfcnVar.zzb.zza;
                if (list.isEmpty()) {
                    this.zzf.zzd(new zzehf(3, zzehi.zzc(zzfcnVar)));
                } else {
                    this.zzi = zzfcnVar;
                    zzehb zzehbVar = this.zzd;
                    this.zzh = new zzegm(zzfcnVar, zzehbVar, this.zzf);
                    zzehbVar.zzk(list);
                    zzfca zzfcaVarZza = this.zzh.zza();
                    while (zzfcaVarZza != null) {
                        zze(zzfcaVarZza);
                        zzfcaVarZza = this.zzh.zza();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzf;
    }
}
