package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.HashMap;
import java.util.Iterator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzij implements zzkx {
    private final zzzm zza;
    private final long zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long zzf;
    private final HashMap zzg;
    private long zzh;

    public zzij() {
        zzzm zzzmVar = new zzzm(true, 65536);
        zzl(1000, 0, "bufferForPlaybackMs", "0");
        zzl(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        zzl(50000, 1000, "minBufferMs", "bufferForPlaybackMs");
        zzl(50000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zzl(50000, 50000, "maxBufferMs", "minBufferMs");
        zzl(0, 0, "backBufferDurationMs", "0");
        this.zza = zzzmVar;
        this.zzb = zzex.zzs(ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT);
        this.zzc = zzex.zzs(ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT);
        this.zzd = zzex.zzs(1000L);
        this.zze = zzex.zzs(2000L);
        this.zzf = zzex.zzs(0L);
        this.zzg = new HashMap();
        this.zzh = -1L;
    }

    private static void zzl(int i7, int i9, String str, String str2) {
        zzdd.zze(i7 >= i9, AbstractC3879d.n(str, " cannot be less than ", str2));
    }

    private final void zzm(zzph zzphVar) {
        if (this.zzg.remove(zzphVar) != null) {
            zzn();
        }
    }

    private final void zzn() {
        if (this.zzg.isEmpty()) {
            this.zza.zze();
        } else {
            this.zza.zzf(zza());
        }
    }

    public final int zza() {
        Iterator it = this.zzg.values().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            i7 += ((zzih) it.next()).zzb;
        }
        return i7;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final long zzb(zzph zzphVar) {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zzc(zzph zzphVar) {
        long id = Thread.currentThread().getId();
        long j = this.zzh;
        boolean z3 = true;
        if (j != -1 && j != id) {
            z3 = false;
        }
        zzdd.zzg(z3, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.zzh = id;
        HashMap map = this.zzg;
        if (!map.containsKey(zzphVar)) {
            map.put(zzphVar, new zzih(null));
        }
        zzih zzihVar = (zzih) map.get(zzphVar);
        zzihVar.getClass();
        zzihVar.zzb = C.DEFAULT_VIDEO_BUFFER_SIZE;
        zzihVar.zza = false;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zzd(zzph zzphVar) {
        zzm(zzphVar);
        if (this.zzg.isEmpty()) {
            this.zzh = -1L;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zze(zzph zzphVar) {
        zzm(zzphVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final void zzf(zzkw zzkwVar, zzxk zzxkVar, zzyw[] zzywVarArr) {
        zzih zzihVar = (zzih) this.zzg.get(zzkwVar.zza);
        zzihVar.getClass();
        int length = zzywVarArr.length;
        int i7 = 0;
        int i9 = 0;
        while (true) {
            int i10 = C.DEFAULT_VIDEO_BUFFER_SIZE;
            if (i7 >= length) {
                zzihVar.zzb = Math.max(C.DEFAULT_VIDEO_BUFFER_SIZE, i9);
                zzn();
                return;
            }
            zzyw zzywVar = zzywVarArr[i7];
            if (zzywVar != null) {
                switch (zzywVar.zzc().zzc) {
                    case -1:
                    case 1:
                        break;
                    case 0:
                        i10 = 144310272;
                        break;
                    case 2:
                        i10 = 131072000;
                        break;
                    case 3:
                    case 5:
                    default:
                        i10 = 131072;
                        break;
                    case 4:
                        i10 = 26214400;
                        break;
                }
                i9 += i10;
            }
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzg(zzph zzphVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzh(zzkw zzkwVar) {
        zzih zzihVar = (zzih) this.zzg.get(zzkwVar.zza);
        zzihVar.getClass();
        int iZza = this.zza.zza();
        int iZza2 = zza();
        long jMin = this.zzb;
        float f5 = zzkwVar.zzc;
        if (f5 > 1.0f) {
            jMin = Math.min(zzex.zzq(jMin, f5), this.zzc);
        }
        long j = zzkwVar.zzb;
        if (j < Math.max(jMin, 500000L)) {
            boolean z3 = iZza < iZza2;
            zzihVar.zza = z3;
            if (!z3 && j < 500000) {
                zzea.zzf("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= this.zzc || iZza >= iZza2) {
            zzihVar.zza = false;
        }
        return zzihVar.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzi(zzbl zzblVar, zzvh zzvhVar, long j) {
        Iterator it = this.zzg.values().iterator();
        while (it.hasNext()) {
            if (((zzih) it.next()).zza) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final boolean zzj(zzkw zzkwVar) {
        boolean z3 = zzkwVar.zzd;
        long jZzr = zzex.zzr(zzkwVar.zzb, zzkwVar.zzc);
        long jMin = z3 ? this.zze : this.zzd;
        long j = zzkwVar.zze;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        return jMin <= 0 || jZzr >= jMin || this.zza.zza() >= zza();
    }

    @Override // com.google.android.gms.internal.ads.zzkx
    public final zzzm zzk() {
        return this.zza;
    }
}
