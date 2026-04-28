package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzamu implements zzadv {
    private final zzamv zza;
    private final zzen zzb;
    private final zzen zzc;
    private final zzem zzd;
    private zzady zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private boolean zzi;

    public zzamu() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(zzadw zzadwVar, zzaer zzaerVar) throws IOException {
        zzdd.zzb(this.zze);
        zzen zzenVar = this.zzb;
        int iZza = zzadwVar.zza(zzenVar.zzN(), 0, 2048);
        if (!this.zzi) {
            this.zze.zzP(new zzaet(-9223372036854775807L, 0L));
            this.zzi = true;
        }
        if (iZza == -1) {
            return -1;
        }
        zzenVar.zzL(0);
        zzenVar.zzK(iZza);
        if (!this.zzh) {
            this.zza.zzd(this.zzf, 4);
            this.zzh = true;
        }
        this.zza.zza(zzenVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ List zzd() {
        return zzfyq.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zze(zzady zzadyVar) {
        this.zze = zzadyVar;
        this.zza.zzb(zzadyVar, new zzaon(Integer.MIN_VALUE, 0, 1));
        zzadyVar.zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        this.zzh = false;
        this.zza.zze();
        this.zzf = j9;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        zzen zzenVar;
        int i7 = 0;
        while (true) {
            zzenVar = this.zzc;
            zzadl zzadlVar = (zzadl) zzadwVar;
            zzadlVar.zzm(zzenVar.zzN(), 0, 10, false);
            zzenVar.zzL(0);
            if (zzenVar.zzo() != 4801587) {
                break;
            }
            zzenVar.zzM(3);
            int iZzl = zzenVar.zzl();
            i7 += iZzl + 10;
            zzadlVar.zzl(iZzl, false);
        }
        zzadwVar.zzj();
        zzadl zzadlVar2 = (zzadl) zzadwVar;
        zzadlVar2.zzl(i7, false);
        if (this.zzg == -1) {
            this.zzg = i7;
        }
        int i9 = 0;
        int i10 = 0;
        int i11 = i7;
        do {
            zzadlVar2.zzm(zzenVar.zzN(), 0, 2, false);
            zzenVar.zzL(0);
            if (zzamv.zzf(zzenVar.zzq())) {
                i9++;
                if (i9 >= 4 && i10 > 188) {
                    return true;
                }
                zzadlVar2.zzm(zzenVar.zzN(), 0, 4, false);
                zzem zzemVar = this.zzd;
                zzemVar.zzl(14);
                int iZzd = zzemVar.zzd(13);
                if (iZzd <= 6) {
                    i11++;
                    zzadwVar.zzj();
                    zzadlVar2.zzl(i11, false);
                } else {
                    zzadlVar2.zzl(iZzd - 6, false);
                    i10 += iZzd;
                }
            } else {
                i11++;
                zzadwVar.zzj();
                zzadlVar2.zzl(i11, false);
            }
            i9 = 0;
            i10 = 0;
        } while (i11 - i7 < 8192);
        return false;
    }

    public zzamu(int i7) {
        this.zza = new zzamv(true, null, 0, MimeTypes.AUDIO_AAC);
        this.zzb = new zzen(2048);
        this.zzg = -1L;
        zzen zzenVar = new zzen(10);
        this.zzc = zzenVar;
        byte[] bArrZzN = zzenVar.zzN();
        this.zzd = new zzem(bArrZzN, bArrZzN.length);
    }
}
