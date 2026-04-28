package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbke {
    public static final zzbkf zza = new zzbkf() { // from class: com.google.android.gms.internal.ads.zzbjc
        @Override // com.google.android.gms.internal.ads.zzbkf
        public final void zza(Object obj, Map map) {
            zzcgn zzcgnVar = (zzcgn) obj;
            zzbkf zzbkfVar = zzbke.zza;
            String str = (String) map.get("urls");
            if (TextUtils.isEmpty(str)) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(",");
            HashMap map2 = new HashMap();
            PackageManager packageManager = zzcgnVar.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                Boolean boolValueOf = Boolean.valueOf(packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) != null);
                map2.put(str2, boolValueOf);
                com.google.android.gms.ads.internal.util.zze.zza("/canOpenURLs;" + str2 + ";" + boolValueOf);
            }
            ((zzbna) zzcgnVar).zzd("openableURLs", map2);
        }
    };
    public static final zzbkf zzb = new zzbkf() { // from class: com.google.android.gms.internal.ads.zzbje
        @Override // com.google.android.gms.internal.ads.zzbkf
        public final void zza(Object obj, Map map) {
            zzcgn zzcgnVar = (zzcgn) obj;
            zzbkf zzbkfVar = zzbke.zza;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziE)).booleanValue()) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("canOpenAppGmsgHandler disabled.");
                return;
            }
            String str = (String) map.get(CampaignEx.JSON_KEY_PACKAGE_NAME);
            if (TextUtils.isEmpty(str)) {
                int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Package name missing in canOpenApp GMSG.");
                return;
            }
            HashMap map2 = new HashMap();
            Boolean boolValueOf = Boolean.valueOf(zzcgnVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
            map2.put(str, boolValueOf);
            com.google.android.gms.ads.internal.util.zze.zza("/canOpenApp;" + str + ";" + boolValueOf);
            ((zzbna) zzcgnVar).zzd("openableApp", map2);
        }
    };
    public static final zzbkf zzc = new zzbkf() { // from class: com.google.android.gms.internal.ads.zzbjh
        @Override // com.google.android.gms.internal.ads.zzbkf
        public final void zza(Object obj, Map map) {
            zzbke.zzb((zzcgn) obj, map);
        }
    };
    public static final zzbkf zzd = new zzbjw();
    public static final zzbkf zze = new zzbjx();
    public static final zzbkf zzf = new zzbkf() { // from class: com.google.android.gms.internal.ads.zzbji
        @Override // com.google.android.gms.internal.ads.zzbkf
        public final void zza(Object obj, Map map) {
            zzcgn zzcgnVar = (zzcgn) obj;
            zzbkf zzbkfVar = zzbke.zza;
            String str = (String) map.get(t.f21492i);
            if (str == null) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from httpTrack GMSG.");
            } else {
                zzcex zzcexVar = (zzcex) zzcgnVar;
                new com.google.android.gms.ads.internal.util.zzbw(zzcgnVar.getContext(), ((zzcgu) zzcgnVar).zzm().afmaVersion, str, null, zzcexVar.zzD() != null ? zzcexVar.zzD().zzax : null).zzb();
            }
        }
    };
    public static final zzbkf zzg = new zzbjy();
    public static final zzbkf zzh = new zzbjz();
    public static final zzbkf zzi = new zzbkf() { // from class: com.google.android.gms.internal.ads.zzbjf
        @Override // com.google.android.gms.internal.ads.zzbkf
        public final void zza(Object obj, Map map) {
            zzcgt zzcgtVar = (zzcgt) obj;
            zzbkf zzbkfVar = zzbke.zza;
            String str = (String) map.get("tx");
            String str2 = (String) map.get("ty");
            String str3 = (String) map.get("td");
            try {
                int i7 = Integer.parseInt(str);
                int i9 = Integer.parseInt(str2);
                int i10 = Integer.parseInt(str3);
                zzavu zzavuVarZzI = zzcgtVar.zzI();
                if (zzavuVarZzI != null) {
                    zzavuVarZzI.zzc().zzl(i7, i9, i10);
                }
            } catch (NumberFormatException unused) {
                int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not parse touch parameters from gmsg.");
            }
        }
    };
    public static final zzbkf zzj = new zzbka();
    public static final zzbkf zzk = new zzbkb();
    public static final zzbkf zzl = new zzcdb();
    public static final zzbkf zzm = new zzcdc();
    public static final zzbkf zzn = new zzbiy();
    public static final zzbkv zzo = new zzbkv();
    public static final zzbkf zzp = new zzbkc();
    public static final zzbkf zzq = new zzbkd();
    public static final zzbkf zzr = new zzbjj();
    public static final zzbkf zzs = new zzbjk();
    public static final zzbkf zzt = new zzbjl();
    public static final zzbkf zzu = new zzbjm();
    public static final zzbkf zzv = new zzbjn();
    public static final zzbkf zzw = new zzbjo();
    public static final zzbkf zzx = new zzbjp();
    public static final zzbkf zzy = new zzbjq();
    public static final zzbkf zzz = new zzbjr();
    public static final zzbkf zzA = new zzbjs();
    public static final zzbkf zzB = new zzbju();
    public static final zzbkf zzC = new zzbjv();

    public static j6.c zza(zzcfg zzcfgVar, String str) {
        Uri uriZza = Uri.parse(str);
        try {
            zzavu zzavuVarZzI = zzcfgVar.zzI();
            zzfda zzfdaVarZzS = zzcfgVar.zzS();
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmu)).booleanValue() || zzfdaVarZzS == null) {
                if (zzavuVarZzI != null && zzavuVarZzI.zzf(uriZza)) {
                    uriZza = zzavuVarZzI.zza(uriZza, zzcfgVar.getContext(), zzcfgVar.zzF(), zzcfgVar.zzi());
                }
            } else if (zzavuVarZzI != null && zzavuVarZzI.zzf(uriZza)) {
                uriZza = zzfdaVarZzS.zza(uriZza, zzcfgVar.getContext(), zzcfgVar.zzF(), zzcfgVar.zzi());
            }
        } catch (zzavv unused) {
            String strConcat = "Unable to append parameter to URL: ".concat(str);
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
        }
        Map map = new HashMap();
        if (zzcfgVar.zzD() != null) {
            map = zzcfgVar.zzD().zzaw;
        }
        final String strZzb = zzbyq.zzb(uriZza, zzcfgVar.getContext(), map);
        long jLongValue = ((Long) zzbfd.zze.zze()).longValue();
        if (jLongValue <= 0 || jLongValue > 252530000) {
            return zzgdn.zzh(strZzb);
        }
        zzgde zzgdeVarZzw = zzgde.zzw(zzcfgVar.zzT());
        zzfve zzfveVar = new zzfve() { // from class: com.google.android.gms.internal.ads.zzbiz
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzbkf zzbkfVar = zzbke.zza;
                if (!((Boolean) zzbfd.zzi.zze()).booleanValue()) {
                    return "failure_click_attok";
                }
                com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "prepareClickUrl.attestation1");
                return "failure_click_attok";
            }
        };
        zzgdy zzgdyVar = zzcaf.zzg;
        return (zzgde) zzgdn.zze((zzgde) zzgdn.zzm((zzgde) zzgdn.zze(zzgdeVarZzw, Throwable.class, zzfveVar, zzgdyVar), new zzfve() { // from class: com.google.android.gms.internal.ads.zzbja
            /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
            @Override // com.google.android.gms.internal.ads.zzfve
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object apply(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.String r6 = (java.lang.String) r6
                    com.google.android.gms.internal.ads.zzbkf r0 = com.google.android.gms.internal.ads.zzbke.zza
                    java.lang.String r0 = r1
                    if (r6 != 0) goto L9
                    goto L74
                L9:
                    com.google.android.gms.internal.ads.zzbeo r1 = com.google.android.gms.internal.ads.zzbfd.zzf
                    java.lang.Object r1 = r1.zze()
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L18
                    goto L39
                L18:
                    java.lang.String r1 = ".googleadservices.com"
                    java.lang.String r2 = ".googlesyndication.com"
                    java.lang.String r3 = ".doubleclick.net"
                    java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
                    android.net.Uri r2 = android.net.Uri.parse(r0)
                    java.lang.String r2 = r2.getHost()
                    r3 = 0
                L2b:
                    r4 = 3
                    if (r3 >= r4) goto L74
                    r4 = r1[r3]
                    boolean r4 = r2.endsWith(r4)
                    if (r4 != 0) goto L39
                    int r3 = r3 + 1
                    goto L2b
                L39:
                    com.google.android.gms.internal.ads.zzbeo r1 = com.google.android.gms.internal.ads.zzbfd.zza
                    java.lang.Object r1 = r1.zze()
                    java.lang.String r1 = (java.lang.String) r1
                    com.google.android.gms.internal.ads.zzbeo r2 = com.google.android.gms.internal.ads.zzbfd.zzb
                    java.lang.Object r2 = r2.zze()
                    java.lang.String r2 = (java.lang.String) r2
                    boolean r3 = android.text.TextUtils.isEmpty(r1)
                    if (r3 != 0) goto L53
                    java.lang.String r0 = r0.replace(r1, r6)
                L53:
                    boolean r1 = android.text.TextUtils.isEmpty(r2)
                    if (r1 != 0) goto L74
                    android.net.Uri r1 = android.net.Uri.parse(r0)
                    java.lang.String r3 = r1.getQueryParameter(r2)
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 == 0) goto L74
                    android.net.Uri$Builder r0 = r1.buildUpon()
                    android.net.Uri$Builder r6 = r0.appendQueryParameter(r2, r6)
                    java.lang.String r6 = r6.toString()
                    return r6
                L74:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbja.apply(java.lang.Object):java.lang.Object");
            }
        }, zzgdyVar), Throwable.class, new zzfve() { // from class: com.google.android.gms.internal.ads.zzbjb
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzbkf zzbkfVar = zzbke.zza;
                if (((Boolean) zzbfd.zzi.zze()).booleanValue()) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "prepareClickUrl.attestation2");
                }
                return strZzb;
            }
        }, zzgdyVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void zzb(com.google.android.gms.internal.ads.zzcgn r16, java.util.Map r17) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbke.zzb(com.google.android.gms.internal.ads.zzcgn, java.util.Map):void");
    }

    public static void zzc(Map map, zzded zzdedVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzlh)).booleanValue() && map.containsKey(SRStrategy.KEY_SR_STRATEGY_CONFIG) && ((String) map.get(SRStrategy.KEY_SR_STRATEGY_CONFIG)).equals("1") && zzdedVar != null) {
            zzdedVar.zzdf();
        }
    }
}
