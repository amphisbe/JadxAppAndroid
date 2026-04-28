package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes2.dex */
final class zzefj implements zzdgn {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final j6.c zzc;
    private final zzfca zzd;
    private final zzcfg zze;
    private final zzfcw zzf;
    private final zzbki zzg;
    private final boolean zzh;
    private final zzecl zzi;
    private final zzdsj zzj;

    public zzefj(Context context, VersionInfoParcel versionInfoParcel, j6.c cVar, zzfca zzfcaVar, zzcfg zzcfgVar, zzfcw zzfcwVar, boolean z3, zzbki zzbkiVar, zzecl zzeclVar, zzdsj zzdsjVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = cVar;
        this.zzd = zzfcaVar;
        this.zze = zzcfgVar;
        this.zzf = zzfcwVar;
        this.zzg = zzbkiVar;
        this.zzh = z3;
        this.zzi = zzeclVar;
        this.zzj = zzdsjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    @Nullable
    public final zzfca zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzb(boolean z3, Context context, zzcwl zzcwlVar) {
        zzdfc zzdfcVar = (zzdfc) zzgdn.zzq(this.zzc);
        zzcfg zzcfgVar = this.zze;
        zzcfgVar.zzaq(true);
        boolean z7 = this.zzh;
        boolean zZze = z7 ? this.zzg.zze(false) : false;
        com.google.android.gms.ads.internal.zzv.zzr();
        boolean zZzJ = com.google.android.gms.ads.internal.util.zzs.zzJ(this.zza);
        boolean z10 = z7 && this.zzg.zzd();
        float fZza = z7 ? this.zzg.zza() : 0.0f;
        zzfca zzfcaVar = this.zzd;
        com.google.android.gms.ads.internal.zzl zzlVar = new com.google.android.gms.ads.internal.zzl(zZze, zZzJ, z10, fZza, -1, z3, zzfcaVar.zzO, false);
        if (zzcwlVar != null) {
            zzcwlVar.zzf();
        }
        com.google.android.gms.ads.internal.zzv.zzj();
        zzdgc zzdgcVarZzh = zzdfcVar.zzh();
        int i7 = zzfcaVar.zzQ;
        VersionInfoParcel versionInfoParcel = this.zzb;
        String str = zzfcaVar.zzB;
        zzfcf zzfcfVar = zzfcaVar.zzs;
        com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel(null, zzdgcVarZzh, null, zzcfgVar, i7, versionInfoParcel, str, zzlVar, zzfcfVar.zzb, zzfcfVar.zza, this.zzf.zzf, zzcwlVar, zzfcaVar.zzb() ? this.zzi : null, zzcfgVar.zzr()), true, this.zzj);
    }
}
