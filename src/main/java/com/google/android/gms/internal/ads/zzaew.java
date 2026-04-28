package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaew implements zzadv {
    private final int zza;
    private final int zzb;
    private final String zzc;
    private int zzd;
    private int zze;
    private zzady zzf;
    private zzafb zzg;

    public zzaew(int i7, int i9, String str) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(zzadw zzadwVar, zzaer zzaerVar) throws IOException {
        int i7 = this.zze;
        if (i7 != 1) {
            if (i7 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        zzafb zzafbVar = this.zzg;
        zzafbVar.getClass();
        int iZzf = zzafbVar.zzf(zzadwVar, 1024, true);
        if (iZzf == -1) {
            this.zze = 2;
            this.zzg.zzt(0L, 1, this.zzd, 0, null);
            this.zzd = 0;
        } else {
            this.zzd += iZzf;
        }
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
        this.zzf = zzadyVar;
        zzafb zzafbVarZzw = zzadyVar.zzw(1024, 4);
        this.zzg = zzafbVarZzw;
        zzx zzxVar = new zzx();
        String str = this.zzc;
        zzxVar.zzG(str);
        zzxVar.zzah(str);
        zzafbVarZzw.zzm(zzxVar.zzan());
        this.zzf.zzG();
        this.zzf.zzP(new zzaex(-9223372036854775807L));
        this.zze = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        if (j == 0 || this.zze == 1) {
            this.zze = 1;
            this.zzd = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        int i7 = this.zza;
        zzdd.zzf((i7 == -1 || this.zzb == -1) ? false : true);
        int i9 = this.zzb;
        zzen zzenVar = new zzen(i9);
        ((zzadl) zzadwVar).zzm(zzenVar.zzN(), 0, i9, false);
        return zzenVar.zzq() == i7;
    }
}
