package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgdl {
    private final boolean zza;
    private final zzfyq zzb;

    public /* synthetic */ zzgdl(boolean z3, zzfyq zzfyqVar, zzgdm zzgdmVar) {
        this.zza = z3;
        this.zzb = zzfyqVar;
    }

    public final j6.c zza(Callable callable, Executor executor) {
        return new zzgda(this.zzb, this.zza, executor, callable);
    }
}
