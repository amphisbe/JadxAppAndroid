package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbki {
    private boolean zza = false;
    private boolean zzb = false;
    private float zzc = 0.0f;
    private final AtomicBoolean zzd = new AtomicBoolean(false);

    public final synchronized float zza() {
        return this.zzc;
    }

    public final synchronized void zzb(boolean z3, float f5) {
        this.zzb = z3;
        this.zzc = f5;
    }

    public final synchronized void zzc(boolean z3) {
        this.zza = z3;
        this.zzd.set(true);
    }

    public final synchronized boolean zzd() {
        return this.zzb;
    }

    public final synchronized boolean zze(boolean z3) {
        if (!this.zzd.get()) {
            return z3;
        }
        return this.zza;
    }
}
