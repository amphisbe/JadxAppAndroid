package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzbyn implements ThreadFactory {
    private final AtomicInteger zza;

    public zzbyn(zzbyo zzbyoVar) {
        Objects.requireNonNull(zzbyoVar);
        this.zza = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(@NonNull Runnable runnable) {
        return new Thread(runnable, AbstractC3879d.k(this.zza.getAndIncrement(), "AdWorker(SCION_TASK_EXECUTOR) #"));
    }
}
