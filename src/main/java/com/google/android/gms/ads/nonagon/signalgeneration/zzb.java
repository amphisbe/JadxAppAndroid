package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbze;
import com.google.android.gms.internal.ads.zzdrr;
import com.google.android.gms.internal.ads.zzfsa;
import com.google.android.gms.internal.ads.zzfse;
import com.google.android.gms.internal.ads.zzfsf;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {
    private final Context zza;
    private final zzd zzb;
    private final long zzc;
    private final ScheduledExecutorService zzd;

    @Nullable
    private final PackageInfo zze;

    public zzb(Context context, long j, @Nullable PackageInfo packageInfo, zzd zzdVar, ScheduledExecutorService scheduledExecutorService) {
        this.zza = context;
        this.zzc = j;
        this.zze = packageInfo;
        this.zzb = zzdVar;
        this.zzd = scheduledExecutorService;
    }

    public static String zzb(@Nullable String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = str.toCharArray();
        for (int i7 = 0; i7 < charArray.length; i7++) {
            charArray[i7] = (char) (charArray[i7] ^ "f8L7o2HxjA4p9Z1nQw3E5r6T8yU2iCv0B9kM4sD1f7G3hJ5lK2z0X9cW8vQ6b5N3m1Rg8F2o0Lp7A1e9I4u3Y2t0H8x6W5v4Z1n9Q2w7E3r5T8y6U1i0C9vB8k7M4s3D1f2G0h9J5l8K4z7X3cW2v1Q0b9N8m6A5r4F3o2Lp1E0u9I8y7Y6t5H4x3W2v1Z0n9Q8w7E6r5T4y3U2i1C0v9B8k7M6s5D4f3G2h1J0l9K8z7X6cW5v4Q3b2N1m0Rg9F8o7Lp6A5e4I3u2Y1t0H8x7W6v5Z4n3Q2w1E0r9T8y7U6i5C4v3B2k1M0s9D8f7G6h5J4l3K2z1X0cW9v8Q7b6N5m4A3r2F1o0Lp9E8u7I6y5T4h3W2v1Z0n0Q9w8E7r6T5y4U3i2C1v0B9k8M7s6D5f4G3h2J1l0K9z8X7cW6v5Q4b3N2m1R0g9F8o7L6p5A4e3I2u1Y0t9H8x7W6v5Z4n3Q2w1E0r9T8y7U6i5C4v3B2k1M0s9D8f7G6h5J4l3K2z1X0cW9v8Q7b6N5m4A3r2F1o0Lp9E8u7I6y5T4h3W2".charAt(i7 % MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION));
        }
        return new String(charArray);
    }

    public static /* synthetic */ void zzc(zzb zzbVar, String str, zzau zzauVar, zzbze zzbzeVar) {
        if (zzbVar.zzb.zzj(str) || zzbVar.zze()) {
            return;
        }
        zzauVar.zzf(ObjectWrapper.wrap(zzbVar.zza), zzbzeVar, null);
    }

    private final boolean zze() {
        return this.zzb.zzf().size() >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhS)).intValue();
    }

    private static final void zzf(Bundle bundle, zzdrr zzdrrVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhT)).booleanValue()) {
            N.s(bundle, zzdrrVar.zza());
        }
    }

    private static final void zzg(Bundle bundle, int i7) {
        bundle.putBoolean("sod_h", false);
        bundle.putInt("cmr", i7 - 1);
    }

    @Nullable
    public final zzbk zza(zzbze zzbzeVar, final zzau zzauVar, Bundle bundle) {
        long j;
        zzf(bundle, zzdrr.SIGNAL_ON_DISK_VALIDATION_START);
        if (com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN()) {
            this.zzb.zzg();
            zzg(bundle, 7);
        } else {
            PackageInfo packageInfo = this.zze;
            if (packageInfo != null) {
                zzd zzdVar = this.zzb;
                Context context = this.zza;
                String strZze = zzdVar.zze();
                int iZzb = zzdVar.zzb();
                String strZzd = zzdVar.zzd();
                int iZza = zzdVar.zza();
                if (TextUtils.equals(context.getApplicationInfo().packageName, strZze) && iZzb == packageInfo.versionCode && TextUtils.equals(Build.MODEL, strZzd) && iZza == Build.VERSION.SDK_INT) {
                    for (Map.Entry entry : zzdVar.zzf().entrySet()) {
                        try {
                            j = new JSONObject((String) entry.getValue()).getLong("ts_ms");
                        } catch (IOException | JSONException unused) {
                        }
                        if (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - j <= ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhR)).longValue()) {
                            zzfsa zzfsaVarZzh = zzfse.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdz)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                            zzfsa zzfsaVarZzh2 = zzfsf.zzi(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzdA)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                            if ((zzfsaVarZzh.zza() == -1 || zzfsaVarZzh.zza() <= j) && (zzfsaVarZzh2.zza() == -1 || zzfsaVarZzh2.zza() <= j)) {
                            }
                        }
                        zzdVar.zzc((String) entry.getKey());
                    }
                } else {
                    zzdVar.zzg();
                    zzdVar.zzi(context.getApplicationInfo().packageName, packageInfo.versionCode, Build.MODEL, Build.VERSION.SDK_INT);
                }
                zzf(bundle, zzdrr.SIGNAL_ON_DISK_VALIDATION_END);
                if (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - this.zzc > ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhO)).longValue()) {
                    zzg(bundle, 2);
                    return null;
                }
                zzf(bundle, zzdrr.SIGNAL_ON_DISK_CACHE_KEY_START);
                String str = zzbzeVar.zza;
                String str2 = zzbzeVar.zzb;
                com.google.android.gms.ads.internal.client.zzm zzmVar = zzbzeVar.zzd;
                final String strZzl = com.google.android.gms.ads.internal.util.client.zzf.zzl(str + str2 + zzmVar.zzn.toString() + zzmVar.zzc.toString() + zzmVar.zzi + zzmVar.zzp + String.valueOf(zzmVar.zzo));
                if (TextUtils.isEmpty(strZzl)) {
                    zzg(bundle, 3);
                    return null;
                }
                zzf(bundle, zzdrr.SIGNAL_ON_DISK_CACHE_KEY_END);
                zzf(bundle, zzdrr.SIGNAL_ON_DISK_READ_AND_REMOVE_START);
                String strZzc = this.zzb.zzc(strZzl);
                zzf(bundle, zzdrr.SIGNAL_ON_DISK_READ_AND_REMOVE_END);
                if (!zze()) {
                    final zzbze zzbzeVar2 = new zzbze(str, str2, zzbzeVar.zzc, zzmVar, 2, strZzl);
                    this.zzd.schedule(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zza
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzb.zzc(this.zza, strZzl, zzauVar, zzbzeVar2);
                        }
                    }, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzhQ)).longValue(), TimeUnit.MILLISECONDS);
                }
                if (TextUtils.isEmpty(strZzc)) {
                    zzg(bundle, 4);
                    return null;
                }
                zzf(bundle, zzdrr.SIGNAL_ON_DISK_DECODE_START);
                try {
                    JSONObject jSONObject = new JSONObject(strZzc);
                    String string = jSONObject.getString(IVideoEventLogger.FEATURE_KEY_SR);
                    if (TextUtils.isEmpty(string)) {
                        zzg(bundle, 8);
                        return null;
                    }
                    String string2 = jSONObject.getString("rs");
                    if (TextUtils.isEmpty(string2)) {
                        zzg(bundle, 9);
                        return null;
                    }
                    String strZzb = zzb(new String(Base64.decode(string2, 10), StandardCharsets.UTF_8));
                    zzf(bundle, zzdrr.SIGNAL_ON_DISK_DECODE_END);
                    try {
                        zzbk zzbkVar = new zzbk(new JsonReader(new StringReader(string)), null);
                        zzbkVar.zzc = strZzb;
                        zzbkVar.zze = bundle;
                        bundle.putBoolean("sod_h", true);
                        return zzbkVar;
                    } catch (IOException e2) {
                        zzg(bundle, 6);
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "DiskCachingManager.getSignalResponse");
                        return null;
                    }
                } catch (JSONException e10) {
                    zzg(bundle, 5);
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e10, "DiskCachingManager.getSignalResponse");
                    return null;
                }
            }
            this.zzb.zzg();
            zzg(bundle, 10);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzd(@androidx.annotation.Nullable java.lang.String r6, @androidx.annotation.Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbk r7) {
        /*
            r5 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L7a
            boolean r0 = r5.zze()
            if (r0 == 0) goto Ld
            goto L7a
        Ld:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3d
            r1.<init>()     // Catch: org.json.JSONException -> L3d
            java.lang.String r2 = "params"
            java.lang.String r3 = r7.zza     // Catch: org.json.JSONException -> L3d
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L3d
            java.lang.String r2 = "signal_dictionary"
            com.google.android.gms.ads.internal.util.client.zzf r3 = com.google.android.gms.ads.internal.client.zzbb.zzb()     // Catch: org.json.JSONException -> L3d
            android.os.Bundle r4 = r7.zzf     // Catch: org.json.JSONException -> L3d
            org.json.JSONObject r3 = r3.zzn(r4)     // Catch: org.json.JSONException -> L3d
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L3d
            java.lang.String r2 = "sr"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L3d
            java.lang.String r7 = r7.zzc     // Catch: org.json.JSONException -> L3d
            boolean r1 = android.text.TextUtils.isEmpty(r7)     // Catch: org.json.JSONException -> L3d
            if (r1 == 0) goto L3f
            java.lang.String r7 = ""
            goto L6f
        L3d:
            r7 = move-exception
            goto L62
        L3f:
            java.lang.String r7 = zzb(r7)     // Catch: org.json.JSONException -> L3d
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: org.json.JSONException -> L3d
            byte[] r7 = r7.getBytes(r1)     // Catch: org.json.JSONException -> L3d
            r1 = 10
            java.lang.String r7 = android.util.Base64.encodeToString(r7, r1)     // Catch: org.json.JSONException -> L3d
            java.lang.String r1 = "rs"
            r0.put(r1, r7)     // Catch: org.json.JSONException -> L3d
            java.lang.String r7 = "ts_ms"
            com.google.android.gms.common.util.Clock r1 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch: org.json.JSONException -> L3d
            long r1 = r1.currentTimeMillis()     // Catch: org.json.JSONException -> L3d
            r0.put(r7, r1)     // Catch: org.json.JSONException -> L3d
            goto L6b
        L62:
            java.lang.String r1 = "DiskCachingManager.createStringToWrite"
            com.google.android.gms.internal.ads.zzbzs r2 = com.google.android.gms.ads.internal.zzv.zzp()
            r2.zzw(r7, r1)
        L6b:
            java.lang.String r7 = r0.toString()
        L6f:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7a
            com.google.android.gms.ads.nonagon.signalgeneration.zzd r0 = r5.zzb
            r0.zzh(r6, r7)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.zzb.zzd(java.lang.String, com.google.android.gms.ads.nonagon.signalgeneration.zzbk):void");
    }
}
