package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzafz extends zzadg {
    public zzafz(final zzaeg zzaegVar, int i7, long j, long j9) {
        long j10;
        Objects.requireNonNull(zzaegVar);
        zzadd zzaddVar = new zzadd() { // from class: com.google.android.gms.internal.ads.zzafw
            @Override // com.google.android.gms.internal.ads.zzadd
            public final long zza(long j11) {
                return zzaegVar.zzb(j11);
            }
        };
        zzafx zzafxVar = new zzafx(zzaegVar, i7, null);
        long jZza = zzaegVar.zza();
        long j11 = zzaegVar.zzj;
        int i9 = zzaegVar.zzd;
        if (i9 > 0) {
            j10 = ((((long) i9) + ((long) zzaegVar.zzc)) / 2) + 1;
        } else {
            int i10 = zzaegVar.zza;
            long j12 = 4096;
            if (i10 == zzaegVar.zzb && i10 > 0) {
                j12 = i10;
            }
            j10 = (((j12 * ((long) zzaegVar.zzg)) * ((long) zzaegVar.zzh)) / 8) + 64;
        }
        super(zzaddVar, zzafxVar, jZza, 0L, j11, j, j9, j10, Math.max(6, zzaegVar.zzc));
    }
}
