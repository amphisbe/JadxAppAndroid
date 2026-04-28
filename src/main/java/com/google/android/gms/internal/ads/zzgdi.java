package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgdi extends zzgdg implements j6.c {
    @Override // j6.c
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzgdg
    public /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    public abstract j6.c zzc();
}
