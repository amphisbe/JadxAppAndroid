package com.google.android.gms.internal.ads;

import com.applovin.impl.N;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaon {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private String zze;

    public zzaon(int i7, int i9, int i10) {
        this.zza = i7 != Integer.MIN_VALUE ? N.i(i7, "/") : "";
        this.zzb = i9;
        this.zzc = i10;
        this.zzd = Integer.MIN_VALUE;
        this.zze = "";
    }

    private final void zzd() {
        if (this.zzd == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public final int zza() {
        zzd();
        return this.zzd;
    }

    public final String zzb() {
        zzd();
        return this.zze;
    }

    public final void zzc() {
        int i7 = this.zzd;
        int i9 = i7 == Integer.MIN_VALUE ? this.zzb : i7 + this.zzc;
        this.zzd = i9;
        this.zze = this.zza + i9;
    }
}
