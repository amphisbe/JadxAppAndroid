package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkg {
    private final long zza;
    private final long zzb;
    private long zze;
    private long zzd = 5;
    private final Random zzf = new Random();
    private long zzc = 0;

    public zzfkg(long j, double d9, long j9, double d10) {
        this.zza = j;
        this.zzb = j9;
        zzc();
    }

    public final long zza() {
        double d9 = this.zze;
        double d10 = 0.2d * d9;
        long j = (long) (d9 + d10);
        return ((long) (d9 - d10)) + ((long) (this.zzf.nextDouble() * ((j - r0) + 1)));
    }

    public final void zzb() {
        double d9 = this.zze;
        this.zze = Math.min((long) (d9 + d9), this.zzb);
        this.zzc++;
    }

    public final void zzc() {
        this.zze = this.zza;
        this.zzc = 0L;
    }

    public final synchronized void zzd(int i7) {
        Preconditions.checkArgument(i7 > 0);
        this.zzd = i7;
    }

    public final boolean zze() {
        return this.zzc > Math.max(this.zzd, (long) ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzE)).intValue()) && this.zze >= this.zzb;
    }
}
