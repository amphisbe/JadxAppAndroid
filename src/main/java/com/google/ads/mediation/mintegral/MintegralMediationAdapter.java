package com.google.ads.mediation.mintegral;

import R0.G;
import S4.f;
import Z6.a;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.applovin.mediation.adapters.mintegral.BuildConfig;
import com.facebook.appevents.g;
import com.facebook.appevents.i;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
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
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBNativeHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import d4.C3303a;
import h5.C3601a;
import h5.b;
import h5.c;
import h5.d;
import h5.e;
import i5.C3680a;
import i5.C3681b;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MintegralMediationAdapter extends RtbAdapter {
    public static final String TAG = "MintegralMediationAdapter";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MBridgeSDKImpl f19982b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f19983a = Executors.newCachedThreadPool();

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        signalCallbacks.onSuccess(BidManager.getBuyerUid(rtbSignalData.getContext()));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String[] strArrSplit = MBConfiguration.SDK_VERSION.split("_");
        if (strArrSplit.length > 1) {
            String[] strArrSplit2 = strArrSplit[1].split("\\.");
            if (strArrSplit2.length >= 3) {
                return new VersionInfo(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2]));
            }
        }
        Log.w(TAG, "Unexpected SDK version format: MAL_16.9.91. Returning 0.0.0 for SDK version.");
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = BuildConfig.VERSION_NAME.split("\\.");
        if (strArrSplit.length < 4) {
            Log.w(TAG, "Unexpected adapter version format: 16.9.91.0. Returning 0.0.0 for adapter version.");
            return new VersionInfo(0, 0, 0);
        }
        return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[3]) + (Integer.parseInt(strArrSplit[2]) * 100));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            Bundle serverParameters = it.next().getServerParameters();
            String string = serverParameters.getString(MBridgeConstans.APP_ID);
            String string2 = serverParameters.getString(MBridgeConstans.APP_KEY);
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
            if (!TextUtils.isEmpty(string2)) {
                hashSet2.add(string2);
            }
        }
        int size = hashSet.size();
        int size2 = hashSet2.size();
        if (size <= 0 || size2 <= 0) {
            AdError adErrorH = g.h(101, "Missing or invalid App ID or App Key configured for this ad source instance in the AdMob or Ad Manager UI");
            Log.e(TAG, adErrorH.toString());
            initializationCompleteCallback.onInitializationFailed(adErrorH.toString());
            return;
        }
        String str = (String) hashSet.iterator().next();
        String str2 = (String) hashSet2.iterator().next();
        if (size > 1) {
            Log.w(TAG, String.format("Found multiple app IDs in %s. Using %s to initialize Mintegral SDK.", hashSet, str));
        }
        if (size2 > 1) {
            Log.w(TAG, String.format("Found multiple App Keys in %s. Using %s to initialize Mintegral SDK.", hashSet2, str2));
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        f19982b = mBridgeSDK;
        Map<String, String> mBConfigurationMap = mBridgeSDK.getMBConfigurationMap(str, str2);
        try {
            Aa aa2 = new Aa();
            Method declaredMethod = Aa.class.getDeclaredMethod("b", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(aa2, "Y+H6DFttYrPQYcIBiQKwJQKQYrN=");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f19983a.submit(new f(18, this, mBConfigurationMap, context, initializationCompleteCallback));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        C3680a listener = new C3680a(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
        Bundle serverParameters = listener.f32314a.getServerParameters();
        String adUnitId = serverParameters.getString("ad_unit_id");
        String placementId = serverParameters.getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        AdError adErrorE = i.E(adUnitId, placementId);
        if (adErrorE != null) {
            listener.f32315b.onFailure(adErrorE);
            return;
        }
        G g10 = new G(16, false);
        listener.f32317d = g10;
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        g10.f6803b = new MBSplashHandler(placementId, adUnitId, true, 5);
        G g11 = listener.f32317d;
        g11.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        MBSplashHandler mBSplashHandler = (MBSplashHandler) g11.f6803b;
        if (mBSplashHandler != null) {
            mBSplashHandler.setSplashLoadListener(listener);
        }
        G g12 = listener.f32317d;
        g12.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        MBSplashHandler mBSplashHandler2 = (MBSplashHandler) g12.f6803b;
        if (mBSplashHandler2 != null) {
            mBSplashHandler2.setSplashShowListener(listener);
        }
        MBSplashHandler mBSplashHandler3 = (MBSplashHandler) listener.f32317d.f6803b;
        if (mBSplashHandler3 != null) {
            mBSplashHandler3.preLoad();
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        b bVar = new b(mediationBannerAdConfiguration, mediationAdLoadCallback);
        MediationBannerAdConfiguration mediationBannerAdConfiguration2 = bVar.f32638a;
        BannerSize bannerSizeA = b.a(mediationBannerAdConfiguration2.getContext(), mediationBannerAdConfiguration2.getAdSize());
        MediationAdLoadCallback mediationAdLoadCallback2 = bVar.f32639b;
        if (bannerSizeA == null) {
            AdError adErrorH = g.h(102, "The requested banner size: " + mediationBannerAdConfiguration2.getAdSize() + " is not supported by Mintegral SDK.");
            Log.e(TAG, adErrorH.toString());
            mediationAdLoadCallback2.onFailure(adErrorH);
            return;
        }
        String string = mediationBannerAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String string2 = mediationBannerAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        AdError adErrorE = i.E(string, string2);
        if (adErrorE != null) {
            mediationAdLoadCallback2.onFailure(adErrorE);
            return;
        }
        MBBannerView mBBannerView = new MBBannerView(mediationBannerAdConfiguration2.getContext());
        bVar.f32640c = mBBannerView;
        mBBannerView.init(bannerSizeA, string2, string);
        bVar.f32640c.setLayoutParams(new FrameLayout.LayoutParams(i.c(mediationBannerAdConfiguration2.getContext(), bannerSizeA.getWidth()), i.c(mediationBannerAdConfiguration2.getContext(), bannerSizeA.getHeight())));
        bVar.f32640c.setBannerAdListener(bVar);
        bVar.f32640c.load();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        c listener = new c(mediationInterstitialAdConfiguration, mediationAdLoadCallback, 1);
        MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration2 = listener.f32642a;
        String adUnitId = mediationInterstitialAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String placementId = mediationInterstitialAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        AdError adErrorE = i.E(adUnitId, placementId);
        if (adErrorE != null) {
            listener.f32643b.onFailure(adErrorE);
            return;
        }
        a aVar = new a(12);
        listener.f32646e = aVar;
        Context context = mediationInterstitialAdConfiguration2.getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        aVar.f8862b = new MBNewInterstitialHandler(context, placementId, adUnitId);
        a aVar2 = (a) listener.f32646e;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        MBNewInterstitialHandler mBNewInterstitialHandler = (MBNewInterstitialHandler) aVar2.f8862b;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.setInterstitialVideoListener(listener);
        }
        MBNewInterstitialHandler mBNewInterstitialHandler2 = (MBNewInterstitialHandler) ((a) listener.f32646e).f8862b;
        if (mBNewInterstitialHandler2 != null) {
            mBNewInterstitialHandler2.load();
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        C3681b c3681b = new C3681b(mediationNativeAdConfiguration, mediationAdLoadCallback);
        MediationNativeAdConfiguration mediationNativeAdConfiguration2 = c3681b.f32321b;
        String string = mediationNativeAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String string2 = mediationNativeAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        AdError adErrorE = i.E(string, string2);
        if (adErrorE != null) {
            c3681b.f32322c.onFailure(adErrorE);
            return;
        }
        Map<String, Object> nativeProperties = MBBidNativeHandler.getNativeProperties(string2, string);
        nativeProperties.put(MBridgeConstans.NATIVE_VIDEO_SUPPORT, Boolean.TRUE);
        nativeProperties.put("ad_num", 1);
        MBNativeHandler mBNativeHandler = new MBNativeHandler(nativeProperties, mediationNativeAdConfiguration2.getContext());
        c3681b.f33233e = mBNativeHandler;
        mBNativeHandler.setAdListener(c3681b.f32323d);
        c3681b.f33233e.load();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        e eVar = new e(mediationRewardedAdConfiguration, mediationAdLoadCallback, 1);
        MediationRewardedAdConfiguration mediationRewardedAdConfiguration2 = eVar.f32648a;
        String string = mediationRewardedAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String string2 = mediationRewardedAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        AdError adErrorE = i.E(string, string2);
        if (adErrorE != null) {
            eVar.f32649b.onFailure(adErrorE);
            return;
        }
        MBRewardVideoHandler mBRewardVideoHandler = new MBRewardVideoHandler(mediationRewardedAdConfiguration2.getContext(), string2, string);
        eVar.f32652e = mBRewardVideoHandler;
        mBRewardVideoHandler.setRewardVideoListener(eVar);
        ((MBRewardVideoHandler) eVar.f32652e).load();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        C3601a listener = new C3601a(mediationAppOpenAdConfiguration, mediationAdLoadCallback);
        MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration2 = listener.f32314a;
        Bundle serverParameters = mediationAppOpenAdConfiguration2.getServerParameters();
        String adUnitId = serverParameters.getString("ad_unit_id");
        String placementId = serverParameters.getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String bidResponse = mediationAppOpenAdConfiguration2.getBidResponse();
        listener.f32637e = bidResponse;
        AdError adErrorF = i.F(adUnitId, placementId, bidResponse);
        if (adErrorF != null) {
            listener.f32315b.onFailure(adErrorF);
            return;
        }
        listener.f32317d = new G(16, false);
        String watermark = mediationAppOpenAdConfiguration2.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            try {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put(MBridgeConstans.EXTRA_KEY_WM, watermark);
                G g10 = listener.f32317d;
                g10.getClass();
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                MBSplashHandler mBSplashHandler = (MBSplashHandler) g10.f6803b;
                if (mBSplashHandler != null) {
                    mBSplashHandler.setExtraInfo(jsonObject);
                }
            } catch (JSONException e2) {
                Log.w(TAG, "Failed to apply watermark to Mintegral bidding app open ad.", e2);
            }
        }
        G g11 = listener.f32317d;
        g11.getClass();
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        g11.f6803b = new MBSplashHandler(placementId, adUnitId, true, 5);
        G g12 = listener.f32317d;
        g12.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        MBSplashHandler mBSplashHandler2 = (MBSplashHandler) g12.f6803b;
        if (mBSplashHandler2 != null) {
            mBSplashHandler2.setSplashLoadListener(listener);
        }
        G g13 = listener.f32317d;
        g13.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        MBSplashHandler mBSplashHandler3 = (MBSplashHandler) g13.f6803b;
        if (mBSplashHandler3 != null) {
            mBSplashHandler3.setSplashShowListener(listener);
        }
        G g14 = listener.f32317d;
        String token = listener.f32637e;
        g14.getClass();
        Intrinsics.checkNotNullParameter(token, "token");
        MBSplashHandler mBSplashHandler4 = (MBSplashHandler) g14.f6803b;
        if (mBSplashHandler4 != null) {
            mBSplashHandler4.preLoadByToken(token);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        b bVar = new b(mediationBannerAdConfiguration, mediationAdLoadCallback);
        MediationBannerAdConfiguration mediationBannerAdConfiguration2 = bVar.f32638a;
        BannerSize bannerSizeA = b.a(mediationBannerAdConfiguration2.getContext(), mediationBannerAdConfiguration2.getAdSize());
        MediationAdLoadCallback mediationAdLoadCallback2 = bVar.f32639b;
        if (bannerSizeA == null) {
            AdError adErrorH = g.h(102, "The requested banner size: " + mediationBannerAdConfiguration2.getAdSize() + " is not supported by Mintegral SDK.");
            Log.e(TAG, adErrorH.toString());
            mediationAdLoadCallback2.onFailure(adErrorH);
            return;
        }
        String string = mediationBannerAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String string2 = mediationBannerAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String bidResponse = mediationBannerAdConfiguration2.getBidResponse();
        AdError adErrorF = i.F(string, string2, bidResponse);
        if (adErrorF != null) {
            mediationAdLoadCallback2.onFailure(adErrorF);
            return;
        }
        MBBannerView mBBannerView = new MBBannerView(mediationBannerAdConfiguration2.getContext());
        bVar.f32640c = mBBannerView;
        mBBannerView.init(bannerSizeA, string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationBannerAdConfiguration2.getWatermark());
            bVar.f32640c.setExtraInfo(jSONObject);
        } catch (JSONException e2) {
            Log.w(TAG, "Failed to apply watermark to Mintegral bidding banner ad.", e2);
        }
        bVar.f32640c.setLayoutParams(new FrameLayout.LayoutParams(i.c(mediationBannerAdConfiguration2.getContext(), bannerSizeA.getWidth()), i.c(mediationBannerAdConfiguration2.getContext(), bannerSizeA.getHeight())));
        bVar.f32640c.setBannerAdListener(bVar);
        bVar.f32640c.loadFromBid(bidResponse);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        c listener = new c(mediationInterstitialAdConfiguration, mediationAdLoadCallback, 0);
        MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration2 = listener.f32642a;
        String adUnitId = mediationInterstitialAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String placementId = mediationInterstitialAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String bidToken = mediationInterstitialAdConfiguration2.getBidResponse();
        AdError adErrorF = i.F(adUnitId, placementId, bidToken);
        if (adErrorF != null) {
            listener.f32643b.onFailure(adErrorF);
            return;
        }
        C3303a c3303a = new C3303a(3);
        listener.f32646e = c3303a;
        Context context = mediationInterstitialAdConfiguration2.getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        c3303a.f31009b = new MBBidNewInterstitialHandler(context, placementId, adUnitId);
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationInterstitialAdConfiguration2.getWatermark());
            C3303a c3303a2 = (C3303a) listener.f32646e;
            c3303a2.getClass();
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            MBBidNewInterstitialHandler mBBidNewInterstitialHandler = (MBBidNewInterstitialHandler) c3303a2.f31009b;
            if (mBBidNewInterstitialHandler != null) {
                mBBidNewInterstitialHandler.setExtraInfo(jsonObject);
            }
        } catch (JSONException e2) {
            Log.w(TAG, "Failed to apply watermark to Mintegral bidding interstitial ad.", e2);
        }
        C3303a c3303a3 = (C3303a) listener.f32646e;
        c3303a3.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler2 = (MBBidNewInterstitialHandler) c3303a3.f31009b;
        if (mBBidNewInterstitialHandler2 != null) {
            mBBidNewInterstitialHandler2.setInterstitialVideoListener(listener);
        }
        C3303a c3303a4 = (C3303a) listener.f32646e;
        c3303a4.getClass();
        Intrinsics.checkNotNullParameter(bidToken, "bidToken");
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler3 = (MBBidNewInterstitialHandler) c3303a4.f31009b;
        if (mBBidNewInterstitialHandler3 != null) {
            mBBidNewInterstitialHandler3.loadFromBid(bidToken);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        d dVar = new d(mediationNativeAdConfiguration, mediationAdLoadCallback);
        MediationNativeAdConfiguration mediationNativeAdConfiguration2 = dVar.f32321b;
        String string = mediationNativeAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String string2 = mediationNativeAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String bidResponse = mediationNativeAdConfiguration2.getBidResponse();
        AdError adErrorF = i.F(string, string2, bidResponse);
        if (adErrorF != null) {
            dVar.f32322c.onFailure(adErrorF);
            return;
        }
        Map<String, Object> nativeProperties = MBBidNativeHandler.getNativeProperties(string2, string);
        nativeProperties.put(MBridgeConstans.NATIVE_VIDEO_SUPPORT, Boolean.TRUE);
        nativeProperties.put("ad_num", 1);
        dVar.f32647e = new MBBidNativeHandler(nativeProperties, mediationNativeAdConfiguration2.getContext());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationNativeAdConfiguration2.getWatermark());
            dVar.f32647e.setExtraInfo(jSONObject);
        } catch (JSONException e2) {
            Log.w(TAG, "Failed to apply watermark to Mintegral bidding native ad.", e2);
        }
        dVar.f32647e.setAdListener(dVar.f32323d);
        dVar.f32647e.bidLoad(bidResponse);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        e eVar = new e(mediationRewardedAdConfiguration, mediationAdLoadCallback, 0);
        MediationRewardedAdConfiguration mediationRewardedAdConfiguration2 = eVar.f32648a;
        String string = mediationRewardedAdConfiguration2.getServerParameters().getString("ad_unit_id");
        String string2 = mediationRewardedAdConfiguration2.getServerParameters().getString(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String bidResponse = mediationRewardedAdConfiguration2.getBidResponse();
        AdError adErrorF = i.F(string, string2, bidResponse);
        if (adErrorF != null) {
            eVar.f32649b.onFailure(adErrorF);
            return;
        }
        eVar.f32652e = new MBBidRewardVideoHandler(mediationRewardedAdConfiguration2.getContext(), string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationRewardedAdConfiguration2.getWatermark());
            ((MBBidRewardVideoHandler) eVar.f32652e).setExtraInfo(jSONObject);
        } catch (JSONException e2) {
            Log.w(TAG, "Failed to apply watermark to Mintegral bidding rewarded video ad.", e2);
        }
        ((MBBidRewardVideoHandler) eVar.f32652e).setRewardVideoListener(eVar);
        ((MBBidRewardVideoHandler) eVar.f32652e).loadFromBid(bidResponse);
    }
}
