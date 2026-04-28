package com.google.android.gms.internal.measurement;

import g6.i;
import g6.l;

/* JADX INFO: loaded from: classes3.dex */
public final class zznx implements i {
    private static zznx zza = new zznx();
    private final i zzb = new l(new zznz());

    public static boolean zza() {
        return ((zznw) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznw) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zznw) zza.get()).zzc();
    }

    @Override // g6.i
    public final /* synthetic */ Object get() {
        return (zznw) this.zzb.get();
    }
}
