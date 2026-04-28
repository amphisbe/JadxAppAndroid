package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgdn extends zzgdp {
    public static zzgdl zza(Iterable iterable) {
        return new zzgdl(false, zzfyq.zzk(iterable), null);
    }

    public static zzgdl zzb(Iterable iterable) {
        return new zzgdl(true, zzfyq.zzk(iterable), null);
    }

    @SafeVarargs
    public static zzgdl zzc(j6.c... cVarArr) {
        return new zzgdl(true, zzfyq.zzm(cVarArr), null);
    }

    public static j6.c zzd(Iterable iterable) {
        return new zzgcv(zzfyq.zzk(iterable), true);
    }

    public static j6.c zze(j6.c cVar, Class cls, zzfve zzfveVar, Executor executor) {
        int i7 = zzgca.zzd;
        zzgbz zzgbzVar = new zzgbz(cVar, cls, zzfveVar);
        cVar.addListener(zzgbzVar, zzgef.zzd(executor, zzgbzVar));
        return zzgbzVar;
    }

    public static j6.c zzf(j6.c cVar, Class cls, zzgcu zzgcuVar, Executor executor) {
        int i7 = zzgca.zzd;
        zzgby zzgbyVar = new zzgby(cVar, cls, zzgcuVar);
        cVar.addListener(zzgbyVar, zzgef.zzd(executor, zzgbyVar));
        return zzgbyVar;
    }

    public static j6.c zzg(Throwable th) {
        th.getClass();
        return new zzgdq(th);
    }

    public static j6.c zzh(Object obj) {
        return obj == null ? zzgdr.zza : new zzgdr(obj);
    }

    public static j6.c zzi() {
        return zzgdr.zza;
    }

    public static j6.c zzj(Callable callable, Executor executor) {
        zzgeo zzgeoVar = new zzgeo(callable);
        executor.execute(zzgeoVar);
        return zzgeoVar;
    }

    public static j6.c zzk(zzgct zzgctVar, Executor executor) {
        zzgeo zzgeoVar = new zzgeo(zzgctVar);
        executor.execute(zzgeoVar);
        return zzgeoVar;
    }

    @SafeVarargs
    public static j6.c zzl(j6.c... cVarArr) {
        return new zzgcv(zzfyq.zzm(cVarArr), false);
    }

    public static j6.c zzm(j6.c cVar, zzfve zzfveVar, Executor executor) {
        int i7 = zzgck.zzc;
        zzgcj zzgcjVar = new zzgcj(cVar, zzfveVar);
        cVar.addListener(zzgcjVar, zzgef.zzd(executor, zzgcjVar));
        return zzgcjVar;
    }

    public static j6.c zzn(j6.c cVar, zzgcu zzgcuVar, Executor executor) {
        int i7 = zzgck.zzc;
        zzgci zzgciVar = new zzgci(cVar, zzgcuVar);
        cVar.addListener(zzgciVar, zzgef.zzd(executor, zzgciVar));
        return zzgciVar;
    }

    public static j6.c zzo(j6.c cVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return cVar.isDone() ? cVar : zzgel.zzf(cVar, j, timeUnit, scheduledExecutorService);
    }

    public static Object zzp(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzgeq.zza(future);
        }
        throw new IllegalStateException(zzfwg.zzb("Future was expected to be done: %s", future));
    }

    public static Object zzq(Future future) {
        try {
            return zzgeq.zza(future);
        } catch (ExecutionException e2) {
            if (e2.getCause() instanceof Error) {
                throw new zzgdc((Error) e2.getCause());
            }
            throw new zzgep(e2.getCause());
        }
    }

    public static void zzr(j6.c cVar, zzgdj zzgdjVar, Executor executor) {
        zzgdjVar.getClass();
        cVar.addListener(new zzgdk(cVar, zzgdjVar), executor);
    }
}
