package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventParameters;
import java.util.ArrayList;
import java.util.Iterator;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzegq implements zzedm {
    private static Bundle zzd(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final j6.c zza(zzfcn zzfcnVar, zzfca zzfcaVar) {
        JSONObject jSONObject = zzfcaVar.zzv;
        String strOptString = jSONObject.optString("pubid", "");
        zzfcw zzfcwVar = zzfcnVar.zza.zza;
        zzfcu zzfcuVar = new zzfcu();
        zzfcuVar.zzr(zzfcwVar);
        zzfcuVar.zzu(strOptString);
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfcwVar.zzd;
        Bundle bundleZzd = zzd(zzmVar.zzm);
        Bundle bundleZzd2 = zzd(bundleZzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        bundleZzd2.putInt("gw", 1);
        String strOptString2 = jSONObject.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundleZzd2.putString("mad_hac", strOptString2);
        }
        String strOptString3 = jSONObject.optString("adJson", null);
        if (strOptString3 != null) {
            bundleZzd2.putString("_ad", strOptString3);
        }
        bundleZzd2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = zzfcaVar.zzD;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundleZzd2.putString(next, strOptString4);
            }
        }
        bundleZzd.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundleZzd2);
        zzfcuVar.zzJ(new com.google.android.gms.ads.internal.client.zzm(zzmVar.zza, zzmVar.zzb, bundleZzd2, zzmVar.zzd, zzmVar.zze, zzmVar.zzf, zzmVar.zzg, zzmVar.zzh, zzmVar.zzi, zzmVar.zzj, zzmVar.zzk, zzmVar.zzl, bundleZzd, zzmVar.zzn, zzmVar.zzo, zzmVar.zzp, zzmVar.zzq, zzmVar.zzr, zzmVar.zzs, zzmVar.zzt, zzmVar.zzu, zzmVar.zzv, zzmVar.zzw, zzmVar.zzx, zzmVar.zzy, zzmVar.zzz, zzmVar.zzA));
        zzfcw zzfcwVarZzL = zzfcuVar.zzL();
        Bundle bundle = new Bundle();
        zzfcd zzfcdVar = zzfcnVar.zzb.zzb;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList<>(zzfcdVar.zza));
        bundle2.putInt("refresh_interval", zzfcdVar.zzc);
        bundle2.putString("gws_query_id", zzfcdVar.zzb);
        bundle.putBundle("parent_common_config", bundle2);
        Bundle bundleH = AbstractC3879d.h("initial_ad_unit_id", zzfcwVar.zzf);
        bundleH.putString("allocation_id", zzfcaVar.zzw);
        bundleH.putString("ad_source_name", zzfcaVar.zzF);
        bundleH.putStringArrayList("click_urls", new ArrayList<>(zzfcaVar.zzc));
        bundleH.putStringArrayList("imp_urls", new ArrayList<>(zzfcaVar.zzd));
        bundleH.putStringArrayList("manual_tracking_urls", new ArrayList<>(zzfcaVar.zzp));
        bundleH.putStringArrayList("fill_urls", new ArrayList<>(zzfcaVar.zzm));
        bundleH.putStringArrayList("video_start_urls", new ArrayList<>(zzfcaVar.zzg));
        bundleH.putStringArrayList("video_reward_urls", new ArrayList<>(zzfcaVar.zzh));
        bundleH.putStringArrayList("video_complete_urls", new ArrayList<>(zzfcaVar.zzi));
        bundleH.putString(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, zzfcaVar.zzj);
        bundleH.putString("valid_from_timestamp", zzfcaVar.zzk);
        bundleH.putBoolean("is_closable_area_disabled", zzfcaVar.zzP);
        bundleH.putString("recursive_server_response_data", zzfcaVar.zzao);
        bundleH.putBoolean("is_analytics_logging_enabled", zzfcaVar.zzW);
        zzbwo zzbwoVar = zzfcaVar.zzl;
        if (zzbwoVar != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("rb_amount", zzbwoVar.zzb);
            bundle3.putString("rb_type", zzbwoVar.zza);
            bundleH.putParcelableArray("rewards", new Bundle[]{bundle3});
        }
        bundle.putBundle("parent_ad_config", bundleH);
        return zzc(zzfcwVarZzL, bundle, zzfcaVar, zzfcnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final boolean zzb(zzfcn zzfcnVar, zzfca zzfcaVar) {
        return !TextUtils.isEmpty(zzfcaVar.zzv.optString("pubid", ""));
    }

    public abstract j6.c zzc(zzfcw zzfcwVar, Bundle bundle, zzfca zzfcaVar, zzfcn zzfcnVar);
}
