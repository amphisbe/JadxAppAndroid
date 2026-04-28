package com.google.android.gms.internal.ads;

import com.ss.ttm.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaog {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzeu zza = new zzeu(0);
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private final zzen zzb = new zzen();

    public zzaog(int i7) {
    }

    private final int zze(zzadw zzadwVar) {
        byte[] bArr = zzex.zzb;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
        this.zzc = true;
        zzadwVar.zzj();
        return 0;
    }

    public final int zza(zzadw zzadwVar, zzaer zzaerVar, int i7) throws IOException {
        if (i7 <= 0) {
            zze(zzadwVar);
            return 0;
        }
        long j = -9223372036854775807L;
        if (!this.zze) {
            long jZzd = zzadwVar.zzd();
            int iMin = (int) Math.min(112800L, jZzd);
            long j9 = jZzd - ((long) iMin);
            if (zzadwVar.zzf() == j9) {
                zzen zzenVar = this.zzb;
                zzenVar.zzI(iMin);
                zzadwVar.zzj();
                zzadwVar.zzh(zzenVar.zzN(), 0, iMin);
                int iZzc = zzenVar.zzc();
                int iZzd = zzenVar.zzd();
                int i9 = iZzd - 188;
                while (true) {
                    if (i9 < iZzc) {
                        break;
                    }
                    byte[] bArrZzN = zzenVar.zzN();
                    int i10 = -4;
                    int i11 = 0;
                    while (true) {
                        if (i10 > 4) {
                            break;
                        }
                        int i12 = (i10 * MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION) + i9;
                        if (i12 < iZzc || i12 >= iZzd || bArrZzN[i12] != 71) {
                            i11 = 0;
                        } else {
                            i11++;
                            if (i11 == 5) {
                                long jZzb = zzaop.zzb(zzenVar, i9, i7);
                                if (jZzb != -9223372036854775807L) {
                                    j = jZzb;
                                    break;
                                }
                            }
                        }
                        i10++;
                    }
                    i9--;
                }
                this.zzg = j;
                this.zze = true;
                return 0;
            }
            zzaerVar.zza = j9;
        } else {
            if (this.zzg == -9223372036854775807L) {
                zze(zzadwVar);
                return 0;
            }
            if (this.zzd) {
                long j10 = this.zzf;
                if (j10 == -9223372036854775807L) {
                    zze(zzadwVar);
                    return 0;
                }
                zzeu zzeuVar = this.zza;
                this.zzh = zzeuVar.zzc(this.zzg) - zzeuVar.zzb(j10);
                zze(zzadwVar);
                return 0;
            }
            int iMin2 = (int) Math.min(112800L, zzadwVar.zzd());
            if (zzadwVar.zzf() == 0) {
                zzen zzenVar2 = this.zzb;
                zzenVar2.zzI(iMin2);
                zzadwVar.zzj();
                zzadwVar.zzh(zzenVar2.zzN(), 0, iMin2);
                int iZzc2 = zzenVar2.zzc();
                int iZzd2 = zzenVar2.zzd();
                while (true) {
                    if (iZzc2 >= iZzd2) {
                        break;
                    }
                    if (zzenVar2.zzN()[iZzc2] == 71) {
                        long jZzb2 = zzaop.zzb(zzenVar2, iZzc2, i7);
                        if (jZzb2 != -9223372036854775807L) {
                            j = jZzb2;
                            break;
                        }
                    }
                    iZzc2++;
                }
                this.zzf = j;
                this.zzd = true;
                return 0;
            }
            zzaerVar.zza = 0L;
        }
        return 1;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzeu zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
