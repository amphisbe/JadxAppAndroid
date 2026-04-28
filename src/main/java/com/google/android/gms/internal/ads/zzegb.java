package com.google.android.gms.internal.ads;

import android.content.Context;
import com.applovin.impl.N;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzegb implements zzefv {
    private final zzdhb zza;
    private final zzgdy zzb;
    private final zzdln zzc;
    private final zzfdv zzd;
    private final zzdoe zze;
    private final zzdsd zzf;
    private final VersionInfoParcel zzg;
    private final Context zzh;
    private final zzbxw zzi;

    public zzegb(zzdhb zzdhbVar, zzgdy zzgdyVar, zzdln zzdlnVar, zzfdv zzfdvVar, zzdoe zzdoeVar, zzdsd zzdsdVar, VersionInfoParcel versionInfoParcel, Context context, zzbxw zzbxwVar) {
        this.zzg = versionInfoParcel;
        this.zzh = context;
        this.zzi = zzbxwVar;
        this.zza = zzdhbVar;
        this.zzb = zzgdyVar;
        this.zzc = zzdlnVar;
        this.zzd = zzfdvVar;
        this.zze = zzdoeVar;
        this.zzf = zzdsdVar;
    }

    public static /* synthetic */ zzdio zzc(zzegb zzegbVar, j6.c cVar, j6.c cVar2, zzfcn zzfcnVar, zzfca zzfcaVar, JSONObject jSONObject, com.google.android.gms.ads.internal.zzb zzbVar, zzbya zzbyaVar) {
        zzdit zzditVar = (zzdit) cVar.get();
        zzdny zzdnyVar = (zzdny) cVar2.get();
        zzbcv zzbcvVar = zzbde.zzct;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue()) {
            N.s(zzegbVar.zzf.zza(), zzdrr.RENDERING_WEBVIEW_CREATION_END.zza());
        }
        zzdiu zzdiuVarZzd = zzegbVar.zza.zzd(new zzcrq(zzfcnVar, zzfcaVar, null), new zzdjf(zzditVar), new zzdhp(jSONObject, zzdnyVar, zzbVar, zzbyaVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue()) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            zzdsd zzdsdVar = zzegbVar.zzf;
            zzdsdVar.zza().putLong(zzdrr.RENDERING_AD_COMPONENT_CREATION_END.zza(), jCurrentTimeMillis);
            zzdsdVar.zza().putLong(zzdrr.RENDERING_CONFIGURE_WEBVIEW_START.zza(), jCurrentTimeMillis);
        }
        zzdiuVarZzd.zzh().zzb();
        zzdiuVarZzd.zzi().zza(zzdnyVar);
        zzdiuVarZzd.zzg().zzc(zzditVar.zzs());
        zzdiuVarZzd.zzl().zza(zzegbVar.zze, zzditVar.zzq());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbcvVar)).booleanValue()) {
            N.s(zzegbVar.zzf.zza(), zzdrr.RENDERING_CONFIGURE_WEBVIEW_END.zza());
        }
        return zzdiuVarZzd.zza();
    }

    public static /* synthetic */ j6.c zzd(zzegb zzegbVar, zzfcn zzfcnVar, zzfca zzfcaVar, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return zzgdn.zzg(new zzdwm(3));
        }
        int i7 = zzfcnVar.zza.zza.zzk;
        if (i7 <= 1) {
            return zzgdn.zzm(zzegbVar.zzg(zzfcnVar, zzfcaVar, jSONArray.getJSONObject(0)), new zzfve() { // from class: com.google.android.gms.internal.ads.zzega
                @Override // com.google.android.gms.internal.ads.zzfve
                public final Object apply(Object obj) {
                    return Collections.singletonList(zzgdn.zzh((zzdio) obj));
                }
            }, zzegbVar.zzb);
        }
        int length = jSONArray.length();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcu)).booleanValue()) {
            zzegbVar.zzf.zzd("nsl", String.valueOf(length));
        }
        zzegbVar.zzd.zzc(Math.min(length, i7));
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 < length) {
                arrayList.add(zzegbVar.zzg(zzfcnVar, zzfcaVar, jSONArray.getJSONObject(i9)));
            } else {
                arrayList.add(zzgdn.zzg(new zzdwm(3)));
            }
        }
        return zzgdn.zzh(arrayList);
    }

    public static /* synthetic */ j6.c zze(final zzegb zzegbVar, zzfca zzfcaVar, final zzdny zzdnyVar) throws JSONException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            N.s(zzegbVar.zzf.zza(), zzdrr.RENDERING_NATIVE_ADS_PREPROCESS_START.zza());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjb)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("response", zzfcaVar.zzs.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzgdn.zzn(zzdnyVar.zzg("google.afma.nativeAds.preProcessJson", jSONObject2), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzefx
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzegb.zzf(this.zza, zzdnyVar, (JSONObject) obj);
            }
        }, zzegbVar.zzb);
    }

    public static /* synthetic */ j6.c zzf(zzegb zzegbVar, zzdny zzdnyVar, JSONObject jSONObject) throws zzbol {
        zzegbVar.zzd.zzb(zzgdn.zzh(zzdnyVar));
        if (!jSONObject.optBoolean("success")) {
            throw new zzbol("process json failed");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            N.s(zzegbVar.zzf.zza(), zzdrr.RENDERING_NATIVE_ADS_PREPROCESS_END.zza());
        }
        return zzgdn.zzh(jSONObject.getJSONObject("json").getJSONArray(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS));
    }

    private final j6.c zzg(final zzfcn zzfcnVar, final zzfca zzfcaVar, final JSONObject jSONObject) {
        final zzbya zzbyaVar;
        final com.google.android.gms.ads.internal.zzb zzbVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzct)).booleanValue()) {
            N.s(this.zzf.zza(), zzdrr.RENDERING_WEBVIEW_CREATION_START.zza());
        }
        final j6.c cVarZza = this.zzd.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznP)).booleanValue()) {
            Context context = this.zzh;
            zzbya zzbyaVarZza = zzcvt.zza(context, this.zzg, zzfcaVar, this.zzi);
            zzbyaVar = zzbyaVarZza;
            zzbVar = new com.google.android.gms.ads.internal.zzb(context, zzbyaVarZza, null);
        } else {
            zzbyaVar = null;
            zzbVar = new com.google.android.gms.ads.internal.zzb(this.zzh, null, null);
        }
        final j6.c cVarZzd = this.zzc.zzd(zzfcnVar, zzfcaVar, jSONObject, zzbVar, zzbyaVar);
        return zzgdn.zzc(cVarZza, cVarZzd).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzefw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzegb.zzc(this.zza, cVarZzd, cVarZza, zzfcnVar, zzfcaVar, jSONObject, zzbVar, zzbyaVar);
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final j6.c zza(final zzfcn zzfcnVar, final zzfca zzfcaVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            N.s(this.zzf.zza(), zzdrr.RENDERING_NATIVE_ADS_NATIVE_JS_WEBVIEW_START.zza());
        }
        j6.c cVarZza = this.zzd.zza();
        zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzefy
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzegb.zze(this.zza, zzfcaVar, (zzdny) obj);
            }
        };
        zzgdy zzgdyVar = this.zzb;
        return zzgdn.zzn(zzgdn.zzn(cVarZza, zzgcuVar, zzgdyVar), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzefz
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzegb.zzd(this.zza, zzfcnVar, zzfcaVar, (JSONArray) obj);
            }
        }, zzgdyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzedm
    public final boolean zzb(zzfcn zzfcnVar, zzfca zzfcaVar) {
        zzfcf zzfcfVar = zzfcaVar.zzs;
        return (zzfcfVar == null || zzfcfVar.zzc == null) ? false : true;
    }
}
