package com.google.android.gms.internal.ads;

import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzlw {
    private final zzlv zza;
    private final zzlu zzb;
    private final zzbl zzc;
    private int zzd;

    @Nullable
    private Object zze;
    private final Looper zzf;
    private final int zzg;
    private boolean zzh;
    private boolean zzi;

    public zzlw(zzlu zzluVar, zzlv zzlvVar, zzbl zzblVar, int i7, zzdj zzdjVar, Looper looper) {
        this.zzb = zzluVar;
        this.zza = zzlvVar;
        this.zzc = zzblVar;
        this.zzf = looper;
        this.zzg = i7;
    }

    public final int zza() {
        return this.zzd;
    }

    public final Looper zzb() {
        return this.zzf;
    }

    public final zzlv zzc() {
        return this.zza;
    }

    public final zzlw zzd() {
        zzdd.zzf(!this.zzh);
        this.zzh = true;
        this.zzb.zzp(this);
        return this;
    }

    public final zzlw zze(@Nullable Object obj) {
        zzdd.zzf(!this.zzh);
        this.zze = obj;
        return this;
    }

    public final zzlw zzf(int i7) {
        zzdd.zzf(!this.zzh);
        this.zzd = i7;
        return this;
    }

    @Nullable
    public final Object zzg() {
        return this.zze;
    }

    public final synchronized void zzh(boolean z3) {
        this.zzi = z3 | this.zzi;
        notifyAll();
    }

    public final synchronized boolean zzi() {
        return false;
    }
}
