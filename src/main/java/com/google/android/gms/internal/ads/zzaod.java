package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaod {
    private final List zza;
    private final zzafb[] zzc;
    private final String zzb = "video/mp2t";
    private final zzfz zzd = new zzfz(new zzfy() { // from class: com.google.android.gms.internal.ads.zzaoc
        @Override // com.google.android.gms.internal.ads.zzfy
        public final void zza(long j, zzen zzenVar) {
            zzadh.zza(j, zzenVar, this.zza.zzc);
        }
    });

    public zzaod(List list, String str) {
        this.zza = list;
        this.zzc = new zzafb[list.size()];
    }

    public final void zzb() {
        this.zzd.zzd();
    }

    public final void zzc(long j, zzen zzenVar) {
        this.zzd.zzb(j, zzenVar);
    }

    public final void zzd(zzady zzadyVar, zzaon zzaonVar) {
        int i7 = 0;
        while (true) {
            zzafb[] zzafbVarArr = this.zzc;
            if (i7 >= zzafbVarArr.length) {
                return;
            }
            zzaonVar.zzc();
            zzafb zzafbVarZzw = zzadyVar.zzw(zzaonVar.zza(), 3);
            zzz zzzVar = (zzz) this.zza.get(i7);
            String str = zzzVar.zzo;
            boolean z3 = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z3 = false;
            }
            zzdd.zze(z3, "Invalid closed caption MIME type provided: ".concat(String.valueOf(str)));
            String strZzb = zzzVar.zza;
            if (strZzb == null) {
                strZzb = zzaonVar.zzb();
            }
            zzx zzxVar = new zzx();
            zzxVar.zzS(strZzb);
            zzxVar.zzG(this.zzb);
            zzxVar.zzah(str);
            zzxVar.zzaj(zzzVar.zze);
            zzxVar.zzW(zzzVar.zzd);
            zzxVar.zzB(zzzVar.zzL);
            zzxVar.zzT(zzzVar.zzr);
            zzafbVarZzw.zzm(zzxVar.zzan());
            zzafbVarArr[i7] = zzafbVarZzw;
            i7++;
        }
    }

    public final void zze() {
        this.zzd.zzd();
    }

    public final void zzf(int i7) {
        this.zzd.zze(i7);
    }
}
