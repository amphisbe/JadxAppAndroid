package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaox {
    public final int zza;
    public final long zzb;

    private zzaox(int i7, long j) {
        this.zza = i7;
        this.zzb = j;
    }

    public static zzaox zza(zzadw zzadwVar, zzen zzenVar) throws IOException {
        zzadwVar.zzh(zzenVar.zzN(), 0, 8);
        zzenVar.zzL(0);
        return new zzaox(zzenVar.zzg(), zzenVar.zzs());
    }
}
