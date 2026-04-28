package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdmc {
    private final Context zza;
    private final zzdli zzb;
    private final zzavu zzc;
    private final VersionInfoParcel zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzbcc zzf;
    private final Executor zzg;
    private final zzbge zzh;
    private final zzdmu zzi;
    private final zzdpj zzj;
    private final ScheduledExecutorService zzk;
    private final zzdoe zzl;
    private final zzdsj zzm;
    private final zzfjy zzn;
    private final zzeca zzo;
    private final zzecl zzp;
    private final zzfda zzq;
    private final zzdsd zzr;

    public zzdmc(Context context, zzdli zzdliVar, zzavu zzavuVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzbcc zzbccVar, Executor executor, zzfcw zzfcwVar, zzdmu zzdmuVar, zzdpj zzdpjVar, ScheduledExecutorService scheduledExecutorService, zzdsj zzdsjVar, zzfjy zzfjyVar, zzeca zzecaVar, zzdoe zzdoeVar, zzecl zzeclVar, zzfda zzfdaVar, zzdsd zzdsdVar) {
        this.zza = context;
        this.zzb = zzdliVar;
        this.zzc = zzavuVar;
        this.zzd = versionInfoParcel;
        this.zze = zzaVar;
        this.zzf = zzbccVar;
        this.zzg = executor;
        this.zzh = zzfcwVar.zzi;
        this.zzi = zzdmuVar;
        this.zzj = zzdpjVar;
        this.zzk = scheduledExecutorService;
        this.zzm = zzdsjVar;
        this.zzn = zzfjyVar;
        this.zzo = zzecaVar;
        this.zzl = zzdoeVar;
        this.zzp = zzeclVar;
        this.zzq = zzfdaVar;
        this.zzr = zzdsdVar;
    }

    public static /* synthetic */ zzbfz zza(zzdmc zzdmcVar, JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        Integer numZzs = zzs(jSONObject, "bg_color");
        Integer numZzs2 = zzs(jSONObject, "text_color");
        int iOptInt = jSONObject.optInt("text_size", -1);
        boolean zOptBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
        return new zzbfz(strOptString, list, numZzs, numZzs2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, zzdmcVar.zzh.zze, zOptBoolean);
    }

    public static /* synthetic */ j6.c zzb(zzdmc zzdmcVar, String str, zzbya zzbyaVar, com.google.android.gms.ads.internal.zzb zzbVar, Object obj) throws zzcfs {
        com.google.android.gms.ads.internal.zzv.zzB();
        Context context = zzdmcVar.zza;
        zzecl zzeclVar = zzdmcVar.zzp;
        zzcfg zzcfgVarZza = zzcft.zza(context, zzchd.zza(), "native-omid", false, false, zzdmcVar.zzc, null, zzdmcVar.zzd, null, null, zzdmcVar.zze, zzdmcVar.zzf, null, null, zzeclVar, zzdmcVar.zzq, zzdmcVar.zzm);
        final zzcaj zzcajVarZza = zzcaj.zza(zzcfgVarZza);
        zzcfgVarZza.zzN().zzC(new zzcgw() { // from class: com.google.android.gms.internal.ads.zzdlt
            @Override // com.google.android.gms.internal.ads.zzcgw
            public final void zza(boolean z3, int i7, String str2, String str3) {
                zzcajVarZza.zzb();
            }
        });
        zzcfgVarZza.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", TTVideoEngineInterface.PLAY_API_KEY_BASE64);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznP)).booleanValue()) {
            if (zzbyaVar != null) {
                zzcfgVarZza.zzN().zzL(zzbyaVar);
            }
            zzcfgVarZza.zzN().zzD(zzbVar);
        }
        return zzcajVarZza;
    }

    public static /* synthetic */ j6.c zzc(zzdmc zzdmcVar, com.google.android.gms.ads.internal.client.zzr zzrVar, zzfca zzfcaVar, zzfcd zzfcdVar, com.google.android.gms.ads.internal.zzb zzbVar, zzbya zzbyaVar, String str, String str2, Object obj) throws zzcfs {
        zzcfg zzcfgVarZza = zzdmcVar.zzj.zza(zzrVar, zzfcaVar, zzfcdVar);
        final zzcaj zzcajVarZza = zzcaj.zza(zzcfgVarZza);
        zzdob zzdobVarZzb = zzdmcVar.zzl.zzb();
        zzcgy zzcgyVarZzN = zzcfgVarZza.zzN();
        zzbcv zzbcvVar = zzbde.zznP;
        zzcgyVarZzN.zzX(zzdobVarZzb, zzdobVarZzb, zzdobVarZzb, zzdobVarZzb, zzdobVarZzb, false, null, !((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue() ? new com.google.android.gms.ads.internal.zzb(zzdmcVar.zza, null, null) : zzbVar, null, true != ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue() ? null : zzbyaVar, zzdmcVar.zzo, zzdmcVar.zzn, zzdmcVar.zzm, null, zzdobVarZzb, null, null, null, null);
        zzcfgVarZza.zzag("/getNativeAdViewSignals", zzbke.zzs);
        zzcfgVarZza.zzag("/getNativeClickMeta", zzbke.zzt);
        zzcfgVarZza.zzN().zzG(true);
        zzcfgVarZza.zzN().zzC(new zzcgw() { // from class: com.google.android.gms.internal.ads.zzdly
            @Override // com.google.android.gms.internal.ads.zzcgw
            public final void zza(boolean z3, int i7, String str3, String str4) {
                zzcaj zzcajVar = zzcajVarZza;
                if (z3) {
                    zzcajVar.zzb();
                    return;
                }
                StringBuilder sbP = Z1.a.p(i7, "Image Web View failed to load. Error code: ", ", Description: ", str3, ", Failing URL: ");
                sbP.append(str4);
                zzcajVar.zzd(new zzehf(1, sbP.toString()));
            }
        });
        zzcfgVarZza.zzae(str, str2, null);
        return zzcajVarZza;
    }

    @Nullable
    public static final com.google.android.gms.ads.internal.client.zzfa zzk(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return zzt(jSONObjectOptJSONObject);
    }

    public static final List zzl(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject == null) {
            return zzfyq.zzn();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("reasons");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzfyq.zzn();
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            com.google.android.gms.ads.internal.client.zzfa zzfaVarZzt = zzt(jSONArrayOptJSONArray.optJSONObject(i7));
            if (zzfaVarZzt != null) {
                arrayList.add(zzfaVarZzt);
            }
        }
        return zzfyq.zzl(arrayList);
    }

    private final com.google.android.gms.ads.internal.client.zzr zzm(int i7, int i9) {
        if (i7 == 0) {
            if (i9 == 0) {
                return com.google.android.gms.ads.internal.client.zzr.zzc();
            }
            i7 = 0;
        }
        return new com.google.android.gms.ads.internal.client.zzr(this.zza, new AdSize(i7, i9));
    }

    private static j6.c zzn(j6.c cVar, Object obj) {
        final Object obj2 = null;
        return zzgdn.zzf(cVar, Exception.class, new zzgcu(obj2) { // from class: com.google.android.gms.internal.ads.zzdlu
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj3) {
                com.google.android.gms.ads.internal.util.zze.zzb("Error during loading assets.", (Exception) obj3);
                return zzgdn.zzh(null);
            }
        }, zzcaf.zzg);
    }

    private static j6.c zzo(boolean z3, final j6.c cVar, Object obj) {
        return z3 ? zzgdn.zzn(cVar, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdlw
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj2) {
                return obj2 != null ? cVar : zzgdn.zzg(new zzehf(1, "Retrieve required value in native ad response failed."));
            }
        }, zzcaf.zzg) : zzn(cVar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final j6.c zzp(@androidx.annotation.Nullable org.json.JSONObject r16, boolean r17, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzdrr r18) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdmc.zzp(org.json.JSONObject, boolean, com.google.android.gms.internal.ads.zzdrr):j6.c");
    }

    private final j6.c zzq(@Nullable JSONArray jSONArray, boolean z3, boolean z7, zzdrr zzdrrVar) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzgdn.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = z7 ? jSONArray.length() : 1;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            N.s(this.zzr.zza(), zzdrrVar.zza());
        }
        for (int i7 = 0; i7 < length; i7++) {
            arrayList.add(zzp(jSONArray.optJSONObject(i7), z3, null));
        }
        return zzgdn.zzm(zzgdn.zzd(arrayList), new zzfve() { // from class: com.google.android.gms.internal.ads.zzdlp
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzbgc zzbgcVar : (List) obj) {
                    if (zzbgcVar != null) {
                        arrayList2.add(zzbgcVar);
                    }
                }
                return arrayList2;
            }
        }, this.zzg);
    }

    private final j6.c zzr(JSONObject jSONObject, zzfca zzfcaVar, zzfcd zzfcdVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbya zzbyaVar) {
        final j6.c cVarZze = this.zzi.zze(jSONObject.optString("base_url"), jSONObject.optString("html"), zzfcaVar, zzfcdVar, zzm(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)), zzbVar, zzbyaVar);
        return zzgdn.zzn(cVarZze, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdlv
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) throws zzehf {
                zzcfg zzcfgVar = (zzcfg) obj;
                if (zzcfgVar == null || zzcfgVar.zzq() == null) {
                    throw new zzehf(1, "Retrieve video view in html5 ad response failed.");
                }
                return cVarZze;
            }
        }, zzcaf.zzg);
    }

    @Nullable
    private static Integer zzs(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    private static final com.google.android.gms.ads.internal.client.zzfa zzt(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new com.google.android.gms.ads.internal.client.zzfa(strOptString, strOptString2);
    }

    public final j6.c zzd(JSONObject jSONObject, String str, zzdrr zzdrrVar) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return zzgdn.zzh(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
        }
        return zzo(jSONObjectOptJSONObject.optBoolean("require"), zzgdn.zzm(zzq(jSONArrayOptJSONArray, false, true, zzdrrVar), new zzfve() { // from class: com.google.android.gms.internal.ads.zzdlx
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                return zzdmc.zza(this.zza, jSONObjectOptJSONObject, (List) obj);
            }
        }, this.zzg), null);
    }

    public final j6.c zze(JSONObject jSONObject, String str, @Nullable zzdrr zzdrrVar) {
        return zzp(jSONObject.optJSONObject(str), this.zzh.zzb, zzdrrVar);
    }

    public final j6.c zzf(JSONObject jSONObject, String str, zzdrr zzdrrVar) {
        zzbge zzbgeVar = this.zzh;
        return zzq(jSONObject.optJSONArray("images"), zzbgeVar.zzb, zzbgeVar.zzd, zzdrrVar);
    }

    public final j6.c zzg(JSONObject jSONObject, String str, final zzfca zzfcaVar, final zzfcd zzfcdVar, @Nullable final com.google.android.gms.ads.internal.zzb zzbVar, @Nullable final zzbya zzbyaVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkw)).booleanValue()) {
            return zzgdn.zzh(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzgdn.zzh(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return zzgdn.zzh(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzek)).booleanValue()) {
            if (jSONObjectOptJSONObject.has((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzel))) {
                return zzgdn.zzh(null);
            }
        }
        final String strOptString = jSONObjectOptJSONObject.optString("base_url");
        final String strOptString2 = jSONObjectOptJSONObject.optString("html");
        final com.google.android.gms.ads.internal.client.zzr zzrVarZzm = zzm(jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(strOptString2)) {
            return zzgdn.zzh(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            N.s(this.zzr.zza(), zzdrr.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_START.zza());
        }
        final j6.c cVarZzn = zzgdn.zzn(zzgdn.zzh(null), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdlz
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzdmc.zzc(this.zza, zzrVarZzm, zzfcaVar, zzfcdVar, zzbVar, zzbyaVar, strOptString, strOptString2, obj);
            }
        }, zzcaf.zzf);
        return zzgdn.zzn(cVarZzn, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdlq
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) throws zzehf {
                if (((zzcfg) obj) != null) {
                    return cVarZzn;
                }
                throw new zzehf(1, "Retrieve Web View from image ad response failed.");
            }
        }, zzcaf.zzg);
    }

    public final j6.c zzh(j6.c cVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            N.s(this.zzr.zza(), zzdrr.NATIVE_ASSETS_LOADING_MEDIA_START.zza());
        }
        zzcak zzcakVar = new zzcak();
        zzgdn.zzr(cVar, new zzdmb(this, zzcakVar), zzcaf.zzf);
        return zzcakVar;
    }

    public final j6.c zzi(JSONObject jSONObject, @Nullable final com.google.android.gms.ads.internal.zzb zzbVar, @Nullable final zzbya zzbyaVar) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.optBoolean("enable_omid") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
            if (TextUtils.isEmpty(strOptString)) {
                return zzgdn.zzh(null);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
                N.s(this.zzr.zza(), zzdrr.NATIVE_ASSETS_LOADING_OMID_START.zza());
            }
            return zzgdn.zzn(zzgdn.zzh(null), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdlr
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final j6.c zza(Object obj) {
                    return zzdmc.zzb(this.zza, strOptString, zzbyaVar, zzbVar, obj);
                }
            }, zzcaf.zzf);
        }
        return zzgdn.zzh(null);
    }

    public final j6.c zzj(JSONObject jSONObject, zzfca zzfcaVar, zzfcd zzfcdVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbya zzbyaVar) {
        j6.c cVarZzd;
        JSONObject jSONObjectZzh = com.google.android.gms.ads.internal.util.zzbs.zzh(jSONObject, "html_containers", "instream");
        if (jSONObjectZzh != null) {
            return zzr(jSONObjectZzh, zzfcaVar, zzfcdVar, zzbVar, zzbyaVar);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject == null) {
            return zzgdn.zzh(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("vast_xml");
        boolean z3 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkv)).booleanValue() && jSONObjectOptJSONObject.has("html")) {
            z3 = true;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (!z3) {
                cVarZzd = this.zzi.zzd(jSONObjectOptJSONObject, zzbVar, zzbyaVar);
            }
            return zzn(zzgdn.zzo(cVarZzd, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzec)).intValue(), TimeUnit.SECONDS, this.zzk), null);
        }
        if (!z3) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Required field 'vast_xml' or 'html' is missing");
            return zzgdn.zzh(null);
        }
        cVarZzd = zzr(jSONObjectOptJSONObject, zzfcaVar, zzfcdVar, zzbVar, zzbyaVar);
        return zzn(zzgdn.zzo(cVarZzd, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzec)).intValue(), TimeUnit.SECONDS, this.zzk), null);
    }
}
