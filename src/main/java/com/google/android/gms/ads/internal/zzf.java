package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbom;
import com.google.android.gms.internal.ads.zzboq;
import com.google.android.gms.internal.ads.zzbot;
import com.google.android.gms.internal.ads.zzbow;
import com.google.android.gms.internal.ads.zzbzm;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzcai;
import com.google.android.gms.internal.ads.zzdsi;
import com.google.android.gms.internal.ads.zzdsj;
import com.google.android.gms.internal.ads.zzfhi;
import com.google.android.gms.internal.ads.zzfhj;
import com.google.android.gms.internal.ads.zzfhx;
import com.google.android.gms.internal.ads.zzgcu;
import com.google.android.gms.internal.ads.zzgdn;
import com.google.android.gms.internal.ads.zzgdy;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import j6.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf {
    private Context zza;
    private long zzb = 0;

    public static /* synthetic */ c zza(zzf zzfVar, Long l9, zzdsj zzdsjVar, zzfhj zzfhjVar, zzfhx zzfhxVar, JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (zOptBoolean) {
            zzv.zzp().zzi().zzs(jSONObject.getString("appSettingsJson"));
            if (l9 != null) {
                zzf(zzdsjVar, "cld_s", zzv.zzD().elapsedRealtime() - l9.longValue());
            }
        }
        String strOptString = jSONObject.optString("errorReason", "");
        if (!TextUtils.isEmpty(strOptString)) {
            zzfhjVar.zzc(strOptString);
        }
        zzfhjVar.zzg(zOptBoolean);
        zzfhxVar.zzc(zzfhjVar.zzm());
        return zzgdn.zzh(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(zzdsj zzdsjVar, String str, long j) {
        if (zzdsjVar != null) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zznb)).booleanValue()) {
                zzdsi zzdsiVarZza = zzdsjVar.zza();
                zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "lat_init");
                zzdsiVarZza.zzb(str, Long.toString(j));
                zzdsiVarZza.zzj();
            }
        }
    }

    public final void zzc(Context context, VersionInfoParcel versionInfoParcel, String str, @Nullable Runnable runnable, zzfhx zzfhxVar, @Nullable zzdsj zzdsjVar, @Nullable Long l9, boolean z3) {
        zzd(context, versionInfoParcel, true, null, str, null, runnable, zzfhxVar, zzdsjVar, l9, z3);
    }

    public final void zzd(Context context, VersionInfoParcel versionInfoParcel, boolean z3, @Nullable zzbzm zzbzmVar, String str, @Nullable String str2, @Nullable Runnable runnable, final zzfhx zzfhxVar, @Nullable final zzdsj zzdsjVar, @Nullable final Long l9, boolean z7) {
        PackageInfo packageInfo;
        if (zzv.zzD().elapsedRealtime() - this.zzb < 5000) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzv.zzD().elapsedRealtime();
        if (zzbzmVar != null && !TextUtils.isEmpty(zzbzmVar.zzc())) {
            if (zzv.zzD().currentTimeMillis() - zzbzmVar.zza() <= ((Long) zzbd.zzc().zzb(zzbde.zzew)).longValue() && zzbzmVar.zzi()) {
                return;
            }
        }
        if (context == null) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.zza = applicationContext;
        final zzfhj zzfhjVarZza = zzfhi.zza(context, 4);
        zzfhjVarZza.zzi();
        zzbow zzbowVarZza = zzv.zzg().zza(this.zza, versionInfoParcel, zzfhxVar);
        zzboq zzboqVar = zzbot.zza;
        zzbom zzbomVarZza = zzbowVarZza.zza("google.afma.config.fetchAppSettings", zzboqVar, zzboqVar);
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(MBridgeConstans.APP_ID, str);
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ad_unit_id", str2);
            }
            jSONObject.put("is_init", z3);
            jSONObject.put("pn", context.getPackageName());
            zzbcv zzbcvVar = zzbde.zza;
            jSONObject.put("experiment_ids", TextUtils.join(",", zzbd.zza().zza()));
            jSONObject.put("js", versionInfoParcel.afmaVersion);
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzjV)).booleanValue()) {
                jSONObject.put("inspector_enabled", z7);
            }
            try {
                ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                if (applicationInfo != null && (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) != null) {
                    jSONObject.put("version", packageInfo.versionCode);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
            }
            c cVarZzb = zzbomVarZza.zzb(jSONObject);
            zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.ads.internal.zzd
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final c zza(Object obj) {
                    return zzf.zza(this.zza, l9, zzdsjVar, zzfhjVarZza, zzfhxVar, (JSONObject) obj);
                }
            };
            zzgdy zzgdyVar = zzcaf.zzg;
            c cVarZzn = zzgdn.zzn(cVarZzb, zzgcuVar, zzgdyVar);
            if (runnable != null) {
                cVarZzb.addListener(runnable, zzgdyVar);
            }
            if (l9 != null) {
                cVarZzb.addListener(new Runnable() { // from class: com.google.android.gms.ads.internal.zze
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzf zzfVar = this.zza;
                        zzf.zzf(zzdsjVar, "cld_r", zzv.zzD().elapsedRealtime() - l9.longValue());
                    }
                }, zzgdyVar);
            }
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzia)).booleanValue()) {
                zzcai.zzb(cVarZzn, "ConfigLoader.maybeFetchNewAppSettings");
            } else {
                zzcai.zza(cVarZzn, "ConfigLoader.maybeFetchNewAppSettings");
            }
        } catch (Exception e2) {
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error requesting application settings", e2);
            zzfhjVarZza.zzh(e2);
            zzfhjVarZza.zzg(false);
            zzfhxVar.zzc(zzfhjVarZza.zzm());
        }
    }

    public final void zze(Context context, VersionInfoParcel versionInfoParcel, String str, zzbzm zzbzmVar, zzfhx zzfhxVar, boolean z3) {
        zzd(context, versionInfoParcel, false, zzbzmVar, zzbzmVar != null ? zzbzmVar.zzb() : null, str, null, zzfhxVar, null, null, z3);
    }
}
