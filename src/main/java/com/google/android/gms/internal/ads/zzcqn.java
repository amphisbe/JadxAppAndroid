package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcqn implements zzcxm, zzcws {
    private final Context zza;

    @Nullable
    private final zzcfg zzb;
    private final zzfca zzc;
    private final VersionInfoParcel zzd;

    @Nullable
    private zzedh zze;
    private boolean zzf;
    private final zzedf zzg;

    public zzcqn(Context context, @Nullable zzcfg zzcfgVar, zzfca zzfcaVar, VersionInfoParcel versionInfoParcel, zzedf zzedfVar) {
        this.zza = context;
        this.zzb = zzcfgVar;
        this.zzc = zzfcaVar;
        this.zzd = versionInfoParcel;
        this.zzg = zzedfVar;
    }

    private final synchronized void zza() {
        zzcfg zzcfgVar;
        zzede zzedeVar;
        zzedd zzeddVar;
        try {
            zzfca zzfcaVar = this.zzc;
            if (zzfcaVar.zzT && (zzcfgVar = this.zzb) != null) {
                if (com.google.android.gms.ads.internal.zzv.zzC().zzl(this.zza)) {
                    VersionInfoParcel versionInfoParcel = this.zzd;
                    String str = versionInfoParcel.buddyApkVersion + "." + versionInfoParcel.clientJarVersion;
                    zzfcz zzfczVar = zzfcaVar.zzV;
                    String strZza = zzfczVar.zza();
                    if (zzfczVar.zzc() == 1) {
                        zzeddVar = zzedd.VIDEO;
                        zzedeVar = zzede.DEFINED_BY_JAVASCRIPT;
                    } else {
                        int i7 = zzfcaVar.zze;
                        zzedd zzeddVar2 = zzedd.HTML_DISPLAY;
                        zzedeVar = i7 == 1 ? zzede.ONE_PIXEL : zzede.BEGIN_TO_RENDER;
                        zzeddVar = zzeddVar2;
                    }
                    zzedh zzedhVarZza = com.google.android.gms.ads.internal.zzv.zzC().zza(str, zzcfgVar.zzG(), "", "javascript", strZza, zzedeVar, zzeddVar, zzfcaVar.zzal);
                    this.zze = zzedhVarZza;
                    if (zzedhVarZza != null) {
                        zzfll zzfllVarZza = zzedhVarZza.zza();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfB)).booleanValue()) {
                            com.google.android.gms.ads.internal.zzv.zzC().zzj(zzfllVarZza, zzcfgVar.zzG());
                            Iterator it = zzcfgVar.zzV().iterator();
                            while (it.hasNext()) {
                                com.google.android.gms.ads.internal.zzv.zzC().zzg(zzfllVarZza, (View) it.next());
                            }
                        } else {
                            com.google.android.gms.ads.internal.zzv.zzC().zzj(zzfllVarZza, zzcfgVar.zzF());
                        }
                        zzcfgVar.zzat(this.zze);
                        com.google.android.gms.ads.internal.zzv.zzC().zzk(zzfllVarZza);
                        this.zzf = true;
                        zzcfgVar.zzd("onSdkLoaded", new r.e());
                    }
                }
            }
        } finally {
        }
    }

    private final boolean zzb() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfC)).booleanValue() && this.zzg.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcws
    public final synchronized void zzt() {
        zzcfg zzcfgVar;
        if (zzb()) {
            this.zzg.zzb();
            return;
        }
        if (!this.zzf) {
            zza();
        }
        if (!this.zzc.zzT || this.zze == null || (zzcfgVar = this.zzb) == null) {
            return;
        }
        zzcfgVar.zzd("onSdkImpression", new r.e());
    }

    @Override // com.google.android.gms.internal.ads.zzcxm
    public final synchronized void zzu() {
        if (zzb()) {
            this.zzg.zzc();
        } else {
            if (this.zzf) {
                return;
            }
            zza();
        }
    }
}
