package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.Collections;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzagb extends zzagf {
    private static final int[] zzb = {AVMDLDataLoader.KeyIsIsMaxTlsVersion, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzagb(zzafb zzafbVar) {
        super(zzafbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zza(zzen zzenVar) throws zzage {
        if (this.zzc) {
            zzenVar.zzM(1);
        } else {
            int iZzm = zzenVar.zzm();
            int i7 = iZzm >> 4;
            this.zze = i7;
            if (i7 == 2) {
                int i9 = zzb[(iZzm >> 2) & 3];
                zzx zzxVar = new zzx();
                zzxVar.zzG("video/x-flv");
                zzxVar.zzah(MimeTypes.AUDIO_MPEG);
                zzxVar.zzD(1);
                zzxVar.zzai(i9);
                this.zza.zzm(zzxVar.zzan());
                this.zzd = true;
            } else if (i7 == 7 || i7 == 8) {
                zzx zzxVar2 = new zzx();
                zzxVar2.zzG("video/x-flv");
                zzxVar2.zzah(i7 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW);
                zzxVar2.zzD(1);
                zzxVar2.zzai(8000);
                this.zza.zzm(zzxVar2.zzan());
                this.zzd = true;
            } else if (i7 != 10) {
                throw new zzage(AbstractC3879d.k(i7, "Audio format not supported: "));
            }
            this.zzc = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zzb(zzen zzenVar, long j) throws zzaz {
        if (this.zze == 2) {
            int iZza = zzenVar.zza();
            zzafb zzafbVar = this.zza;
            zzafbVar.zzr(zzenVar, iZza);
            zzafbVar.zzt(j, 1, iZza, 0, null);
            return true;
        }
        int iZzm = zzenVar.zzm();
        if (iZzm != 0 || this.zzd) {
            if (this.zze == 10 && iZzm != 1) {
                return false;
            }
            int iZza2 = zzenVar.zza();
            zzafb zzafbVar2 = this.zza;
            zzafbVar2.zzr(zzenVar, iZza2);
            zzafbVar2.zzt(j, 1, iZza2, 0, null);
            return true;
        }
        int iZza3 = zzenVar.zza();
        byte[] bArr = new byte[iZza3];
        zzenVar.zzH(bArr, 0, iZza3);
        zzacp zzacpVarZza = zzacr.zza(bArr);
        zzx zzxVar = new zzx();
        zzxVar.zzG("video/x-flv");
        zzxVar.zzah(MimeTypes.AUDIO_AAC);
        zzxVar.zzE(zzacpVarZza.zzc);
        zzxVar.zzD(zzacpVarZza.zzb);
        zzxVar.zzai(zzacpVarZza.zza);
        zzxVar.zzT(Collections.singletonList(bArr));
        this.zza.zzm(zzxVar.zzan());
        this.zzd = true;
        return false;
    }
}
