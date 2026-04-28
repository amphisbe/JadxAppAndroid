package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzagj implements zzadv {
    private zzady zzb;
    private int zzc;
    private int zzd;
    private int zze;

    @Nullable
    private zzahm zzg;
    private zzadw zzh;
    private zzagm zzi;

    @Nullable
    private zzajj zzj;
    private final zzen zza = new zzen(6);
    private long zzf = -1;

    private final int zza(zzadw zzadwVar) throws IOException {
        zzen zzenVar = this.zza;
        zzenVar.zzI(2);
        ((zzadl) zzadwVar).zzm(zzenVar.zzN(), 0, 2, false);
        return zzenVar.zzq();
    }

    private final void zzg() {
        zzady zzadyVar = this.zzb;
        zzadyVar.getClass();
        zzadyVar.zzG();
        this.zzb.zzP(new zzaet(-9223372036854775807L, 0L));
        this.zzc = 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0187  */
    @Override // com.google.android.gms.internal.ads.zzadv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzb(com.google.android.gms.internal.ads.zzadw r25, com.google.android.gms.internal.ads.zzaer r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagj.zzb(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer):int");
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
        this.zzb = zzadyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzajj zzajjVar = this.zzj;
            zzajjVar.getClass();
            zzajjVar.zzf(j, j9);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        if (zza(zzadwVar) != 65496) {
            return false;
        }
        int iZza = zza(zzadwVar);
        this.zzd = iZza;
        if (iZza == 65504) {
            zzen zzenVar = this.zza;
            zzenVar.zzI(2);
            zzadl zzadlVar = (zzadl) zzadwVar;
            zzadlVar.zzm(zzenVar.zzN(), 0, 2, false);
            zzadlVar.zzl(zzenVar.zzq() - 2, false);
            iZza = zza(zzadwVar);
            this.zzd = iZza;
        }
        if (iZza == 65505) {
            zzadl zzadlVar2 = (zzadl) zzadwVar;
            zzadlVar2.zzl(2, false);
            zzen zzenVar2 = this.zza;
            zzenVar2.zzI(6);
            zzadlVar2.zzm(zzenVar2.zzN(), 0, 6, false);
            if (zzenVar2.zzu() == 1165519206 && zzenVar2.zzq() == 0) {
                return true;
            }
        }
        return false;
    }
}
