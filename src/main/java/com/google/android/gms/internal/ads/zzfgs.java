package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfgs {
    private static final j6.c zza = zzgdn.zzh(null);
    private final zzgdy zzb;
    private final ScheduledExecutorService zzc;
    private final zzfgt zzd;

    public zzfgs(zzgdy zzgdyVar, ScheduledExecutorService scheduledExecutorService, zzfgt zzfgtVar) {
        this.zzb = zzgdyVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfgtVar;
    }

    public final zzfgi zza(Object obj, j6.c... cVarArr) {
        return new zzfgi(this, obj, Arrays.asList(cVarArr), null);
    }

    public final zzfgq zzb(Object obj, j6.c cVar) {
        return new zzfgq(this, obj, cVar, Collections.singletonList(cVar), cVar);
    }

    public abstract String zzf(Object obj);
}
