package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdny {
    private final com.google.android.gms.ads.internal.zza zzb;
    private final Context zzc;
    private final zzdsj zzd;
    private final Executor zze;
    private final zzavu zzf;
    private final VersionInfoParcel zzg;
    private final zzeca zzi;
    private final zzfjy zzj;
    private final zzecl zzk;
    private final zzfda zzl;
    private j6.c zzm;
    private final zzdnl zza = new zzdnl();
    private final zzbkv zzh = new zzbkv();

    public zzdny(zzdnv zzdnvVar) {
        this.zzc = zzdnvVar.zzb;
        this.zze = zzdnvVar.zze;
        this.zzf = zzdnvVar.zzf;
        this.zzg = zzdnvVar.zzg;
        this.zzb = zzdnvVar.zza;
        this.zzi = zzdnvVar.zzd;
        this.zzj = zzdnvVar.zzh;
        this.zzd = zzdnvVar.zzc;
        this.zzk = zzdnvVar.zzi;
        this.zzl = zzdnvVar.zzj;
    }

    public static /* synthetic */ zzcfg zza(zzdny zzdnyVar, zzcfg zzcfgVar) {
        zzcfgVar.zzag("/result", zzdnyVar.zzh);
        zzcgy zzcgyVarZzN = zzcfgVar.zzN();
        com.google.android.gms.ads.internal.zzb zzbVar = new com.google.android.gms.ads.internal.zzb(zzdnyVar.zzc, null, null);
        zzeca zzecaVar = zzdnyVar.zzi;
        zzfjy zzfjyVar = zzdnyVar.zzj;
        zzdsj zzdsjVar = zzdnyVar.zzd;
        zzdnl zzdnlVar = zzdnyVar.zza;
        zzcgyVarZzN.zzX(null, zzdnlVar, zzdnlVar, zzdnlVar, zzdnlVar, false, null, zzbVar, null, null, zzecaVar, zzfjyVar, zzdsjVar, null, null, null, null, null, null);
        return zzcfgVar;
    }

    public final synchronized j6.c zzg(final String str, final JSONObject jSONObject) {
        j6.c cVar = this.zzm;
        if (cVar == null) {
            return zzgdn.zzh(null);
        }
        return zzgdn.zzn(cVar, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdnm
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return this.zza.zzh.zzb((zzcfg) obj, str, jSONObject);
            }
        }, this.zze);
    }

    public final synchronized void zzh(zzfca zzfcaVar, zzfcd zzfcdVar, zzcmq zzcmqVar) {
        j6.c cVar = this.zzm;
        if (cVar == null) {
            return;
        }
        zzgdn.zzr(cVar, new zzdns(this, zzfcaVar, zzfcdVar, zzcmqVar), this.zze);
    }

    public final synchronized void zzi() {
        j6.c cVar = this.zzm;
        if (cVar == null) {
            return;
        }
        zzgdn.zzr(cVar, new zzdno(this), this.zze);
        this.zzm = null;
    }

    public final synchronized void zzj(String str, Map map) {
        j6.c cVar = this.zzm;
        if (cVar == null) {
            return;
        }
        zzgdn.zzr(cVar, new zzdnr(this, "sendMessageToNativeJs", map), this.zze);
    }

    public final synchronized void zzk() {
        final String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzea);
        final Context context = this.zzc;
        final zzavu zzavuVar = this.zzf;
        final VersionInfoParcel versionInfoParcel = this.zzg;
        final com.google.android.gms.ads.internal.zza zzaVar = this.zzb;
        final zzecl zzeclVar = this.zzk;
        final zzfda zzfdaVar = this.zzl;
        final zzdsj zzdsjVar = this.zzd;
        j6.c cVarZzm = zzgdn.zzm(zzgdn.zzk(new zzgct() { // from class: com.google.android.gms.internal.ads.zzcfp
            @Override // com.google.android.gms.internal.ads.zzgct
            public final j6.c zza() throws zzcfs {
                com.google.android.gms.ads.internal.zzv.zzB();
                Context context2 = context;
                zzecl zzeclVar2 = zzeclVar;
                zzchd zzchdVarZza = zzchd.zza();
                zzavu zzavuVar2 = zzavuVar;
                zzfda zzfdaVar2 = zzfdaVar;
                com.google.android.gms.ads.internal.zza zzaVar2 = zzaVar;
                zzcfg zzcfgVarZza = zzcft.zza(context2, zzchdVarZza, "", false, false, zzavuVar2, null, versionInfoParcel, null, null, zzaVar2, zzbcc.zza(), null, null, zzeclVar2, zzfdaVar2, zzdsjVar);
                final zzcaj zzcajVarZza = zzcaj.zza(zzcfgVarZza);
                zzcfgVarZza.zzN().zzC(new zzcgw() { // from class: com.google.android.gms.internal.ads.zzcfq
                    @Override // com.google.android.gms.internal.ads.zzcgw
                    public final void zza(boolean z3, int i7, String str2, String str3) {
                        zzcajVarZza.zzb();
                    }
                });
                zzcfgVarZza.loadUrl(str);
                return zzcajVarZza;
            }
        }, zzcaf.zzf), new zzfve() { // from class: com.google.android.gms.internal.ads.zzdnn
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                zzcfg zzcfgVar = (zzcfg) obj;
                zzdny.zza(this.zza, zzcfgVar);
                return zzcfgVar;
            }
        }, this.zze);
        this.zzm = cVarZzm;
        zzcai.zza(cVarZzm, "NativeJavascriptExecutor.initializeEngine");
    }

    public final synchronized void zzl(String str, zzbkf zzbkfVar) {
        j6.c cVar = this.zzm;
        if (cVar == null) {
            return;
        }
        zzgdn.zzr(cVar, new zzdnp(this, str, zzbkfVar), this.zze);
    }

    public final void zzm(WeakReference weakReference, String str, zzbkf zzbkfVar) {
        zzl(str, new zzdnw(this, weakReference, str, zzbkfVar, null));
    }

    public final synchronized void zzn(String str, zzbkf zzbkfVar) {
        j6.c cVar = this.zzm;
        if (cVar == null) {
            return;
        }
        zzgdn.zzr(cVar, new zzdnq(this, str, zzbkfVar), this.zze);
    }
}
