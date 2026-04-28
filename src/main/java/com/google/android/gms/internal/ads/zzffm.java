package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzffm implements ThreadFactory {
    private final AtomicInteger zza = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, AbstractC3879d.k(this.zza.getAndIncrement(), "AdWorker(NG) #"));
    }
}
