package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdv {
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzgdy zzc;

    public zzfdv(Callable callable, zzgdy zzgdyVar) {
        this.zzb = callable;
        this.zzc = zzgdyVar;
    }

    @Nullable
    public final synchronized j6.c zza() {
        zzc(1);
        return (j6.c) this.zza.poll();
    }

    public final synchronized void zzb(j6.c cVar) {
        this.zza.addFirst(cVar);
    }

    public final synchronized void zzc(int i7) {
        Deque deque = this.zza;
        int size = i7 - deque.size();
        for (int i9 = 0; i9 < size; i9++) {
            deque.add(this.zzc.zzb(this.zzb));
        }
    }
}
