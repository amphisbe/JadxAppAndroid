package com.google.ads.mediation.pangle;

import R0.G;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import j5.C3705a;
import j5.C3707c;
import j5.C3708d;
import j5.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k5.C3768b;
import k5.C3769c;
import k5.C3771e;
import k5.C3772f;
import k5.C3774h;
import k5.k;
import k5.m;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes2.dex */
public class PangleMediationAdapter extends RtbAdapter {
    public static final String TAG = "PangleMediationAdapter";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f19984d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3707c f19985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f19986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3705a f19987c;

    public PangleMediationAdapter() {
        if (C3707c.f33416f == null) {
            C3707c.f33416f = new C3707c();
        }
        this.f19985a = C3707c.f33416f;
        this.f19986b = new e();
        this.f19987c = new C3705a();
    }

    public static int getGDPRConsent() {
        return f19984d;
    }

    public static int getPAConsent() {
        return PAGConfig.getPAConsent();
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i7) {
        if (i7 != 1 && i7 != 0 && i7 != -1) {
            Log.w(TAG, "Invalid GDPR value. Pangle SDK only accepts -1, 0 or 1.");
            return;
        }
        if (PAGSdk.isInitSuccess() && !u0.v()) {
            PAGConfig.setGDPRConsent(i7);
        }
        f19984d = i7;
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i7) {
        if (i7 == 1 || i7 == 0) {
            PAGConfig.setPAConsent(i7);
        } else {
            Log.w(TAG, "Invalid PA value. Pangle SDK only accepts 0 or 1.");
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        if (u0.v()) {
            signalCallbacks.onFailure(u0.h());
            return;
        }
        Bundle networkExtras = rtbSignalData.getNetworkExtras();
        e eVar = this.f19986b;
        if (networkExtras != null && networkExtras.containsKey("user_data")) {
            String string = networkExtras.getString("user_data", "");
            eVar.getClass();
            PAGConfig.setUserData(string);
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setAdxId("207");
        Context context = rtbSignalData.getContext();
        G g10 = new G(signalCallbacks, 20);
        eVar.getClass();
        PAGSdk.getBiddingToken(context, pAGBiddingRequest, g10);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        this.f19986b.getClass();
        String sDKVersion = PAGSdk.getSDKVersion();
        String[] strArrSplit = sDKVersion.split("\\.");
        if (strArrSplit.length < 3) {
            Log.w(TAG, AbstractC4549a.g("Unexpected SDK version format: ", sDKVersion, ". Returning 0.0.0 for SDK version."));
            return new VersionInfo(0, 0, 0);
        }
        int i7 = Integer.parseInt(strArrSplit[0]);
        int i9 = Integer.parseInt(strArrSplit[1]);
        int i10 = Integer.parseInt(strArrSplit[2]);
        if (strArrSplit.length >= 4) {
            i10 = (i10 * 100) + Integer.parseInt(strArrSplit[3]);
        }
        return new VersionInfo(i7, i9, i10);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = "7.3.0.5.0".split("\\.");
        if (strArrSplit.length < 4) {
            Log.w(TAG, "Unexpected adapter version format: 7.3.0.5.0. Returning 0.0.0 for adapter version.");
            return new VersionInfo(0, 0, 0);
        }
        int i7 = Integer.parseInt(strArrSplit[0]);
        int i9 = Integer.parseInt(strArrSplit[1]);
        int i10 = Integer.parseInt(strArrSplit[3]) + (Integer.parseInt(strArrSplit[2]) * 100);
        if (strArrSplit.length >= 5) {
            i10 = (i10 * 100) + Integer.parseInt(strArrSplit[4]);
        }
        return new VersionInfo(i7, i9, i10);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        if (u0.v()) {
            initializationCompleteCallback.onInitializationFailed("MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString("appid");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            AdError adErrorG = u0.g(101, "Missing or invalid App ID.");
            Log.w(TAG, adErrorG.toString());
            initializationCompleteCallback.onInitializationFailed(adErrorG.toString());
        } else {
            String str = (String) hashSet.iterator().next();
            if (size > 1) {
                Log.w(TAG, String.format("Found multiple app IDs in %s. Using %s to initialize Pangle SDK.", hashSet, str));
            }
            this.f19985a.a(context, str, new C3708d(initializationCompleteCallback));
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        if (u0.v()) {
            mediationAdLoadCallback.onFailure(u0.h());
            return;
        }
        C3705a c3705a = this.f19987c;
        c3705a.getClass();
        e eVar = this.f19986b;
        C3707c c3707c = this.f19985a;
        C3769c c3769c = new C3769c(mediationAppOpenAdConfiguration, mediationAdLoadCallback, c3707c, eVar, c3705a);
        Bundle serverParameters = mediationAppOpenAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (!TextUtils.isEmpty(string)) {
            c3707c.a(mediationAppOpenAdConfiguration.getContext(), serverParameters.getString("appid"), new C3768b(0, mediationAppOpenAdConfiguration.getBidResponse(), c3769c, string));
        } else {
            AdError adErrorG = u0.g(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorG.toString());
            mediationAdLoadCallback.onFailure(adErrorG);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        if (u0.v()) {
            mediationAdLoadCallback.onFailure(u0.h());
            return;
        }
        C3705a c3705a = this.f19987c;
        c3705a.getClass();
        e eVar = this.f19986b;
        C3707c c3707c = this.f19985a;
        C3772f c3772f = new C3772f(mediationBannerAdConfiguration, mediationAdLoadCallback, c3707c, eVar, c3705a);
        Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorG = u0.g(101, "Failed to load banner ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorG.toString());
            mediationAdLoadCallback.onFailure(adErrorG);
        } else {
            String bidResponse = mediationBannerAdConfiguration.getBidResponse();
            Context context = mediationBannerAdConfiguration.getContext();
            c3707c.a(context, serverParameters.getString("appid"), new C3771e(c3772f, context, bidResponse, string));
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        if (u0.v()) {
            mediationAdLoadCallback.onFailure(u0.h());
            return;
        }
        C3705a c3705a = this.f19987c;
        c3705a.getClass();
        e eVar = this.f19986b;
        C3707c c3707c = this.f19985a;
        C3774h c3774h = new C3774h(mediationInterstitialAdConfiguration, mediationAdLoadCallback, c3707c, eVar, c3705a);
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (!TextUtils.isEmpty(string)) {
            c3707c.a(mediationInterstitialAdConfiguration.getContext(), serverParameters.getString("appid"), new C3768b(1, mediationInterstitialAdConfiguration.getBidResponse(), c3774h, string));
        } else {
            AdError adErrorG = u0.g(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorG.toString());
            mediationAdLoadCallback.onFailure(adErrorG);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        if (u0.v()) {
            mediationAdLoadCallback.onFailure(u0.h());
            return;
        }
        C3705a c3705a = this.f19987c;
        c3705a.getClass();
        k kVar = new k(mediationNativeAdConfiguration, mediationAdLoadCallback, this.f19985a, this.f19986b, c3705a);
        MediationNativeAdConfiguration mediationNativeAdConfiguration2 = kVar.f33906a;
        Bundle serverParameters = mediationNativeAdConfiguration2.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorG = u0.g(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorG.toString());
            kVar.f33907b.onFailure(adErrorG);
        } else {
            String bidResponse = mediationNativeAdConfiguration2.getBidResponse();
            kVar.f33908c.a(mediationNativeAdConfiguration2.getContext(), serverParameters.getString("appid"), new C3768b(2, bidResponse, kVar, string));
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        if (u0.v()) {
            mediationAdLoadCallback.onFailure(u0.h());
            return;
        }
        C3705a c3705a = this.f19987c;
        c3705a.getClass();
        e eVar = this.f19986b;
        C3707c c3707c = this.f19985a;
        m mVar = new m(mediationRewardedAdConfiguration, mediationAdLoadCallback, c3707c, eVar, c3705a);
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (!TextUtils.isEmpty(string)) {
            c3707c.a(mediationRewardedAdConfiguration.getContext(), serverParameters.getString("appid"), new C3768b(3, mediationRewardedAdConfiguration.getBidResponse(), mVar, string));
        } else {
            AdError adErrorG = u0.g(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorG.toString());
            mediationAdLoadCallback.onFailure(adErrorG);
        }
    }
}
