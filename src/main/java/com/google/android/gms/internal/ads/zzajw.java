package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzajw implements zzakc {
    private final zzakb zza;
    private final long zzb;
    private final long zzc;
    private final zzakh zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzajw(zzakh zzakhVar, long j, long j9, long j10, long j11, boolean z3) {
        zzdd.zzd(j >= 0 && j9 > j);
        this.zzd = zzakhVar;
        this.zzb = j;
        this.zzc = j9;
        if (j10 == j9 - j || z3) {
            this.zzf = j11;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzakb();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    @Override // com.google.android.gms.internal.ads.zzakc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzd(com.google.android.gms.internal.ads.zzadw r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajw.zzd(com.google.android.gms.internal.ads.zzadw):long");
    }

    @Override // com.google.android.gms.internal.ads.zzakc
    @Nullable
    public final /* bridge */ /* synthetic */ zzaeu zze() {
        zzajv zzajvVar = null;
        if (this.zzf != 0) {
            return new zzaju(this, zzajvVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzakc
    public final void zzg(long j) {
        long j9 = this.zzf - 1;
        String str = zzex.zza;
        this.zzh = Math.max(0L, Math.min(j, j9));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }
}
