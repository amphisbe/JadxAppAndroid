package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zzfmy {
    private final String zza;
    private zzfoa zzb;
    private long zzc;
    private int zzd;

    public zzfmy(String str) {
        zzb();
        this.zza = str;
        this.zzb = new zzfoa(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zza() {
        return (WebView) this.zzb.get();
    }

    public final void zzb() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }

    public void zzc() {
        this.zzb.clear();
    }

    public final void zzd(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzfmp.zza().zzh(zza(), this.zza, str);
    }

    public final void zze() {
        zzfmp.zza().zzc(zza(), this.zza);
    }

    public final void zzf(zzflm zzflmVar) {
        zzfmp.zza().zzd(zza(), this.zza, zzflmVar.zzb());
    }

    public final void zzg(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfne.zze(jSONObject, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(date.getTime()));
        zzfmp.zza().zzf(zza(), jSONObject);
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzfmp.zza().zzh(zza(), this.zza, str);
        }
    }

    public void zzi(zzflp zzflpVar, zzfln zzflnVar) {
        zzj(zzflpVar, zzflnVar, null);
    }

    public final void zzj(zzflp zzflpVar, zzfln zzflnVar, JSONObject jSONObject) {
        String strZzh = zzflpVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfne.zze(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        zzfne.zze(jSONObject2, "adSessionType", zzflnVar.zzd());
        JSONObject jSONObject3 = new JSONObject();
        zzfne.zze(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        zzfne.zze(jSONObject3, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, Integer.toString(Build.VERSION.SDK_INT));
        zzfne.zze(jSONObject3, "os", "Android");
        zzfne.zze(jSONObject2, "deviceInfo", jSONObject3);
        zzfne.zze(jSONObject2, "deviceCategory", zzfnd.zza().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfne.zze(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfne.zze(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, zzflnVar.zze().zzb());
        zzfne.zze(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, zzflnVar.zze().zzc());
        zzfne.zze(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfne.zze(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        zzfne.zze(jSONObject5, "appId", zzfmn.zzb().zza().getApplicationContext().getPackageName());
        zzfne.zze(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject5);
        if (zzflnVar.zzf() != null) {
            zzfne.zze(jSONObject2, "contentUrl", zzflnVar.zzf());
        }
        if (zzflnVar.zzg() != null) {
            zzfne.zze(jSONObject2, "customReferenceData", zzflnVar.zzg());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzflnVar.zzh().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzfmp.zza().zzj(zza(), strZzh, jSONObject2, jSONObject6, jSONObject);
    }

    public final void zzk(boolean z3) {
        if (zzp()) {
            zzfmp.zza().zzi(zza(), this.zza, true != z3 ? "backgrounded" : "foregrounded");
        }
    }

    public final void zzl(float f5) {
        zzfmp.zza().zze(zza(), this.zza, f5);
    }

    public final void zzm(boolean z3) {
        if (zzp()) {
            zzfmp.zza().zzg(zza(), this.zza, true != z3 ? "unlocked" : "locked");
        }
    }

    public final void zzn(WebView webView) {
        this.zzb = new zzfoa(webView);
    }

    public void zzo() {
    }

    public final boolean zzp() {
        return this.zzb.get() != 0;
    }
}
