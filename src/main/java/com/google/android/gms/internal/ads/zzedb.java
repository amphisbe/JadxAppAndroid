package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedb implements zzedc {
    public static /* synthetic */ zzedh zzc(String str, String str2, String str3, zzedd zzeddVar, String str4, WebView webView, String str5, String str6, zzede zzedeVar) {
        zzfly zzflyVarZza = zzfly.zza("Google", str2);
        zzflx zzflxVarZzp = zzp("javascript");
        zzflq zzflqVarZzn = zzn(zzeddVar.toString());
        zzflx zzflxVar = zzflx.NONE;
        if (zzflxVarZzp == zzflxVar) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzflqVarZzn == null) {
            String strValueOf = String.valueOf(zzeddVar);
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Unable to parse creative type: ".concat(strValueOf));
            return null;
        }
        zzflx zzflxVarZzp2 = zzp(str4);
        if (zzflqVarZzn != zzflq.VIDEO || zzflxVarZzp2 != zzflxVar) {
            zzfln zzflnVarZzb = zzfln.zzb(zzflyVarZza, webView, str5, "");
            return new zzedh(zzfll.zza(zzflm.zza(zzflqVarZzn, zzo(zzedeVar.toString()), zzflxVarZzp, zzflxVarZzp2, true), zzflnVarZzb), zzflnVarZzb);
        }
        String strValueOf2 = String.valueOf(str4);
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf2));
        return null;
    }

    public static /* synthetic */ zzedh zzd(String str, String str2, String str3, String str4, zzedd zzeddVar, WebView webView, String str5, String str6, zzede zzedeVar) {
        zzfly zzflyVarZza = zzfly.zza(str, str2);
        zzflx zzflxVarZzp = zzp("javascript");
        zzflx zzflxVarZzp2 = zzp(str4);
        zzflq zzflqVarZzn = zzn(zzeddVar.toString());
        zzflx zzflxVar = zzflx.NONE;
        if (zzflxVarZzp == zzflxVar) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzflqVarZzn == null) {
            String strValueOf = String.valueOf(zzeddVar);
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Unable to parse creative type: ".concat(strValueOf));
            return null;
        }
        if (zzflqVarZzn != zzflq.VIDEO || zzflxVarZzp2 != zzflxVar) {
            zzfln zzflnVarZzc = zzfln.zzc(zzflyVarZza, webView, str5, "");
            return new zzedh(zzfll.zza(zzflm.zza(zzflqVarZzn, zzo(zzedeVar.toString()), zzflxVarZzp, zzflxVarZzp2, true), zzflnVarZzc), zzflnVarZzc);
        }
        String strValueOf2 = String.valueOf(str4);
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf2));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzflq zzn(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = -382745961(0xffffffffe92fc297, float:-1.3280059E25)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L2a
            r1 = 112202875(0x6b0147b, float:6.6233935E-35)
            if (r0 == r1) goto L20
            r1 = 714893483(0x2a9c68ab, float:2.7783795E-13)
            if (r0 == r1) goto L16
            goto L34
        L16:
            java.lang.String r0 = "nativeDisplay"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L34
            r4 = r3
            goto L35
        L20:
            java.lang.String r0 = "video"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L34
            r4 = r2
            goto L35
        L2a:
            java.lang.String r0 = "htmlDisplay"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L34
            r4 = 0
            goto L35
        L34:
            r4 = -1
        L35:
            if (r4 == 0) goto L43
            if (r4 == r3) goto L40
            if (r4 == r2) goto L3d
            r4 = 0
            return r4
        L3d:
            com.google.android.gms.internal.ads.zzflq r4 = com.google.android.gms.internal.ads.zzflq.VIDEO
            return r4
        L40:
            com.google.android.gms.internal.ads.zzflq r4 = com.google.android.gms.internal.ads.zzflq.NATIVE_DISPLAY
            return r4
        L43:
            com.google.android.gms.internal.ads.zzflq r4 = com.google.android.gms.internal.ads.zzflq.HTML_DISPLAY
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzedb.zzn(java.lang.String):com.google.android.gms.internal.ads.zzflq");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzflt zzo(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = -1104128070(0xffffffffbe3057ba, float:-0.17220965)
            r2 = 1
            r3 = 2
            if (r0 == r1) goto L2a
            r1 = 1318088141(0x4e906dcd, float:1.2115575E9)
            if (r0 == r1) goto L20
            r1 = 1988248512(0x768243c0, float:1.3210405E33)
            if (r0 == r1) goto L16
            goto L34
        L16:
            java.lang.String r0 = "onePixel"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L34
            r4 = r3
            goto L35
        L20:
            java.lang.String r0 = "definedByJavascript"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L34
            r4 = r2
            goto L35
        L2a:
            java.lang.String r0 = "beginToRender"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L34
            r4 = 0
            goto L35
        L34:
            r4 = -1
        L35:
            if (r4 == 0) goto L44
            if (r4 == r2) goto L41
            if (r4 == r3) goto L3e
            com.google.android.gms.internal.ads.zzflt r4 = com.google.android.gms.internal.ads.zzflt.UNSPECIFIED
            goto L46
        L3e:
            com.google.android.gms.internal.ads.zzflt r4 = com.google.android.gms.internal.ads.zzflt.ONE_PIXEL
            goto L46
        L41:
            com.google.android.gms.internal.ads.zzflt r4 = com.google.android.gms.internal.ads.zzflt.DEFINED_BY_JAVASCRIPT
            goto L46
        L44:
            com.google.android.gms.internal.ads.zzflt r4 = com.google.android.gms.internal.ads.zzflt.BEGIN_TO_RENDER
        L46:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzedb.zzo(java.lang.String):com.google.android.gms.internal.ads.zzflt");
    }

    private static zzflx zzp(@Nullable String str) {
        return "native".equals(str) ? zzflx.NATIVE : "javascript".equals(str) ? zzflx.JAVASCRIPT : zzflx.NONE;
    }

    @Nullable
    private static final Object zzq(zzeda zzedaVar) {
        try {
            return zzedaVar.zza();
        } catch (RuntimeException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e2, "omid exception");
            return null;
        }
    }

    private static final void zzr(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e2) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(e2, "omid exception");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    @Nullable
    public final zzedh zza(final String str, final WebView webView, String str2, String str3, @Nullable final String str4, final zzede zzedeVar, final zzedd zzeddVar, @Nullable final String str5) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() || !zzflj.zzb()) {
            return null;
        }
        final String str6 = "javascript";
        final String str7 = "Google";
        final String str8 = "";
        return (zzedh) zzq(new zzeda(str7, str, str6, zzeddVar, str4, webView, str5, str8, zzedeVar) { // from class: com.google.android.gms.internal.ads.zzecq
            public final /* synthetic */ String zzb;
            public final /* synthetic */ zzedd zzd;
            public final /* synthetic */ String zze;
            public final /* synthetic */ WebView zzf;
            public final /* synthetic */ String zzg;
            public final /* synthetic */ zzede zzi;
            public final /* synthetic */ String zza = "Google";
            public final /* synthetic */ String zzc = "javascript";
            public final /* synthetic */ String zzh = "";

            {
                this.zzb = str;
                this.zzd = zzeddVar;
                this.zze = str4;
                this.zzf = webView;
                this.zzg = str5;
                this.zzi = zzedeVar;
            }

            @Override // com.google.android.gms.internal.ads.zzeda
            public final Object zza() {
                return zzedb.zzc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    @Nullable
    public final zzedh zzb(final String str, final WebView webView, String str2, String str3, @Nullable final String str4, final String str5, final zzede zzedeVar, final zzedd zzeddVar, @Nullable final String str6) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() || !zzflj.zzb()) {
            return null;
        }
        final String str7 = "";
        final String str8 = "javascript";
        return (zzedh) zzq(new zzeda(str5, str, str8, str4, zzeddVar, webView, str6, str7, zzedeVar) { // from class: com.google.android.gms.internal.ads.zzect
            public final /* synthetic */ String zza;
            public final /* synthetic */ String zzb;
            public final /* synthetic */ String zzd;
            public final /* synthetic */ zzedd zze;
            public final /* synthetic */ WebView zzf;
            public final /* synthetic */ String zzg;
            public final /* synthetic */ zzede zzi;
            public final /* synthetic */ String zzc = "javascript";
            public final /* synthetic */ String zzh = "";

            {
                this.zzd = str4;
                this.zze = zzeddVar;
                this.zzf = webView;
                this.zzg = str6;
                this.zzi = zzedeVar;
            }

            @Override // com.google.android.gms.internal.ads.zzeda
            public final Object zza() {
                return zzedb.zzd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    @Nullable
    public final zzflw zze(final VersionInfoParcel versionInfoParcel, final WebView webView, boolean z3) {
        final boolean z7 = true;
        return (zzflw) zzq(new zzeda(webView, z7) { // from class: com.google.android.gms.internal.ads.zzecy
            public final /* synthetic */ WebView zzb;

            @Override // com.google.android.gms.internal.ads.zzeda
            public final Object zza() {
                VersionInfoParcel versionInfoParcel2 = this.zza;
                return zzflw.zzb(zzfly.zza("Google", versionInfoParcel2.buddyApkVersion + "." + versionInfoParcel2.clientJarVersion), this.zzb, true);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    @Nullable
    public final String zzf(Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue()) {
            return (String) zzq(new zzeda() { // from class: com.google.android.gms.internal.ads.zzecw
                @Override // com.google.android.gms.internal.ads.zzeda
                public final Object zza() {
                    return "a.1.5.2-google_20241009";
                }
            });
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final void zzg(final zzfll zzfllVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecp
            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() && zzflj.zzb()) {
                    zzfllVar.zzb(view, zzfls.NOT_VISIBLE, "Ad overlay");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final void zzh(final zzflw zzflwVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecv
            @Override // java.lang.Runnable
            public final void run() {
                zzflwVar.zzf(view, zzfls.NOT_VISIBLE, "Ad overlay");
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final void zzi(final zzfll zzfllVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecz
            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() && zzflj.zzb()) {
                    zzfllVar.zzc();
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final void zzj(final zzfll zzfllVar, final View view) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecr
            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() && zzflj.zzb()) {
                    zzfllVar.zzd(view);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final void zzk(final zzfll zzfllVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue() && zzflj.zzb()) {
            Objects.requireNonNull(zzfllVar);
            zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecs
                @Override // java.lang.Runnable
                public final void run() {
                    zzfllVar.zze();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final boolean zzl(final Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfz)).booleanValue()) {
            Boolean bool = (Boolean) zzq(new zzeda() { // from class: com.google.android.gms.internal.ads.zzecu
                @Override // com.google.android.gms.internal.ads.zzeda
                public final Object zza() {
                    if (zzflj.zzb()) {
                        return Boolean.TRUE;
                    }
                    zzflj.zza(context);
                    return Boolean.valueOf(zzflj.zzb());
                }
            });
            return bool != null && bool.booleanValue();
        }
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Omid flag is disabled");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzedc
    public final void zzm(final zzflw zzflwVar, final zzcfx zzcfxVar) {
        zzr(new Runnable() { // from class: com.google.android.gms.internal.ads.zzecx
            @Override // java.lang.Runnable
            public final void run() {
                zzflwVar.zzg(zzcfxVar);
            }
        });
    }
}
