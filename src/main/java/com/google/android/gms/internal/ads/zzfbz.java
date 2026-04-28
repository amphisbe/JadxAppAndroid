package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbz {
    private final Clock zza;
    private final zzdsj zzb;
    private final Object zzc = new Object();
    private volatile int zze = 1;
    private volatile long zzd = 0;

    public zzfbz(Clock clock, zzdsj zzdsjVar) {
        this.zza = clock;
        this.zzb = zzdsjVar;
    }

    private final void zze() {
        long jCurrentTimeMillis = this.zza.currentTimeMillis();
        synchronized (this.zzc) {
            try {
                if (this.zze == 3) {
                    if (this.zzd + ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgj)).longValue() <= jCurrentTimeMillis) {
                        this.zze = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzf(int i7, int i9) {
        zze();
        Object obj = this.zzc;
        long jCurrentTimeMillis = this.zza.currentTimeMillis();
        synchronized (obj) {
            try {
                if (this.zze != i7) {
                    return;
                }
                this.zze = i9;
                if (this.zze == 3) {
                    this.zzd = jCurrentTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza() {
        zzf(2, 3);
    }

    public final void zzb(boolean z3) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznv)).booleanValue()) {
            zzdsi zzdsiVarZza = this.zzb.zza();
            zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "mbs_state");
            zzdsiVarZza.zzb("mbs_state", true != z3 ? "0" : "1");
            zzdsiVarZza.zzj();
        }
        if (z3) {
            zzf(1, 2);
        } else {
            zzf(2, 1);
        }
    }

    public final boolean zzc() {
        boolean z3;
        synchronized (this.zzc) {
            zze();
            z3 = this.zze == 3;
        }
        return z3;
    }

    public final boolean zzd() {
        boolean z3;
        synchronized (this.zzc) {
            zze();
            z3 = this.zze == 2;
        }
        return z3;
    }
}
