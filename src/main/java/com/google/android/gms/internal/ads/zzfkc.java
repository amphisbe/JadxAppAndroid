package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkc {
    private final Map zza;
    private final zzfle zzb;
    private final zzfkl zzc;
    private final Clock zzd;

    public zzfkc(zzfle zzfleVar, zzfkl zzfklVar, Context context, Clock clock) {
        HashMap map = new HashMap();
        this.zza = map;
        map.put(AdFormat.APP_OPEN_AD, new HashMap());
        map.put(AdFormat.INTERSTITIAL, new HashMap());
        map.put(AdFormat.REWARDED, new HashMap());
        this.zzb = zzfleVar;
        this.zzc = zzfklVar;
        this.zzd = clock;
    }

    @Nullable
    private final synchronized Object zzk(Class cls, AdFormat adFormat, String str) {
        zzfkl zzfklVar = this.zzc;
        Clock clock = this.zzd;
        zzfklVar.zzg(clock.currentTimeMillis(), "2");
        Map map = this.zza;
        if (!map.containsKey(adFormat)) {
            return null;
        }
        zzfld zzfldVar = (zzfld) ((Map) map.get(adFormat)).get(str);
        if (zzfldVar != null && adFormat.equals(zzfldVar.zze())) {
            zzfkr zzfkrVar = new zzfkr(zzfldVar.zze.zza, zzfldVar.zze());
            zzfkrVar.zzb(str);
            zzfkt zzfktVar = new zzfkt(zzfkrVar, null);
            zzfklVar.zzl(clock.currentTimeMillis(), zzfktVar, zzfldVar.zze.zzd, zzfldVar.zzd(), "2");
            try {
                String strZzo = zzfldVar.zzo();
                Object objZzk = zzfldVar.zzk();
                Object objCast = objZzk == null ? null : cls.cast(objZzk);
                if (objCast != null) {
                    zzfklVar.zzm(clock.currentTimeMillis(), zzfldVar.zze.zzd, zzfldVar.zzd(), strZzo, zzfktVar, "2");
                }
                return objCast;
            } catch (ClassCastException e2) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "PreloadAdManager.pollAd");
                com.google.android.gms.ads.internal.util.zze.zzb("Unable to cast ad to the requested type:".concat(cls.getName()), e2);
                return null;
            }
        }
        return null;
    }

    private final synchronized boolean zzl(AdFormat adFormat) {
        int size;
        int iOrdinal;
        try {
            Map map = this.zza;
            size = map.containsKey(adFormat) ? ((Map) map.get(adFormat)).size() : 0;
            iOrdinal = adFormat.ordinal();
        } finally {
        }
        return size < (iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 5 ? 0 : Math.max(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeO)).intValue(), 1) : Math.max(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeN)).intValue(), 1) : Math.max(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeM)).intValue(), 1));
    }

    public final synchronized int zza(AdFormat adFormat, String str) {
        Map map = this.zza;
        int iZzd = 0;
        if (!map.containsKey(adFormat)) {
            return 0;
        }
        zzfld zzfldVar = (zzfld) ((Map) map.get(adFormat)).get(str);
        if (zzfldVar != null) {
            iZzd = zzfldVar.zzd();
        }
        this.zzc.zzf(iZzd, this.zzd.currentTimeMillis(), str, zzfldVar == null ? null : zzfldVar.zze.zza, adFormat, zzfldVar == null ? -1 : zzfldVar.zze.zzd);
        return iZzd;
    }

    @Nullable
    public final synchronized zzbaw zzb(String str) {
        return (zzbaw) zzk(zzbaw.class, AdFormat.APP_OPEN_AD, str);
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzbx zzc(String str) {
        return (com.google.android.gms.ads.internal.client.zzbx) zzk(com.google.android.gms.ads.internal.client.zzbx.class, AdFormat.INTERSTITIAL, str);
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzfv zzd(AdFormat adFormat, String str) {
        Map map = this.zza;
        if (map.containsKey(adFormat)) {
            zzfld zzfldVar = (zzfld) ((Map) map.get(adFormat)).get(str);
            this.zzc.zzd(this.zzd.currentTimeMillis(), str, zzfldVar == null ? null : zzfldVar.zze.zza, adFormat, zzfldVar == null ? -1 : zzfldVar.zze.zzd, zzfldVar != null ? zzfldVar.zzd() : -1);
            if (zzfldVar != null) {
                return zzfldVar.zze;
            }
        }
        return null;
    }

    @Nullable
    public final synchronized zzbwv zze(String str) {
        return (zzbwv) zzk(zzbwv.class, AdFormat.REWARDED, str);
    }

    public final synchronized Map zzf(int i7) {
        try {
            HashMap map = new HashMap();
            AdFormat adFormat = AdFormat.getAdFormat(i7);
            if (adFormat != null) {
                Map map2 = this.zza;
                if (map2.containsKey(adFormat)) {
                    for (zzfld zzfldVar : ((Map) map2.get(adFormat)).values()) {
                        map.put(zzfldVar.zzn(), zzfldVar.zze);
                    }
                    this.zzc.zze(adFormat, this.zzd.currentTimeMillis(), map.size());
                    return map;
                }
            }
            return map;
        } finally {
        }
    }

    public final synchronized void zzg(int i7) {
        try {
            AdFormat adFormat = AdFormat.getAdFormat(i7);
            if (adFormat != null) {
                Map map = this.zza;
                if (map.containsKey(adFormat)) {
                    Map map2 = (Map) map.get(adFormat);
                    int size = map2.size();
                    for (String str : map2.keySet()) {
                        zzfld zzfldVar = (zzfld) map2.get(str);
                        if (zzfldVar != null) {
                            zzfldVar.zzA();
                            zzfldVar.zzv();
                            String strValueOf = String.valueOf(str);
                            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Destroyed ad preloader for preloadId: ".concat(strValueOf));
                        }
                    }
                    map2.clear();
                    String strConcat = "Destroyed all ad preloaders for ad format: ".concat(adFormat.toString());
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
                    this.zzc.zzc(this.zzd.currentTimeMillis(), adFormat, size);
                }
            }
        } finally {
        }
    }

    public final synchronized boolean zzh(AdFormat adFormat, String str) {
        zzfld zzfldVar;
        Map map = this.zza;
        if (map.containsKey(adFormat) && (zzfldVar = (zzfld) ((Map) map.get(adFormat)).get(str)) != null) {
            ((Map) map.get(adFormat)).remove(str);
            zzfldVar.zzA();
            zzfldVar.zzv();
            zzfkl zzfklVar = this.zzc;
            long jCurrentTimeMillis = this.zzd.currentTimeMillis();
            com.google.android.gms.ads.internal.client.zzfv zzfvVar = zzfldVar.zze;
            zzfklVar.zzb(jCurrentTimeMillis, str, zzfvVar.zza, adFormat, zzfvVar.zzd, zzfldVar.zzd());
            return true;
        }
        return false;
    }

    public final synchronized boolean zzi(AdFormat adFormat, String str) {
        zzfkt zzfktVar;
        try {
            Clock clock = this.zzd;
            long jCurrentTimeMillis = clock.currentTimeMillis();
            Map map = this.zza;
            int iZzd = 0;
            if (!map.containsKey(adFormat)) {
                return false;
            }
            zzfld zzfldVar = (zzfld) ((Map) map.get(adFormat)).get(str);
            String strZzo = zzfldVar == null ? null : zzfldVar.zzo();
            boolean z3 = strZzo != null && adFormat.equals(zzfldVar.zze());
            Long lValueOf = z3 ? Long.valueOf(clock.currentTimeMillis()) : null;
            if (zzfldVar == null) {
                zzfktVar = null;
            } else {
                zzfkr zzfkrVar = new zzfkr(zzfldVar.zze.zza, adFormat);
                zzfkrVar.zzb(str);
                zzfktVar = new zzfkt(zzfkrVar, null);
            }
            zzfkl zzfklVar = this.zzc;
            int i7 = zzfldVar == null ? 0 : zzfldVar.zze.zzd;
            if (zzfldVar != null) {
                iZzd = zzfldVar.zzd();
            }
            zzfklVar.zzh(i7, iZzd, jCurrentTimeMillis, lValueOf, strZzo, zzfktVar, "2");
            return z3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean zzj(String str, com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzch zzchVar) {
        zzfld zzfldVarZzb;
        AdFormat adFormat = AdFormat.getAdFormat(zzfvVar.zzb);
        if (adFormat != null) {
            Map map = this.zza;
            if (map.containsKey(adFormat) && !((Map) map.get(adFormat)).containsKey(str) && zzl(adFormat) && (zzfldVarZzb = this.zzb.zzb(str, zzfvVar, zzchVar)) != null) {
                zzfkl zzfklVar = this.zzc;
                zzfldVarZzb.zzz(zzfklVar);
                zzfldVarZzb.zzh();
                ((Map) map.get(adFormat)).put(str, zzfldVarZzb);
                zzfkr zzfkrVar = new zzfkr(zzfvVar.zza, adFormat);
                zzfkrVar.zzb(str);
                zzfklVar.zzp(zzfvVar.zzd, this.zzd.currentTimeMillis(), new zzfkt(zzfkrVar, null), "2");
                return true;
            }
        }
        return false;
    }
}
