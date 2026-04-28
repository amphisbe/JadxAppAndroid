package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdln {
    private final zzgdy zza;
    private final zzdmc zzb;
    private final zzdmh zzc;
    private final zzdsd zzd;

    public zzdln(zzgdy zzgdyVar, zzdmc zzdmcVar, zzdmh zzdmhVar, zzdsd zzdsdVar) {
        this.zza = zzgdyVar;
        this.zzb = zzdmcVar;
        this.zzc = zzdmhVar;
        this.zzd = zzdsdVar;
    }

    public static /* synthetic */ zzdit zza(zzdln zzdlnVar, j6.c cVar, j6.c cVar2, j6.c cVar3, j6.c cVar4, j6.c cVar5, JSONObject jSONObject, j6.c cVar6, j6.c cVar7, j6.c cVar8, j6.c cVar9, j6.c cVar10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            N.s(zzdlnVar.zzd.zza(), zzdrr.RENDERING_NATIVE_ASSETS_LOADING_END.zza());
        }
        zzdit zzditVar = (zzdit) cVar.get();
        zzditVar.zzP((List) cVar2.get());
        zzditVar.zzM((zzbgp) cVar3.get());
        zzditVar.zzQ((zzbgp) cVar4.get());
        zzditVar.zzJ((zzbgi) cVar5.get());
        zzditVar.zzS(zzdmc.zzl(jSONObject));
        zzditVar.zzL(zzdmc.zzk(jSONObject));
        zzcfg zzcfgVar = (zzcfg) cVar6.get();
        if (zzcfgVar != null) {
            zzditVar.zzad(zzcfgVar);
            zzditVar.zzac(zzcfgVar.zzF());
            zzditVar.zzab(zzcfgVar.zzq());
        }
        zzditVar.zzd().putAll((Bundle) cVar7.get());
        zzcfg zzcfgVar2 = (zzcfg) cVar8.get();
        if (zzcfgVar2 != null) {
            zzditVar.zzO(zzcfgVar2);
            zzditVar.zzae(zzcfgVar2.zzF());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfG)).booleanValue() || zzf(jSONObject)) {
            zzcfg zzcfgVar3 = (zzcfg) cVar9.get();
            if (zzcfgVar3 != null) {
                zzditVar.zzT(zzcfgVar3);
            }
        } else {
            zzditVar.zzU(cVar9);
            zzditVar.zzX(new zzcak());
        }
        for (zzdmg zzdmgVar : (List) cVar10.get()) {
            if (zzdmgVar.zza != 1) {
                zzditVar.zzN(zzdmgVar.zzb, zzdmgVar.zzd);
            } else {
                zzditVar.zzZ(zzdmgVar.zzb, zzdmgVar.zzc);
            }
        }
        return zzditVar;
    }

    public static /* synthetic */ zzdit zzb(zzdln zzdlnVar, zzfcn zzfcnVar, zzfca zzfcaVar, JSONObject jSONObject) throws zzehf {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            N.s(zzdlnVar.zzd.zza(), zzdrr.NATIVE_ASSETS_LOADING_BASIC_START.zza());
        }
        zzdit zzditVar = new zzdit();
        zzditVar.zzaa(jSONObject.optInt("template_id", -1));
        zzditVar.zzK(jSONObject.optString("custom_template_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        zzditVar.zzV(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null);
        zzfcw zzfcwVar = zzfcnVar.zza.zza;
        if (!zzfcwVar.zzg.contains(Integer.toString(zzditVar.zzc()))) {
            throw new zzehf(1, AbstractC3879d.k(zzditVar.zzc(), "Invalid template ID: "));
        }
        if (zzditVar.zzc() == 3) {
            if (zzditVar.zzA() == null) {
                throw new zzehf(1, "No custom template id for custom template ad response.");
            }
            if (!zzfcwVar.zzh.contains(zzditVar.zzA())) {
                throw new zzehf(1, "Unexpected custom template id in the response.");
            }
        }
        zzditVar.zzY(jSONObject.optDouble(CampaignEx.JSON_KEY_STAR, -1.0d));
        String strOptString = jSONObject.optString("headline", null);
        if (zzfcaVar.zzM) {
            com.google.android.gms.ads.internal.zzv.zzr();
            strOptString = AbstractC3879d.n(com.google.android.gms.ads.internal.util.zzs.zzz(), " : ", strOptString);
        }
        zzditVar.zzZ("headline", strOptString);
        zzditVar.zzZ(TtmlNode.TAG_BODY, jSONObject.optString(TtmlNode.TAG_BODY, null));
        zzditVar.zzZ("call_to_action", jSONObject.optString("call_to_action", null));
        zzditVar.zzZ("store", jSONObject.optString("store", null));
        zzditVar.zzZ("price", jSONObject.optString("price", null));
        zzditVar.zzZ("advertiser", jSONObject.optString("advertiser", null));
        return zzditVar;
    }

    private final j6.c zze(j6.c cVar, zzdrr zzdrrVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            zzgdn.zzr(cVar, new zzdlm(this, zzdrrVar), this.zza);
        }
        return cVar;
    }

    private static final boolean zzf(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j6.c zzd(final com.google.android.gms.internal.ads.zzfcn r18, final com.google.android.gms.internal.ads.zzfca r19, final org.json.JSONObject r20, @androidx.annotation.Nullable com.google.android.gms.ads.internal.zzb r21, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbya r22) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdln.zzd(com.google.android.gms.internal.ads.zzfcn, com.google.android.gms.internal.ads.zzfca, org.json.JSONObject, com.google.android.gms.ads.internal.zzb, com.google.android.gms.internal.ads.zzbya):j6.c");
    }
}
