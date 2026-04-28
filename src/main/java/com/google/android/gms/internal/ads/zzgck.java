package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgck extends zzgdd implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    j6.c zza;
    Object zzb;

    public zzgck(j6.c cVar, Object obj) {
        cVar.getClass();
        this.zza = cVar;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j6.c cVar = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (cVar == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (cVar.isCancelled()) {
            zzn(cVar);
            return;
        }
        try {
            try {
                Object objZze = zze(obj, zzgdn.zzp(cVar));
                this.zzb = null;
                zzf(objZze);
            } catch (Throwable th) {
                try {
                    zzgeg.zza(th);
                    zzd(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e2) {
            zzd(e2);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e10) {
            zzd(e10.getCause());
        } catch (Exception e11) {
            zzd(e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final String zza() {
        j6.c cVar = this.zza;
        Object obj = this.zzb;
        String strZza = super.zza();
        String strG = cVar != null ? AbstractC4549a.g("inputFuture=[", cVar.toString(), "], ") : "";
        if (obj != null) {
            return AbstractC4549a.s(strG, "function=[", obj.toString(), "]");
        }
        if (strZza != null) {
            return strG.concat(strZza);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzb() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    public abstract Object zze(Object obj, Object obj2) throws Exception;

    public abstract void zzf(Object obj);
}
