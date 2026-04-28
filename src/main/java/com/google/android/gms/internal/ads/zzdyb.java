package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdyb {
    private static final Pattern zza = Pattern.compile("\\?");
    private final zzche zzb;
    private final Context zzc;
    private final VersionInfoParcel zzd;
    private final zzfcw zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final String zzh;
    private final zzfhu zzi;
    private final zzdsd zzj;
    private final zzfjy zzk;
    private final zzcyy zzl;
    private final Object zzm = new Object();
    private String zzn;
    private List zzo;

    @Nullable
    private Bundle zzp;
    private final zzbvy zzq;

    public zzdyb(zzche zzcheVar, Context context, VersionInfoParcel versionInfoParcel, zzfcw zzfcwVar, Executor executor, String str, zzfhu zzfhuVar, zzdsd zzdsdVar, zzbvy zzbvyVar, zzeag zzeagVar, ScheduledExecutorService scheduledExecutorService, zzfjy zzfjyVar, zzcyy zzcyyVar) {
        this.zzb = zzcheVar;
        this.zzc = context;
        this.zzd = versionInfoParcel;
        this.zze = zzfcwVar;
        this.zzf = executor;
        this.zzh = str;
        this.zzi = zzfhuVar;
        zzcheVar.zzw();
        this.zzj = zzdsdVar;
        this.zzq = zzbvyVar;
        this.zzg = scheduledExecutorService;
        this.zzk = zzfjyVar;
        this.zzl = zzcyyVar;
    }

    public static /* synthetic */ j6.c zzb(zzdyb zzdybVar, List list, Exception exc) {
        zzehf zzehfVar;
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            zzehfVar = new zzehf(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzehf) {
            zzehfVar = (zzehf) exc;
        } else {
            zzehfVar = new zzehf(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
        }
        String message = zzehfVar.getMessage() == null ? "" : zzehfVar.getMessage();
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message)) {
                if (message.contains("Timed out waiting for ad response.")) {
                    message = "timeout";
                    str = "0.2.0.0";
                } else if (message.contains("Received HTTP error code from ad server:")) {
                    List listZzf = zzfwe.zzb(zzfva.zzc(':')).zzf(message);
                    if (listZzf.size() == 2) {
                        message = (String) listZzf.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzfju.zzc(zzfju.zzc((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
            }
            zzdybVar.zzk.zze(arrayList, null);
        }
        return zzgdn.zzg(zzehfVar);
    }

    public static /* synthetic */ j6.c zzc(zzdyb zzdybVar, JSONObject jSONObject) {
        zzfck zzfckVar = new zzfck(zzdybVar.zze);
        String string = jSONObject.toString();
        return zzgdn.zzh(new zzfcn(zzfckVar, zzfcm.zza(new StringReader(string), zzdybVar.zzp)));
    }

    public static /* synthetic */ j6.c zzd(zzdyb zzdybVar, zzbom zzbomVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            N.s(zzdybVar.zzj.zza(), zzdrr.SCAR_PRELOADER_PROCESSING_DONE.zza());
        }
        return zzbomVar.zzb(jSONObject);
    }

    public static /* synthetic */ String zzf(zzdyb zzdybVar, zzead zzeadVar) throws zzehf {
        zzdybVar.zzi(zzdrr.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i7 = 0;
        int i9 = -1;
        while (true) {
            try {
                if (i7 >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzht)).intValue()) {
                    throw new zzehf(1, "Received HTTP error code from ad server:" + i9);
                }
                zzeae zzeaeVarZzb = new zzeaf(zzdybVar.zzc, zzdybVar.zzd.afmaVersion, zzdybVar.zzq, Binder.getCallingUid()).zza(zzeadVar);
                int i10 = zzeaeVarZzb.zza;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhu)).booleanValue()) {
                    zzdybVar.zzj.zzd("fr", String.valueOf(i7));
                }
                if (i10 == 200) {
                    zzdybVar.zzi(zzdrr.RENDERING_ADSTRING_TYPE2_FETCH_END);
                    return zzeaeVarZzb.zzc;
                }
                i7++;
                i9 = i10;
            } catch (Exception e2) {
                throw new zzehf(1, e2.getMessage() == null ? "Fetch failed." : e2.getMessage(), e2);
            }
        }
    }

    private final j6.c zzg(@Nullable String str, final String str2) {
        j6.c cVarZzh;
        String str3 = "";
        if (TextUtils.isEmpty(str)) {
            return zzgdn.zzg(new zzehf(15, "Invalid ad string."));
        }
        Context context = this.zzc;
        zzfhj zzfhjVarZza = zzfhi.zza(context, 11);
        zzfhjVarZza.zzi();
        zzbow zzbowVarZza = com.google.android.gms.ads.internal.zzv.zzg().zza(context, this.zzd, this.zzb.zzy());
        zzboq zzboqVar = zzbot.zza;
        final zzbom zzbomVarZza = zzbowVarZza.zza("google.afma.response.normalize", zzboqVar, zzboqVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhp)).booleanValue()) {
            try {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.zzn = jSONObject.optString("fetch_url", "");
                    this.zzo = com.google.android.gms.ads.internal.util.zzbs.zzc(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
                } catch (JSONException unused) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Invalid ad response.");
                }
            } catch (JSONException unused2) {
            }
            String string = this.zzn;
            final List list = this.zzo;
            if (TextUtils.isEmpty(string)) {
                cVarZzh = zzgdn.zzh(str);
                this.zzj.zzd("sst", "1");
            } else {
                this.zzj.zzd("sst", "2");
                String str4 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhr);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhq)).booleanValue()) {
                    List listZzf = zzfwe.zzc(zza).zzf(string);
                    if (listZzf.size() < 2) {
                        cVarZzh = zzgdn.zzg(new zzehf(1, "Invalid fetch URL."));
                    } else {
                        str3 = (String) listZzf.get(1);
                        com.google.android.gms.ads.internal.zzv.zzr();
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        final zzead zzeadVar = new zzead(string, 60000, new HashMap(), str3.getBytes(StandardCharsets.UTF_8), str4, false);
                        cVarZzh = (zzgde) zzgdn.zzf((zzgde) zzgdn.zzo(zzgde.zzw(zzcaf.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdxy
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return zzdyb.zzf(this.zza, zzeadVar);
                            }
                        })), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhs)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdxz
                            @Override // com.google.android.gms.internal.ads.zzgcu
                            public final j6.c zza(Object obj) {
                                return zzdyb.zzb(this.zza, list, (Exception) obj);
                            }
                        }, this.zzf);
                    }
                } else {
                    final zzead zzeadVar2 = new zzead(string, 60000, new HashMap(), str3.getBytes(StandardCharsets.UTF_8), str4, false);
                    cVarZzh = (zzgde) zzgdn.zzf((zzgde) zzgdn.zzo(zzgde.zzw(zzcaf.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdxy
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return zzdyb.zzf(this.zza, zzeadVar2);
                        }
                    })), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhs)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdxz
                        @Override // com.google.android.gms.internal.ads.zzgcu
                        public final j6.c zza(Object obj) {
                            return zzdyb.zzb(this.zza, list, (Exception) obj);
                        }
                    }, this.zzf);
                }
            }
        } else {
            cVarZzh = zzgdn.zzh(str);
            this.zzj.zzd("sst", "1");
        }
        zzgcu zzgcuVar = new zzgcu(this) { // from class: com.google.android.gms.internal.ads.zzdxv
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) throws JSONException {
                String str5 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str6 = str2;
                try {
                    jSONObject4.put(IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, new JSONObject());
                    jSONObject4.put(TtmlNode.TAG_BODY, str5);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str6));
                    jSONObject2.put(AdActivity.REQUEST_KEY_EXTRA, jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return zzgdn.zzh(jSONObject2);
                } catch (JSONException e2) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e2.getCause())));
                }
            }
        };
        Executor executor = this.zzf;
        j6.c cVarZzn = zzgdn.zzn(zzgdn.zzn(zzgdn.zzn(cVarZzh, zzgcuVar, executor), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdxw
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzdyb.zzd(this.zza, zzbomVarZza, (JSONObject) obj);
            }
        }, executor), new zzgcu() { // from class: com.google.android.gms.internal.ads.zzdxx
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzdyb.zzc(this.zza, (JSONObject) obj);
            }
        }, executor);
        zzfht.zza(cVarZzn, this.zzi, zzfhjVarZza);
        zzgdn.zzr(cVarZzn, new zzdya(this), zzcaf.zzg);
        return cVarZzn;
    }

    private final String zzh(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzh));
            }
            return jSONObject.toString();
        } catch (JSONException e2) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e2.toString());
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
            return str;
        }
    }

    private final void zzi(zzdrr zzdrrVar) {
        Bundle bundleZza = this.zzj.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhu)).booleanValue()) {
            N.s(bundleZza, zzdrrVar.zza());
        }
    }

    private static final String zzj(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01e8 A[Catch: all -> 0x00da, TryCatch #5 {all -> 0x00da, blocks: (B:21:0x0078, B:23:0x0096, B:25:0x009c, B:27:0x00a9, B:29:0x00c3, B:33:0x00f3, B:36:0x00ff, B:38:0x0107, B:40:0x010d, B:44:0x0116, B:55:0x0150, B:47:0x0128, B:54:0x0139, B:57:0x0155, B:32:0x00dd, B:58:0x016b, B:65:0x0184, B:68:0x018c, B:72:0x01b0, B:74:0x01c5, B:78:0x01e8, B:80:0x01fd, B:83:0x0211, B:85:0x0217, B:86:0x0224, B:88:0x0226, B:91:0x022f, B:90:0x022c, B:79:0x01f2, B:75:0x01d8, B:71:0x019a, B:62:0x0174, B:63:0x0179), top: B:121:0x0078, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f2 A[Catch: all -> 0x00da, TryCatch #5 {all -> 0x00da, blocks: (B:21:0x0078, B:23:0x0096, B:25:0x009c, B:27:0x00a9, B:29:0x00c3, B:33:0x00f3, B:36:0x00ff, B:38:0x0107, B:40:0x010d, B:44:0x0116, B:55:0x0150, B:47:0x0128, B:54:0x0139, B:57:0x0155, B:32:0x00dd, B:58:0x016b, B:65:0x0184, B:68:0x018c, B:72:0x01b0, B:74:0x01c5, B:78:0x01e8, B:80:0x01fd, B:83:0x0211, B:85:0x0217, B:86:0x0224, B:88:0x0226, B:91:0x022f, B:90:0x022c, B:79:0x01f2, B:75:0x01d8, B:71:0x019a, B:62:0x0174, B:63:0x0179), top: B:121:0x0078, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022c A[Catch: all -> 0x00da, TryCatch #5 {all -> 0x00da, blocks: (B:21:0x0078, B:23:0x0096, B:25:0x009c, B:27:0x00a9, B:29:0x00c3, B:33:0x00f3, B:36:0x00ff, B:38:0x0107, B:40:0x010d, B:44:0x0116, B:55:0x0150, B:47:0x0128, B:54:0x0139, B:57:0x0155, B:32:0x00dd, B:58:0x016b, B:65:0x0184, B:68:0x018c, B:72:0x01b0, B:74:0x01c5, B:78:0x01e8, B:80:0x01fd, B:83:0x0211, B:85:0x0217, B:86:0x0224, B:88:0x0226, B:91:0x022f, B:90:0x022c, B:79:0x01f2, B:75:0x01d8, B:71:0x019a, B:62:0x0174, B:63:0x0179), top: B:121:0x0078, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j6.c zze() {
        /*
            Method dump skipped, instruction units count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdyb.zze():j6.c");
    }
}
