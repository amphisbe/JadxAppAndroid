package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.applovin.impl.N;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdkp {
    private final zzdpj zza;
    private final zzdny zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc = null;

    public zzdkp(zzdpj zzdpjVar, zzdny zzdnyVar) {
        this.zza = zzdpjVar;
        this.zzb = zzdnyVar;
    }

    public static /* synthetic */ void zzb(zzdkp zzdkpVar, WindowManager windowManager, View view, zzcfg zzcfgVar, Map map) {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze("Hide native ad policy validator overlay.");
        zzcfgVar.zzF().setVisibility(8);
        if (zzcfgVar.zzF().getWindowToken() != null) {
            windowManager.removeView(zzcfgVar.zzF());
        }
        zzcfgVar.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (zzdkpVar.zzc == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(zzdkpVar.zzc);
    }

    public static /* synthetic */ void zzc(final zzdkp zzdkpVar, final View view, final WindowManager windowManager, final zzcfg zzcfgVar, final Map map) {
        zzcfgVar.zzN().zzC(new zzcgw() { // from class: com.google.android.gms.internal.ads.zzdkn
            @Override // com.google.android.gms.internal.ads.zzcgw
            public final void zza(boolean z3, int i7, String str, String str2) {
                zzdkp.zzd(this.zza, map, z3, i7, str, str2);
            }
        });
        if (map == null) {
            return;
        }
        Context context = view.getContext();
        int iZzf = zzf(context, (String) map.get("validator_width"), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziw)).intValue());
        int iZzf2 = zzf(context, (String) map.get("validator_height"), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzix)).intValue());
        int iZzf3 = zzf(context, (String) map.get("validator_x"), 0);
        int iZzf4 = zzf(context, (String) map.get("validator_y"), 0);
        zzcfgVar.zzaj(zzchd.zzb(iZzf, iZzf2));
        try {
            zzcfgVar.zzG().getSettings().setUseWideViewPort(((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziy)).booleanValue());
            zzcfgVar.zzG().getSettings().setLoadWithOverviewMode(((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziz)).booleanValue());
        } catch (NullPointerException unused) {
        }
        final WindowManager.LayoutParams layoutParamsZzb = com.google.android.gms.ads.internal.util.zzbv.zzb();
        layoutParamsZzb.x = iZzf3;
        layoutParamsZzb.y = iZzf4;
        windowManager.updateViewLayout(zzcfgVar.zzF(), layoutParamsZzb);
        final String str = (String) map.get(AdUnitActivity.EXTRA_ORIENTATION);
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            final int i7 = (("1".equals(str) || "2".equals(str)) ? rect.bottom : rect.top) - iZzf4;
            zzdkpVar.zzc = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.zzdko
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    Rect rect2 = new Rect();
                    if (view.getGlobalVisibleRect(rect2)) {
                        zzcfg zzcfgVar2 = zzcfgVar;
                        if (zzcfgVar2.zzF().getWindowToken() == null) {
                            return;
                        }
                        int i9 = i7;
                        WindowManager.LayoutParams layoutParams = layoutParamsZzb;
                        String str2 = str;
                        if ("1".equals(str2) || "2".equals(str2)) {
                            layoutParams.y = rect2.bottom - i9;
                        } else {
                            layoutParams.y = rect2.top - i9;
                        }
                        windowManager.updateViewLayout(zzcfgVar2.zzF(), layoutParams);
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnScrollChangedListener(zzdkpVar.zzc);
            }
        }
        String str2 = (String) map.get("overlay_url");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        zzcfgVar.loadUrl(str2);
    }

    public static /* synthetic */ void zzd(zzdkp zzdkpVar, Map map, boolean z3, int i7, String str, String str2) {
        HashMap mapQ = N.q("messageType", "validatorHtmlLoaded");
        mapQ.put("id", (String) map.get("id"));
        zzdkpVar.zzb.zzj("sendMessageToNativeJs", mapQ);
    }

    private static final int zzf(Context context, String str, int i7) {
        try {
            i7 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        com.google.android.gms.ads.internal.client.zzbb.zzb();
        return com.google.android.gms.ads.internal.util.client.zzf.zzC(context, i7);
    }

    public final View zza(@NonNull final View view, @NonNull final WindowManager windowManager) throws zzcfs {
        zzcfg zzcfgVarZza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzc(), null, null);
        zzcfgVarZza.zzF().setVisibility(4);
        zzcfgVarZza.zzF().setContentDescription("policy_validator");
        zzcfgVarZza.zzag("/sendMessageToSdk", new zzbkf() { // from class: com.google.android.gms.internal.ads.zzdkj
            @Override // com.google.android.gms.internal.ads.zzbkf
            public final void zza(Object obj, Map map) {
                this.zza.zzb.zzj("sendMessageToNativeJs", map);
            }
        });
        zzcfgVarZza.zzag("/hideValidatorOverlay", new zzbkf() { // from class: com.google.android.gms.internal.ads.zzdkk
            @Override // com.google.android.gms.internal.ads.zzbkf
            public final void zza(Object obj, Map map) {
                zzdkp.zzb(this.zza, windowManager, view, (zzcfg) obj, map);
            }
        });
        zzcfgVarZza.zzag("/open", new zzbkr(null, null, null, null, null));
        WeakReference weakReference = new WeakReference(zzcfgVarZza);
        zzbkf zzbkfVar = new zzbkf() { // from class: com.google.android.gms.internal.ads.zzdkl
            @Override // com.google.android.gms.internal.ads.zzbkf
            public final void zza(Object obj, Map map) {
                zzdkp.zzc(this.zza, view, windowManager, (zzcfg) obj, map);
            }
        };
        zzdny zzdnyVar = this.zzb;
        zzdnyVar.zzm(weakReference, "/loadNativeAdPolicyViolations", zzbkfVar);
        zzdnyVar.zzm(new WeakReference(zzcfgVarZza), "/showValidatorOverlay", new zzbkf() { // from class: com.google.android.gms.internal.ads.zzdkm
            @Override // com.google.android.gms.internal.ads.zzbkf
            public final void zza(Object obj, Map map) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Show native ad policy validator overlay.");
                ((zzcfg) obj).zzF().setVisibility(0);
            }
        });
        return zzcfgVarZza.zzF();
    }
}
