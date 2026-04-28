package com.google.android.gms.internal.measurement;

import g6.i;
import g6.l;

/* JADX INFO: loaded from: classes3.dex */
public final class zzow implements i {
    private static zzow zza = new zzow();
    private final i zzb = new l(new zzoy());

    public static boolean zza() {
        return ((zzoz) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoz) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzoz) zza.get()).zzc();
    }

    @Override // g6.i
    public final /* synthetic */ Object get() {
        return (zzoz) this.zzb.get();
    }
}
