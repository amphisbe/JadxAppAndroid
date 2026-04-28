package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.internal.client.zzey;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.preload.PreloadCallback;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbuh;
import com.google.android.gms.internal.ads.zzbza;
import java.util.List;
import o.AbstractC4089a;
import o.h;
import o.r;

/* JADX INFO: loaded from: classes2.dex */
public class MobileAds {

    @NonNull
    public static final String ERROR_DOMAIN = "com.google.android.gms.ads";

    private MobileAds() {
    }

    public static void disableMediationAdapterInitialization(@NonNull Context context) {
        zzey.zzf().zzp(context);
    }

    @Nullable
    public static InitializationStatus getInitializationStatus() {
        return zzey.zzf().zze();
    }

    @KeepForSdk
    private static String getInternalVersion() {
        return zzey.zzf().zzj();
    }

    @NonNull
    public static RequestConfiguration getRequestConfiguration() {
        return zzey.zzf().zzc();
    }

    @NonNull
    public static VersionInfo getVersion() {
        zzey.zzf();
        String[] strArrSplit = TextUtils.split("24.5.0", "\\.");
        if (strArrSplit.length != 3) {
            return new VersionInfo(0, 0, 0);
        }
        try {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        } catch (NumberFormatException unused) {
            return new VersionInfo(0, 0, 0);
        }
    }

    public static void initialize(@NonNull Context context) {
        zzey.zzf().zzq(context, null, null);
    }

    public static void openAdInspector(@NonNull Context context, @NonNull OnAdInspectorClosedListener onAdInspectorClosedListener) {
        zzey.zzf().zzr(context, onAdInspectorClosedListener);
    }

    public static void openDebugMenu(@NonNull Context context, @NonNull String str) {
        zzey.zzf().zzs(context, str);
    }

    public static boolean putPublisherFirstPartyIdEnabled(boolean z3) {
        return zzey.zzf().zzz(z3);
    }

    @Nullable
    public static r registerCustomTabsSession(@NonNull Context context, @NonNull h hVar, @NonNull String str, @Nullable AbstractC4089a abstractC4089a) {
        zzey.zzf();
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbza zzbzaVarZza = zzbuh.zza(context);
        if (zzbzaVarZza == null) {
            zzo.zzg("Internal error, query info generator is null.");
            return null;
        }
        try {
            return (r) ObjectWrapper.unwrap(zzbzaVarZza.zze(ObjectWrapper.wrap(context), ObjectWrapper.wrap(hVar), str, ObjectWrapper.wrap(abstractC4089a)));
        } catch (RemoteException | IllegalArgumentException e2) {
            zzo.zzh("Unable to register custom tabs session. Error: ", e2);
            return null;
        }
    }

    @KeepForSdk
    public static void registerRtbAdapter(@NonNull Class<? extends RtbAdapter> cls) {
        zzey.zzf().zzt(cls);
    }

    public static void registerWebView(@NonNull WebView webView) {
        zzey.zzf();
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (webView == null) {
            zzo.zzg("The webview to be registered cannot be null.");
            return;
        }
        zzbza zzbzaVarZza = zzbuh.zza(webView.getContext());
        if (zzbzaVarZza == null) {
            zzo.zzg("Internal error, query info generator is null.");
            return;
        }
        try {
            zzbzaVarZza.zzj(ObjectWrapper.wrap(webView));
        } catch (RemoteException e2) {
            zzo.zzh("", e2);
        }
    }

    public static void setAppMuted(boolean z3) {
        zzey.zzf().zzu(z3);
    }

    public static void setAppVolume(float f5) {
        zzey.zzf().zzv(f5);
    }

    @KeepForSdk
    private static void setPlugin(String str) {
        zzey.zzf().zzw(str);
    }

    public static void setRequestConfiguration(@NonNull RequestConfiguration requestConfiguration) {
        zzey.zzf().zzx(requestConfiguration);
    }

    @Deprecated
    public static void startPreload(@NonNull Context context, @NonNull List<PreloadConfiguration> list, @NonNull PreloadCallback preloadCallback) {
        zzey.zzf().zzh(context, list, preloadCallback);
    }

    public static void initialize(@NonNull Context context, @NonNull OnInitializationCompleteListener onInitializationCompleteListener) {
        zzey.zzf().zzq(context, null, onInitializationCompleteListener);
    }
}
