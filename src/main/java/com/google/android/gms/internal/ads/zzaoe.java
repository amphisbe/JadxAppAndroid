package com.google.android.gms.internal.ads;

import com.ss.ttm.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaoe implements zzadf {
    private final zzeu zza;
    private final zzen zzb = new zzen();
    private final int zzc;

    public zzaoe(int i7, zzeu zzeuVar, int i9) {
        this.zzc = i7;
        this.zza = zzeuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadf
    public final zzade zza(zzadw zzadwVar, long j) throws IOException {
        int iZza;
        int iZza2;
        long jZzf = zzadwVar.zzf();
        int iMin = (int) Math.min(112800L, zzadwVar.zzd() - jZzf);
        zzen zzenVar = this.zzb;
        zzenVar.zzI(iMin);
        zzadwVar.zzh(zzenVar.zzN(), 0, iMin);
        int iZzd = zzenVar.zzd();
        long j9 = -1;
        long j10 = -9223372036854775807L;
        long j11 = -1;
        while (zzenVar.zza() >= 188 && (iZza2 = (iZza = zzaop.zza(zzenVar.zzN(), zzenVar.zzc(), iZzd)) + MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION) <= iZzd) {
            long jZzb = zzaop.zzb(zzenVar, iZza, this.zzc);
            if (jZzb != -9223372036854775807L) {
                long jZzb2 = this.zza.zzb(jZzb);
                if (jZzb2 <= j) {
                    j11 = iZza;
                    if (100000 + jZzb2 <= j) {
                        j10 = jZzb2;
                    }
                } else if (j10 == -9223372036854775807L) {
                    return zzade.zzd(jZzb2, jZzf);
                }
                return zzade.zze(jZzf + j11);
            }
            zzenVar.zzL(iZza2);
            j9 = iZza2;
        }
        return j10 != -9223372036854775807L ? zzade.zzf(j10, jZzf + j9) : zzade.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadf
    public final void zzb() {
        byte[] bArr = zzex.zzb;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
    }
}
