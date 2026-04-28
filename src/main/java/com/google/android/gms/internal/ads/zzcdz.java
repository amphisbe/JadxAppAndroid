package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdz implements zzkx {
    private final zzzm zza = new zzzm(true, 65536);
    private long zzb = 15000000;
    private long zzc = 30000000;
    private long zzd = 2500000;
    private long zze = 5000000;
    private int zzf;
    private boolean zzg;

    public final void zza(boolean z3) {
        this.zzf = 0;
        this.zzg = false;
        if (z3) {
            this.zza.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final long zzb(zzph zzphVar) {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zzc(zzph zzphVar) {
        zza(false);
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zzd(zzph zzphVar) {
        zza(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zze(zzph zzphVar) {
        zza(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zzf(zzkw zzkwVar, zzxk zzxkVar, zzyw[] zzywVarArr) {
        int i7;
        this.zzf = 0;
        for (zzyw zzywVar : zzywVarArr) {
            if (zzywVar != null) {
                int i9 = this.zzf;
                int i10 = zzywVar.zzc().zzc;
                if (i10 == 0) {
                    i7 = 144310272;
                } else if (i10 == 1) {
                    i7 = C.DEFAULT_VIDEO_BUFFER_SIZE;
                } else if (i10 != 2) {
                    i7 = 131072;
                    if (i10 != 3 && i10 != 5 && i10 != 6) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    i7 = 131072000;
                }
                this.zzf = i9 + i7;
            }
        }
        this.zza.zzf(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzg(zzph zzphVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzh(zzkw zzkwVar) {
        long j = zzkwVar.zzb;
        boolean z3 = true;
        char c5 = j > this.zzc ? (char) 0 : j < this.zzb ? (char) 2 : (char) 1;
        int iZza = this.zza.zza();
        int i7 = this.zzf;
        if (c5 != 2 && (c5 != 1 || !this.zzg || iZza >= i7)) {
            z3 = false;
        }
        this.zzg = z3;
        return z3;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final /* synthetic */ boolean zzi(zzbl zzblVar, zzvh zzvhVar, long j) {
        zzea.zzf("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzj(zzkw zzkwVar) {
        long j = zzkwVar.zzd ? this.zze : this.zzd;
        return j <= 0 || zzkwVar.zzb >= j;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final zzzm zzk() {
        return this.zza;
    }

    public final synchronized void zzl(int i7) {
        this.zzd = ((long) i7) * 1000;
    }

    public final synchronized void zzm(int i7) {
        this.zze = ((long) i7) * 1000;
    }

    public final synchronized void zzn(int i7) {
        this.zzc = ((long) i7) * 1000;
    }

    public final synchronized void zzo(int i7) {
        this.zzb = ((long) i7) * 1000;
    }
}
