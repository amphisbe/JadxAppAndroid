package com.google.android.gms.internal.measurement;

import g6.i;
import g6.l;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpo implements i {
    private static zzpo zza = new zzpo();
    private final i zzb = new l(new zzpq());

    public static boolean zza() {
        return ((zzpr) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpr) zza.get()).zzb();
    }

    @Override // g6.i
    public final /* synthetic */ Object get() {
        return (zzpr) this.zzb.get();
    }
}
