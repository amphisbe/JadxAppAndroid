package com.google.android.gms.internal.measurement;

import g6.i;
import g6.l;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpt implements i {
    private static zzpt zza = new zzpt();
    private final i zzb = new l(new zzpv());

    public static boolean zza() {
        return ((zzps) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzps) zza.get()).zzb();
    }

    @Override // g6.i
    public final /* synthetic */ Object get() {
        return (zzps) this.zzb.get();
    }
}
