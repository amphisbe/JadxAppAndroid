package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzena {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzemz zzb;

    @Nullable
    public final zzemz zza() {
        return this.zzb;
    }

    public final void zzb(zzemz zzemzVar) {
        this.zzb = zzemzVar;
    }

    public final void zzc(boolean z3) {
        this.zza.set(true);
    }

    public final boolean zzd() {
        return this.zza.get();
    }
}
