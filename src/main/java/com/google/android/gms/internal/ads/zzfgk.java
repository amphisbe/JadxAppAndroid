package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfgk {
    public static final zzfgq zza(Callable callable, Object obj, zzfgs zzfgsVar) {
        return zzb(callable, zzfgsVar.zzb, obj, zzfgsVar);
    }

    public static final zzfgq zzb(Callable callable, zzgdy zzgdyVar, Object obj, zzfgs zzfgsVar) {
        return new zzfgq(zzfgsVar, obj, zzfgs.zza, Collections.emptyList(), zzgdyVar.zzb(callable));
    }

    public static final zzfgq zzc(j6.c cVar, Object obj, zzfgs zzfgsVar) {
        return new zzfgq(zzfgsVar, obj, zzfgs.zza, Collections.emptyList(), cVar);
    }

    public static final zzfgq zzd(final zzfgf zzfgfVar, zzgdy zzgdyVar, Object obj, zzfgs zzfgsVar) {
        return zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzfgj
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                zzfgfVar.zza();
                return null;
            }
        }, zzgdyVar, obj, zzfgsVar);
    }
}
