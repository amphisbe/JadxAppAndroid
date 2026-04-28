package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpq {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;

    public final zzpq zza(boolean z3) {
        this.zza = true;
        return this;
    }

    public final zzpq zzb(boolean z3) {
        this.zzb = z3;
        return this;
    }

    public final zzpq zzc(boolean z3) {
        this.zzc = z3;
        return this;
    }

    public final zzps zzd() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzps(this, null);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
