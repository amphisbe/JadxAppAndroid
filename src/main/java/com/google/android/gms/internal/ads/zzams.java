package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzams implements zzadv {
    private final zzamt zza = new zzamt(null, 0, "audio/ac4");
    private final zzen zzb = new zzen(16384);
    private boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(zzadw zzadwVar, zzaer zzaerVar) throws IOException {
        zzen zzenVar = this.zzb;
        int iZza = zzadwVar.zza(zzenVar.zzN(), 0, 16384);
        if (iZza == -1) {
            return -1;
        }
        zzenVar.zzL(0);
        zzenVar.zzK(iZza);
        if (!this.zzc) {
            this.zza.zzd(0L, 4);
            this.zzc = true;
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
        this.zza.zzb(zzadyVar, new zzaon(Integer.MIN_VALUE, 0, 1));
        zzadyVar.zzG();
        zzadyVar.zzP(new zzaet(-9223372036854775807L, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        this.zzc = false;
        this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        int i7;
        zzen zzenVar = new zzen(10);
        int i9 = 0;
        while (true) {
            zzadl zzadlVar = (zzadl) zzadwVar;
            zzadlVar.zzm(zzenVar.zzN(), 0, 10, false);
            zzenVar.zzL(0);
            if (zzenVar.zzo() != 4801587) {
                break;
            }
            zzenVar.zzM(3);
            int iZzl = zzenVar.zzl();
            i9 += iZzl + 10;
            zzadlVar.zzl(iZzl, false);
        }
        zzadwVar.zzj();
        zzadl zzadlVar2 = (zzadl) zzadwVar;
        zzadlVar2.zzl(i9, false);
        int i10 = 0;
        int i11 = i9;
        while (true) {
            int i12 = 7;
            zzadlVar2.zzm(zzenVar.zzN(), 0, 7, false);
            zzenVar.zzL(0);
            int iZzq = zzenVar.zzq();
            if (iZzq == 44096 || iZzq == 44097) {
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                byte[] bArrZzN = zzenVar.zzN();
                if (bArrZzN.length < 7) {
                    i7 = -1;
                } else {
                    int i13 = ((bArrZzN[2] & 255) << 8) | (bArrZzN[3] & 255);
                    if (i13 == 65535) {
                        i13 = ((bArrZzN[4] & 255) << 16) | ((bArrZzN[5] & 255) << 8) | (bArrZzN[6] & 255);
                    } else {
                        i12 = 4;
                    }
                    if (iZzq == 44097) {
                        i12 += 2;
                    }
                    i7 = i13 + i12;
                }
                if (i7 == -1) {
                    return false;
                }
                zzadlVar2.zzl(i7 - 7, false);
            } else {
                zzadwVar.zzj();
                i11++;
                if (i11 - i9 >= 8192) {
                    return false;
                }
                zzadlVar2.zzl(i11, false);
                i10 = 0;
            }
        }
    }
}
