package com.google.android.gms.internal.measurement;

import g6.i;
import g6.l;

/* JADX INFO: loaded from: classes3.dex */
public final class zzny implements i {
    private static zzny zza = new zzny();
    private final i zzb = new l(new zzoa());

    public static boolean zza() {
        return ((zzob) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzob) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzob) zza.get()).zzc();
    }

    @Override // g6.i
    public final /* synthetic */ Object get() {
        return (zzob) this.zzb.get();
    }
}
