package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxv implements zzbya {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = Collections.synchronizedList(new ArrayList());
    boolean zza;
    private final zzhdk zzd;
    private final LinkedHashMap zze;
    private final Context zzh;
    private final zzbxx zzi;
    private final List zzf = new ArrayList();
    private final List zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzbxv(Context context, VersionInfoParcel versionInfoParcel, zzbxx zzbxxVar, @Nullable String str, zzbxw zzbxwVar) {
        Preconditions.checkNotNull(zzbxxVar, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzi = zzbxxVar;
        Iterator it = zzbxxVar.zze.iterator();
        while (it.hasNext()) {
            this.zzk.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzhdk zzhdkVarZzc = zzhfm.zzc();
        zzhdkVarZzc.zzn(9);
        if (str != null) {
            zzhdkVarZzc.zzj(str);
            zzhdkVarZzc.zzh(str);
        }
        zzhdl zzhdlVarZzc = zzhdm.zzc();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzhdlVarZzc.zza(str2);
        }
        zzhdkVarZzc.zzg((zzhdm) zzhdlVarZzc.zzbr());
        zzhfa zzhfaVarZzc = zzhfb.zzc();
        zzhfaVarZzc.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str3 = versionInfoParcel.afmaVersion;
        if (str3 != null) {
            zzhfaVarZzc.zza(str3);
        }
        long apkVersion = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzhfaVarZzc.zzb(apkVersion);
        }
        zzhdkVarZzc.zzf((zzhfb) zzhfaVarZzc.zzbr());
        this.zzd = zzhdkVarZzc;
    }

    public static /* synthetic */ j6.c zzb(zzbxv zzbxvVar, Map map) {
        int length;
        zzhey zzheyVar;
        j6.c cVarZzm;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        Object obj = zzbxvVar.zzj;
                        synchronized (obj) {
                            try {
                                length = jSONArrayOptJSONArray.length();
                                synchronized (obj) {
                                    zzheyVar = (zzhey) zzbxvVar.zze.get(str);
                                }
                            } finally {
                            }
                        }
                        if (zzheyVar == null) {
                            zzbxz.zza("Cannot find the corresponding resource object for " + str);
                        } else {
                            for (int i7 = 0; i7 < length; i7++) {
                                zzheyVar.zza(jSONArrayOptJSONArray.getJSONObject(i7).getString("threat_type"));
                            }
                            zzbxvVar.zza = (length > 0) | zzbxvVar.zza;
                        }
                    }
                }
            } catch (JSONException e2) {
                if (((Boolean) zzbfm.zza.zze()).booleanValue()) {
                    int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get SafeBrowsing metadata", e2);
                }
                return zzgdn.zzg(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (zzbxvVar.zza) {
            synchronized (zzbxvVar.zzj) {
                zzbxvVar.zzd.zzn(10);
            }
        }
        boolean z3 = zzbxvVar.zza;
        if (!(z3 && zzbxvVar.zzi.zzg) && (!(zzbxvVar.zzm && zzbxvVar.zzi.zzf) && (z3 || !zzbxvVar.zzi.zzd))) {
            return zzgdn.zzh(null);
        }
        synchronized (zzbxvVar.zzj) {
            try {
                Iterator it = zzbxvVar.zze.values().iterator();
                while (it.hasNext()) {
                    zzbxvVar.zzd.zzc((zzhez) ((zzhey) it.next()).zzbr());
                }
                zzhdk zzhdkVar = zzbxvVar.zzd;
                zzhdkVar.zza(zzbxvVar.zzf);
                zzhdkVar.zzb(zzbxvVar.zzg);
                if (zzbxz.zzb()) {
                    StringBuilder sb2 = new StringBuilder("Sending SB report\n  url: " + zzhdkVar.zzl() + "\n  clickUrl: " + zzhdkVar.zzk() + "\n  resources: \n");
                    for (zzhez zzhezVar : zzhdkVar.zzm()) {
                        sb2.append("    [");
                        sb2.append(zzhezVar.zzc());
                        sb2.append("] ");
                        sb2.append(zzhezVar.zzg());
                    }
                    zzbxz.zza(sb2.toString());
                }
                j6.c cVarZzb = new com.google.android.gms.ads.internal.util.zzbo(zzbxvVar.zzh).zzb(1, zzbxvVar.zzi.zzb, null, ((zzhfm) zzhdkVar.zzbr()).zzaV());
                if (zzbxz.zzb()) {
                    cVarZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxs
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10 = zzbxv.zzb;
                            zzbxz.zza("Pinged SB successfully.");
                        }
                    }, zzcaf.zza);
                }
                cVarZzm = zzgdn.zzm(cVarZzb, new zzfve() { // from class: com.google.android.gms.internal.ads.zzbxt
                    @Override // com.google.android.gms.internal.ads.zzfve
                    public final Object apply(Object obj2) {
                        int i10 = zzbxv.zzb;
                        return null;
                    }
                }, zzcaf.zzg);
            } finally {
            }
        }
        return cVarZzm;
    }

    public static /* synthetic */ void zzd(zzbxv zzbxvVar, Bitmap bitmap) {
        zzgxx zzgxxVarZzt = zzgxz.zzt();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzgxxVarZzt);
        synchronized (zzbxvVar.zzj) {
            zzhdk zzhdkVar = zzbxvVar.zzd;
            zzhes zzhesVarZzc = zzheu.zzc();
            zzhesVarZzc.zza(zzgxxVarZzt.zzb());
            zzhesVarZzc.zzb("image/png");
            zzhesVarZzc.zzc(2);
            zzhdkVar.zzi((zzheu) zzhesVarZzc.zzbr());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbya
    public final zzbxx zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzbya
    public final void zze(String str, Map map, int i7) {
        synchronized (this.zzj) {
            if (i7 == 3) {
                try {
                    this.zzm = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            LinkedHashMap linkedHashMap = this.zze;
            if (linkedHashMap.containsKey(str)) {
                if (i7 == 3) {
                    ((zzhey) linkedHashMap.get(str)).zze(4);
                }
                return;
            }
            zzhey zzheyVarZzd = zzhez.zzd();
            int iZza = zzhex.zza(i7);
            if (iZza != 0) {
                zzheyVarZzd.zze(iZza);
            }
            zzheyVarZzd.zzb(linkedHashMap.size());
            zzheyVarZzd.zzd(str);
            zzhdx zzhdxVarZzc = zzhea.zzc();
            if (!this.zzk.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.zzk.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zzhdv zzhdvVarZzc = zzhdw.zzc();
                        zzhdvVarZzc.zza(zzgxz.zzw(str2));
                        zzhdvVarZzc.zzb(zzgxz.zzw(str3));
                        zzhdxVarZzc.zza((zzhdw) zzhdvVarZzc.zzbr());
                    }
                }
            }
            zzheyVarZzd.zzc((zzhea) zzhdxVarZzc.zzbr());
            linkedHashMap.put(str, zzheyVarZzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbya
    public final void zzf() {
        synchronized (this.zzj) {
            this.zze.keySet();
            j6.c cVarZzh = zzgdn.zzh(Collections.emptyMap());
            zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzbxq
                @Override // com.google.android.gms.internal.ads.zzgcu
                public final j6.c zza(Object obj) {
                    return zzbxv.zzb(this.zza, (Map) obj);
                }
            };
            zzgdy zzgdyVar = zzcaf.zzg;
            j6.c cVarZzn = zzgdn.zzn(cVarZzh, zzgcuVar, zzgdyVar);
            j6.c cVarZzo = zzgdn.zzo(cVarZzn, 10L, TimeUnit.SECONDS, zzcaf.zzd);
            zzgdn.zzr(cVarZzn, new zzbxu(this, cVarZzo), zzgdyVar);
            zzc.add(cVarZzo);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbya
    public final void zzg(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.zzi.zzc && !this.zzl) {
            com.google.android.gms.ads.internal.zzv.zzr();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e2) {
                        e = e2;
                        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e10) {
                    e = e10;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzj("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e11) {
                        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Fail to capture the webview", e11);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzbxz.zza("Failed to capture the webview bitmap.");
            } else {
                this.zzl = true;
                com.google.android.gms.ads.internal.util.zzs.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxr
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbxv.zzd(this.zza, bitmap);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbya
    public final void zzh(String str) {
        synchronized (this.zzj) {
            try {
                if (str == null) {
                    this.zzd.zzd();
                } else {
                    this.zzd.zze(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbya
    public final boolean zzi() {
        return PlatformVersion.isAtLeastKitKat() && this.zzi.zzc && !this.zzl;
    }
}
