package com.google.android.gms.internal.ads;

import android.content.Context;
import com.applovin.impl.N;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedx implements zzedm {
    private final zzcog zza;
    private final Context zzb;
    private final zzdpj zzc;
    private final zzfcw zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbki zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjo)).booleanValue();
    private final zzecl zzi;
    private final zzdsd zzj;
    private final zzdsj zzk;

    public zzedx(zzcog zzcogVar, Context context, Executor executor, zzdpj zzdpjVar, zzfcw zzfcwVar, VersionInfoParcel versionInfoParcel, zzbki zzbkiVar, zzecl zzeclVar, zzdsd zzdsdVar, zzdsj zzdsjVar) {
        this.zzb = context;
        this.zza = zzcogVar;
        this.zze = executor;
        this.zzc = zzdpjVar;
        this.zzd = zzfcwVar;
        this.zzf = versionInfoParcel;
        this.zzg = zzbkiVar;
        this.zzi = zzeclVar;
        this.zzj = zzdsdVar;
        this.zzk = zzdsjVar;
    }

    public static /* synthetic */ j6.c zzc(zzedx zzedxVar, final zzfca zzfcaVar, zzfcn zzfcnVar, zzdpn zzdpnVar, Object obj) throws zzcfs {
        final zzedx zzedxVar2;
        zzbcv zzbcvVar = zzbde.zzct;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue()) {
            N.s(zzedxVar.zzj.zza(), zzdrr.RENDERING_WEBVIEW_CREATION_START.zza());
        }
        zzdpj zzdpjVar = zzedxVar.zzc;
        zzfcw zzfcwVar = zzedxVar.zzd;
        final zzcfg zzcfgVarZza = zzdpjVar.zza(zzfcwVar.zze, zzfcaVar, zzfcnVar.zzb.zzb);
        zzcfgVarZza.zzac(zzfcaVar.zzW);
        zzdpnVar.zza(zzedxVar.zzb, zzcfgVarZza.zzF());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue()) {
            N.s(zzedxVar.zzj.zza(), zzdrr.RENDERING_WEBVIEW_CREATION_END.zza());
        }
        zzcak zzcakVar = new zzcak();
        zzcog zzcogVar = zzedxVar.zza;
        zzcrq zzcrqVar = new zzcrq(zzfcnVar, zzfcaVar, null);
        VersionInfoParcel versionInfoParcel = zzedxVar.zzf;
        boolean z3 = zzedxVar.zzh;
        zzbki zzbkiVar = zzedxVar.zzg;
        final zzcod zzcodVarZza = zzcogVar.zza(zzcrqVar, new zzdff(new zzedz(versionInfoParcel, zzcakVar, zzfcaVar, zzcfgVarZza, zzfcwVar, z3, zzbkiVar, zzedxVar.zzi, zzedxVar.zzk), zzcfgVarZza), new zzcoe(zzfcaVar.zzaa));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue()) {
            zzedxVar2 = zzedxVar;
            N.s(zzedxVar2.zzj.zza(), zzdrr.RENDERING_AD_COMPONENT_CREATION_END.zza());
        } else {
            zzedxVar2 = zzedxVar;
        }
        zzdpi zzdpiVarZzh = zzcodVarZza.zzh();
        zzbki zzbkiVar2 = true != z3 ? null : zzbkiVar;
        zzdsd zzdsdVar = zzedxVar2.zzj;
        zzdpiVarZzh.zzi(zzcfgVarZza, false, zzbkiVar2, zzdsdVar.zza());
        zzcakVar.zzc(zzcodVarZza);
        zzcodVarZza.zzc().zzo(new zzcws() { // from class: com.google.android.gms.internal.ads.zzedv
            @Override // com.google.android.gms.internal.ads.zzcws
            public final void zzt() {
                zzcfg zzcfgVar = zzcfgVarZza;
                if (zzcfgVar.zzN() != null) {
                    zzcfgVar.zzN().zzs();
                }
            }
        }, zzcaf.zzg);
        zzfcf zzfcfVar = zzfcaVar.zzs;
        String strZzb = zzfcfVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfC)).booleanValue() && zzcodVarZza.zzi().zze(true)) {
            strZzb = zzcgr.zzb(strZzb, zzcgr.zza(zzfcaVar));
        }
        zzcodVarZza.zzh();
        return zzgdn.zzm(zzdpi.zzj(zzcfgVarZza, zzfcfVar.zzb, strZzb, zzdsdVar.zza(), zzcogVar.zzg()), new zzfve(zzedxVar2) { // from class: com.google.android.gms.internal.ads.zzedw
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj2) {
                zzcfg zzcfgVar = zzcfgVarZza;
                if (zzfcaVar.zzM) {
                    zzcfgVar.zzah();
                }
                zzcod zzcodVar = zzcodVarZza;
                zzcfgVar.zzab();
                zzcfgVar.onPause();
                return zzcodVar.zza();
            }
        }, zzedxVar2.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final j6.c zza(final zzfcn zzfcnVar, final zzfca zzfcaVar) {
        final zzdpn zzdpnVar = new zzdpn();
        j6.c cVarZzh = zzgdn.zzh(null);
        zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzedt
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzedx.zzc(this.zza, zzfcaVar, zzfcnVar, zzdpnVar, obj);
            }
        };
        Executor executor = this.zze;
        j6.c cVarZzn = zzgdn.zzn(cVarZzh, zzgcuVar, executor);
        cVarZzn.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzedu
            @Override // java.lang.Runnable
            public final void run() {
                zzdpnVar.zzb();
            }
        }, executor);
        return cVarZzn;
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final boolean zzb(zzfcn zzfcnVar, zzfca zzfcaVar) {
        zzfcf zzfcfVar = zzfcaVar.zzs;
        return (zzfcfVar == null || zzfcfVar.zza == null) ? false : true;
    }
}
