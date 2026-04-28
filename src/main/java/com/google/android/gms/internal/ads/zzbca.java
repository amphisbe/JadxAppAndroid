package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbca {
    private final InputStream zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private final boolean zze;

    private zzbca(InputStream inputStream, boolean z3, boolean z7, long j, boolean z10) {
        this.zza = inputStream;
        this.zzb = z3;
        this.zzc = z7;
        this.zzd = j;
        this.zze = z10;
    }

    public static zzbca zzb(InputStream inputStream, boolean z3, boolean z7, long j, boolean z10) {
        return new zzbca(inputStream, z3, z7, j, z10);
    }

    public final long zza() {
        return this.zzd;
    }

    public final InputStream zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzb;
    }

    public final boolean zze() {
        return this.zze;
    }

    public final boolean zzf() {
        return this.zzc;
    }
}
