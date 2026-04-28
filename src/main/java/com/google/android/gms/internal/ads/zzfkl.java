package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.wrappers.Wrappers;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkl {
    private final zzdsj zza;
    private final String zzb;

    public zzfkl(zzdsj zzdsjVar, Context context) {
        CharSequence applicationLabel;
        this.zza = zzdsjVar;
        zzfrw zzfrwVar = com.google.android.gms.ads.internal.util.zzs.zza;
        try {
            applicationLabel = Wrappers.packageManager(context).getApplicationLabel(context.getPackageName());
        } catch (PackageManager.NameNotFoundException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get application name", e2);
            applicationLabel = "";
        }
        this.zzb = applicationLabel.toString();
    }

    private final void zzq(@Nullable String str, String str2, long j, int i7, int i9, @Nullable String str3, @Nullable zzfkt zzfktVar, String str4) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(str2, Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        if (zzfktVar != null) {
            zzdsiVarZza.zzb("ad_unit_id", zzfktVar.zzb());
            zzdsiVarZza.zzb("ad_format", zzfktVar.zza());
            zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, zzfktVar.zzc());
        }
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, str);
        if (str3 != null) {
            zzdsiVarZza.zzb("gqi", str3);
        }
        if (i7 >= 0) {
            zzdsiVarZza.zzb("max_ads", Integer.toString(i7));
        }
        if (i9 >= 0) {
            zzdsiVarZza.zzb("cache_size", Integer.toString(i9));
        }
        zzdsiVarZza.zzb("pv", str4);
        zzdsiVarZza.zzj();
    }

    private final void zzr(String str, long j, @Nullable String str2, @Nullable String str3, AdFormat adFormat, int i7, int i9, int i10, String str4) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, str);
        zzdsiVarZza.zzb("pat", Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        zzdsiVarZza.zzb("max_ads", Integer.toString(i7));
        zzdsiVarZza.zzb("cache_size", Integer.toString(i9));
        zzdsiVarZza.zzb("pas", Integer.toString(i10));
        zzdsiVarZza.zzb("pv", "2");
        zzdsiVarZza.zzb("ad_unit_id", str3);
        zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, str2);
        zzdsiVarZza.zzj();
    }

    public final void zza(int i7, int i9, long j, zzfkt zzfktVar) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "cache_resize");
        zzdsiVarZza.zzb("cs_ts", Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("orig_ma", Integer.toString(i7));
        zzdsiVarZza.zzb("max_ads", Integer.toString(i9));
        zzdsiVarZza.zzb("ad_format", zzfktVar.zza());
        zzdsiVarZza.zzb("ad_unit_id", zzfktVar.zzb());
        zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, zzfktVar.zzc());
        zzdsiVarZza.zzb("pv", "1");
        zzdsiVarZza.zzj();
    }

    public final void zzb(long j, String str, String str2, AdFormat adFormat, int i7, int i9) {
        zzr("pd", j, str, str2, adFormat, i7, i9, 1, "2");
    }

    public final void zzc(long j, AdFormat adFormat, int i7) {
        zzr("pda", j, null, null, adFormat, -1, -1, i7, "2");
    }

    public final void zzd(long j, String str, @Nullable String str2, AdFormat adFormat, int i7, int i9) {
        zzr("pgc", j, str, str2, adFormat, i7, i9, 1, "2");
    }

    public final void zze(AdFormat adFormat, long j, int i7) {
        zzr("pgcs", j, null, null, adFormat, -1, -1, i7, "2");
    }

    public final void zzf(int i7, long j, String str, @Nullable String str2, AdFormat adFormat, int i9) {
        zzr("pnav", j, str, str2, adFormat, i9, i7, 1, "2");
    }

    public final void zzg(long j, String str) {
        zzq("poll_ad", "ppacwe_ts", j, -1, -1, null, null, "2");
    }

    public final void zzh(int i7, int i9, long j, @Nullable Long l9, @Nullable String str, @Nullable zzfkt zzfktVar, String str2) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb("plaac_ts", Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("max_ads", Integer.toString(i7));
        zzdsiVarZza.zzb("cache_size", Integer.toString(i9));
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "is_ad_available");
        if (zzfktVar != null) {
            zzdsiVarZza.zzb("ad_unit_id", zzfktVar.zzb());
            zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, zzfktVar.zzc());
            zzdsiVarZza.zzb("ad_format", zzfktVar.zza());
        }
        if (l9 != null) {
            zzdsiVarZza.zzb("plaay_ts", Long.toString(l9.longValue()));
        }
        if (str != null) {
            zzdsiVarZza.zzb("gqi", str);
        }
        zzdsiVarZza.zzb("pv", str2);
        zzdsiVarZza.zzj();
    }

    public final void zzi(long j, @Nullable String str, zzfkt zzfktVar, int i7, int i9, String str2) {
        zzq("paa", "pano_ts", j, i7, i9, str, zzfktVar, str2);
    }

    public final void zzj(long j, zzfkt zzfktVar, int i7, String str) {
        zzq("pae", "paeo_ts", j, i7, 0, null, zzfktVar, str);
    }

    public final void zzk(long j, zzfkt zzfktVar, com.google.android.gms.ads.internal.client.zze zzeVar, int i7, int i9, String str) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "pftla");
        zzdsiVarZza.zzb("pftlat_ts", Long.toString(j));
        zzdsiVarZza.zzb("pftlaec", Integer.toString(zzeVar.zza));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("ad_format", zzfktVar.zza());
        zzdsiVarZza.zzb("max_ads", Integer.toString(i7));
        zzdsiVarZza.zzb("cache_size", Integer.toString(i9));
        zzdsiVarZza.zzb("ad_unit_id", zzfktVar.zzb());
        zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, zzfktVar.zzc());
        zzdsiVarZza.zzb("pv", str);
        zzdsiVarZza.zzj();
    }

    public final void zzl(long j, zzfkt zzfktVar, int i7, int i9, String str) {
        zzq("poll_ad", "ppac_ts", j, i7, i9, null, zzfktVar, str);
    }

    public final void zzm(long j, int i7, int i9, @Nullable String str, zzfkt zzfktVar, String str2) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb("ppla_ts", Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("ad_format", zzfktVar.zza());
        zzdsiVarZza.zzb("ad_unit_id", zzfktVar.zzb());
        zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, zzfktVar.zzc());
        zzdsiVarZza.zzb("max_ads", Integer.toString(i7));
        zzdsiVarZza.zzb("cache_size", Integer.toString(i9));
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "poll_ad");
        if (str != null) {
            zzdsiVarZza.zzb("gqi", str);
        }
        zzdsiVarZza.zzb("pv", str2);
        zzdsiVarZza.zzj();
    }

    public final void zzn(long j, int i7, int i9, String str, zzfkt zzfktVar, String str2) {
        zzq("poll_ad", "psvroc_ts", j, i7, i9, str, zzfktVar, str2);
    }

    public final void zzo(Map map, long j, String str) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "start_preload");
        zzdsiVarZza.zzb("sp_ts", Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("pv", "1");
        for (AdFormat adFormat : map.keySet()) {
            String strValueOf = String.valueOf(adFormat.name().toLowerCase(Locale.ENGLISH));
            zzdsiVarZza.zzb(strValueOf.concat("_count"), Integer.toString(((Integer) map.get(adFormat)).intValue()));
        }
        zzdsiVarZza.zzj();
    }

    public final void zzp(int i7, long j, zzfkt zzfktVar, String str) {
        zzdsi zzdsiVarZza = this.zza.zza();
        zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "start_preload");
        zzdsiVarZza.zzb("sp_ts", Long.toString(j));
        zzdsiVarZza.zzb(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzdsiVarZza.zzb("ad_format", zzfktVar.zza());
        zzdsiVarZza.zzb("ad_unit_id", zzfktVar.zzb());
        zzdsiVarZza.zzb(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, zzfktVar.zzc());
        zzdsiVarZza.zzb("max_ads", Integer.toString(i7));
        zzdsiVarZza.zzb("pv", str);
        zzdsiVarZza.zzj();
    }
}
