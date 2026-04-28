package com.google.android.gms.internal.measurement;

import g6.i;
import g6.l;

/* JADX INFO: loaded from: classes3.dex */
public final class zzov implements i {
    private static zzov zza = new zzov();
    private final i zzb = new l(new zzox());

    public static boolean zza() {
        return ((zzou) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzou) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzou) zza.get()).zzc();
    }

    @Override // g6.i
    public final /* synthetic */ Object get() {
        return (zzou) this.zzb.get();
    }
}
