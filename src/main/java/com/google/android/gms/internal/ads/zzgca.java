package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgca extends zzgdd implements Runnable {
    public static final /* synthetic */ int zzd = 0;
    j6.c zza;
    Class zzb;
    Object zzc;

    public zzgca(j6.c cVar, Class cls, Object obj) {
        cVar.getClass();
        this.zza = cVar;
        this.zzb = cls;
        this.zzc = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        j6.c cVar = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        if (((obj == null) || ((cVar == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.zza = null;
        try {
            th = cVar instanceof zzger ? ((zzger) cVar).zzi() : null;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                cause = new NullPointerException(AbstractC4549a.i("Future type ", String.valueOf(cVar.getClass()), " threw ", String.valueOf(e2.getClass()), " without a cause"));
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        Object objZzp = th == null ? zzgdn.zzp(cVar) : null;
        if (th == null) {
            zzc(objZzp);
            return;
        }
        if (!cls.isInstance(th)) {
            zzn(cVar);
            return;
        }
        try {
            Object objZze = zze(obj, th);
            this.zzb = null;
            this.zzc = null;
            zzf(objZze);
        } catch (Throwable th2) {
            try {
                zzgeg.zza(th2);
                zzd(th2);
            } finally {
                this.zzb = null;
                this.zzc = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final String zza() {
        j6.c cVar = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        String strZza = super.zza();
        String strG = cVar != null ? AbstractC4549a.g("inputFuture=[", cVar.toString(), "], ") : "";
        if (cls == null || obj == null) {
            if (strZza != null) {
                return strG.concat(strZza);
            }
            return null;
        }
        return strG + "exceptionType=[" + cls.toString() + "], fallback=[" + obj.toString() + "]";
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzb() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    public abstract Object zze(Object obj, Throwable th) throws Exception;

    public abstract void zzf(Object obj);
}
