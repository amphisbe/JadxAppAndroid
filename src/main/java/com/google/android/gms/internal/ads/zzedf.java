package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedf {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final zzfca zzc;

    @Nullable
    private final zzcfg zzd;
    private final zzdsj zze;

    @Nullable
    private zzflw zzf;

    public zzedf(Context context, VersionInfoParcel versionInfoParcel, zzfca zzfcaVar, @Nullable zzcfg zzcfgVar, zzdsj zzdsjVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = zzfcaVar;
        this.zzd = zzcfgVar;
        this.zze = zzdsjVar;
    }

    public final synchronized void zza(View view) {
        zzflw zzflwVar = this.zzf;
        if (zzflwVar != null) {
            com.google.android.gms.ads.internal.zzv.zzC().zzh(zzflwVar, view);
        }
    }

    public final synchronized void zzb() {
        zzcfg zzcfgVar;
        if (this.zzf == null || (zzcfgVar = this.zzd) == null) {
            return;
        }
        zzcfgVar.zzd("onSdkImpression", zzfyt.zzd());
    }

    public final synchronized void zzc() {
        zzcfg zzcfgVar;
        try {
            zzflw zzflwVar = this.zzf;
            if (zzflwVar == null || (zzcfgVar = this.zzd) == null) {
                return;
            }
            Iterator it = zzcfgVar.zzV().iterator();
            while (it.hasNext()) {
                com.google.android.gms.ads.internal.zzv.zzC().zzh(zzflwVar, (View) it.next());
            }
            zzcfgVar.zzd("onSdkLoaded", zzfyt.zzd());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean zzd() {
        return this.zzf != null;
    }

    public final synchronized boolean zze(boolean z3) {
        zzcfg zzcfgVar;
        zzfca zzfcaVar = this.zzc;
        if (zzfcaVar.zzT) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfC)).booleanValue() && (zzcfgVar = this.zzd) != null) {
                    if (this.zzf != null) {
                        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid javascript session service already started for ad.");
                        return false;
                    }
                    if (!com.google.android.gms.ads.internal.zzv.zzC().zzl(this.zza)) {
                        int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to initialize omid.");
                        return false;
                    }
                    if (zzfcaVar.zzV.zzb()) {
                        zzflw zzflwVarZze = com.google.android.gms.ads.internal.zzv.zzC().zze(this.zzb, zzcfgVar.zzG(), true);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfD)).booleanValue()) {
                            zzdsj zzdsjVar = this.zze;
                            String str = zzflwVarZze != null ? "1" : "0";
                            zzdsi zzdsiVarZza = zzdsjVar.zza();
                            zzdsiVarZza.zzb("omid_js_session_success", str);
                            zzdsiVarZza.zzj();
                        }
                        if (zzflwVarZze == null) {
                            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzj("Unable to create javascript session service.");
                            return false;
                        }
                        int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Created omid javascript session service.");
                        this.zzf = zzflwVarZze;
                        zzcfgVar.zzas(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void zzf(zzcfx zzcfxVar) {
        zzcfg zzcfgVar;
        zzflw zzflwVar = this.zzf;
        if (zzflwVar == null || (zzcfgVar = this.zzd) == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzC().zzm(zzflwVar, zzcfxVar);
        this.zzf = null;
        zzcfgVar.zzas(null);
    }
}
