package com.kwai.network.maxadapter;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import com.kwai.network.maxadapter.feature.Interstitial.KwaiInterstitialAdListener;
import com.kwai.network.maxadapter.feature.Interstitial.KwaiInterstitialAdLoaderListener;
import com.kwai.network.maxadapter.feature.base.interf.ILogListener;
import com.kwai.network.maxadapter.feature.reward.KwaiRewardAdListener;
import com.kwai.network.maxadapter.feature.reward.KwaiRewardAdLoaderListener;
import com.kwai.network.maxadapter.model.KwaiInitialize;
import com.kwai.network.sdk.KwaiAdSDK;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.event.AllianceConstants;
import h8.EnumC3630a;
import j8.C3711b;
import j8.C3712c;
import j8.InterfaceC3710a;
import java.util.concurrent.atomic.AtomicBoolean;
import l8.C3852b;
import l8.C3853c;
import l8.InterfaceC3851a;
import n8.b;
import p8.c;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class KwaiMaxMediationAdapter extends MediationAdapterBase implements MaxInterstitialAdapter, MaxRewardedAdapter, KwaiRewardAdListener.IRewardListener, ILogListener {
    private static final AtomicBoolean sInitialized = new AtomicBoolean(false);

    @Nullable
    private c mInterstitialLoader;

    @Nullable
    private KwaiInterstitialAdLoaderListener mKwaiInterstitialAdLoaderListener;

    @Nullable
    private KwaiRewardAdLoaderListener mKwaiRewardAdLoaderListener;

    @Nullable
    private c mRewardLoader;

    public KwaiMaxMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
        this.mRewardLoader = null;
        this.mKwaiInterstitialAdLoaderListener = null;
        this.mInterstitialLoader = null;
        this.mKwaiRewardAdLoaderListener = null;
    }

    private void appendExtInfo(@NonNull b bVar, String str) {
        bVar.f35037b.put(AllianceConstants.Request.MEDIATION_TYPE, String.valueOf(1));
        bVar.f35037b.put(AllianceConstants.Request.BID_FLOOR_PRICE, str);
    }

    private void releaseInterstitial() {
        c cVar = this.mInterstitialLoader;
        if (cVar != null) {
            cVar.release();
            this.mInterstitialLoader = null;
        }
        if (this.mKwaiInterstitialAdLoaderListener != null) {
            this.mKwaiInterstitialAdLoaderListener = null;
        }
    }

    private void releaseReward() {
        c cVar = this.mRewardLoader;
        if (cVar != null) {
            cVar.release();
            this.mRewardLoader = null;
        }
        if (this.mKwaiRewardAdLoaderListener != null) {
            this.mKwaiRewardAdLoaderListener = null;
        }
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return KwaiAdSDK.getSDKVersion();
    }

    @Override // com.kwai.network.maxadapter.feature.reward.KwaiRewardAdListener.IRewardListener
    @Nullable
    public MaxReward getMaxReward() {
        return getReward();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return KwaiAdSDK.getSDKVersion();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(@NonNull MaxAdapterInitializationParameters maxAdapterInitializationParameters, @Nullable Activity activity, @NonNull final MaxAdapter.OnCompletionListener onCompletionListener) {
        logInfo("KwaiMediationAdapterBase initialize");
        if (sInitialized.compareAndSet(false, true)) {
            Context applicationContext = activity == null ? getApplicationContext() : activity.getApplicationContext();
            KwaiInitialize kwaiInitialize = new KwaiInitialize(maxAdapterInitializationParameters);
            logInfo("KwaiMediationAdapterBase init params" + kwaiInitialize);
            KwaiAdSDK.init(applicationContext, new SdkConfig.Builder().appId(kwaiInitialize.appId).token(kwaiInitialize.token).appName(kwaiInitialize.appName).appDomain(kwaiInitialize.domain).appStoreUrl(kwaiInitialize.storeUrl).debug(true).setInitCallback(new KwaiInitCallback() { // from class: com.kwai.network.maxadapter.KwaiMaxMediationAdapter.1
                @Override // com.kwai.network.sdk.api.KwaiInitCallback
                public void onFail(int i7, String str) {
                    KwaiMaxMediationAdapter.this.logInfo("KwaiMediationAdapterBase initialize onFail code = " + i7 + ", msg = " + str);
                    onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE, N.j(i7, "code = ", " msg = ", str));
                    KwaiMaxMediationAdapter.sInitialized.set(false);
                }

                @Override // com.kwai.network.sdk.api.KwaiInitCallback
                public void onSuccess() {
                    KwaiMaxMediationAdapter.this.logInfo("KwaiMediationAdapterBase initialize onSuccess");
                    onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS, "init success");
                }
            }).build());
        }
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(@NonNull MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, @NonNull MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        logInfo("loadInterstitialAd");
        KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
        if (kwaiAdLoaderManager == null) {
            logInfo("loadInterstitialAd kwaiAdLoaderManager is null");
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        KwaiInterstitialAdLoaderListener kwaiInterstitialAdLoaderListener = new KwaiInterstitialAdLoaderListener(this, maxInterstitialAdapterListener);
        this.mKwaiInterstitialAdLoaderListener = kwaiInterstitialAdLoaderListener;
        KwaiInterstitialAdListener kwaiInterstitialAdListener = new KwaiInterstitialAdListener(this, maxInterstitialAdapterListener);
        C3711b c3711b = new C3711b(kwaiInterstitialAdLoaderListener);
        c3711b.f33443b = kwaiInterstitialAdListener;
        c cVarBuildInterstitialAdLoader = kwaiAdLoaderManager.buildInterstitialAdLoader(c3711b);
        KwaiInitialize kwaiInitialize = new KwaiInitialize(maxAdapterResponseParameters);
        String str = kwaiInitialize.tagId;
        String str2 = kwaiInitialize.floorPrice;
        logInfo("loadInterstitialAd tagId = " + str + ", floorPrice = " + str2);
        C3712c c3712c = new C3712c(str);
        appendExtInfo(c3712c, str2);
        cVarBuildInterstitialAdLoader.loadAd(c3712c);
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(@NonNull MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, @NonNull MaxRewardedAdapterListener maxRewardedAdapterListener) {
        logInfo("loadRewardedAd");
        KwaiAdLoaderManager kwaiAdLoaderManager = KwaiAdSDK.getKwaiAdLoaderManager();
        if (kwaiAdLoaderManager == null) {
            logInfo("loadRewardedAd kwaiAdLoaderManager is null");
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        KwaiRewardAdLoaderListener kwaiRewardAdLoaderListener = new KwaiRewardAdLoaderListener(this, maxRewardedAdapterListener);
        this.mKwaiRewardAdLoaderListener = kwaiRewardAdLoaderListener;
        KwaiRewardAdListener kwaiRewardAdListener = new KwaiRewardAdListener(this, this, maxRewardedAdapterListener);
        C3852b c3852b = new C3852b(kwaiRewardAdLoaderListener);
        c3852b.f34161b = kwaiRewardAdListener;
        c cVarBuildRewardAdLoader = kwaiAdLoaderManager.buildRewardAdLoader(c3852b);
        KwaiInitialize kwaiInitialize = new KwaiInitialize(maxAdapterResponseParameters);
        String str = kwaiInitialize.tagId;
        String str2 = kwaiInitialize.floorPrice;
        logInfo("loadRewardedAd tagId = " + str + ", floorPrice = " + str2);
        C3853c c3853c = new C3853c(str);
        appendExtInfo(c3853c, str2);
        cVarBuildRewardAdLoader.loadAd(c3853c);
    }

    @Override // com.kwai.network.maxadapter.feature.base.interf.ILogListener
    public void logError(@NonNull String str, @Nullable Throwable th) {
        log(str, th);
    }

    @Override // com.kwai.network.maxadapter.feature.base.interf.ILogListener
    public void logInfo(@NonNull String str) {
        log(str);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        releaseInterstitial();
        releaseReward();
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(@NonNull MaxAdapterResponseParameters maxAdapterResponseParameters, @NonNull Activity activity, @NonNull MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        logInfo("showInterstitialAd");
        KwaiInterstitialAdLoaderListener kwaiInterstitialAdLoaderListener = this.mKwaiInterstitialAdLoaderListener;
        if (kwaiInterstitialAdLoaderListener == null) {
            logInfo("showInterstitialAd internal error, 展示的时候，没有构建mKwaiRewardAdLoaderListener");
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.INTERNAL_ERROR);
            return;
        }
        T t10 = kwaiInterstitialAdLoaderListener.adResult;
        if (t10 != 0) {
            InterfaceC3710a interfaceC3710a = (InterfaceC3710a) t10;
            if (interfaceC3710a.isReady()) {
                logInfo("showInterstitialAd ad show");
                interfaceC3710a.show(activity);
                return;
            } else {
                logInfo("showInterstitialAd ad is not ready");
                maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.AD_NOT_READY);
                return;
            }
        }
        EnumC3630a enumC3630a = kwaiInterstitialAdLoaderListener.mKwaiError;
        if (enumC3630a == null) {
            logInfo("showInterstitialAd time out");
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.TIMEOUT);
            return;
        }
        StringBuilder sb2 = new StringBuilder("showInterstitialAd code = ");
        int i7 = enumC3630a.f32819a;
        sb2.append(i7);
        sb2.append(" msg = ");
        sb2.append(enumC3630a.f32820b);
        logInfo(sb2.toString());
        maxInterstitialAdapterListener.onInterstitialAdLoadFailed(new MaxAdapterError(i7, enumC3630a.f32820b));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(@NonNull MaxAdapterResponseParameters maxAdapterResponseParameters, @NonNull Activity activity, @NonNull MaxRewardedAdapterListener maxRewardedAdapterListener) {
        logInfo("showRewardedAd");
        configureReward(maxAdapterResponseParameters);
        KwaiRewardAdLoaderListener kwaiRewardAdLoaderListener = this.mKwaiRewardAdLoaderListener;
        if (kwaiRewardAdLoaderListener == null) {
            logInfo("showRewardedAd internal error, 展示的时候，没有构建mKwaiRewardAdLoaderListener");
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.INTERNAL_ERROR);
            return;
        }
        T t10 = kwaiRewardAdLoaderListener.adResult;
        if (t10 != 0) {
            InterfaceC3851a interfaceC3851a = (InterfaceC3851a) t10;
            if (interfaceC3851a.isReady()) {
                logInfo("showRewardedAd ad show");
                interfaceC3851a.show(activity);
                return;
            } else {
                logInfo("showRewardedAd ad is not ready");
                maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.AD_NOT_READY);
                return;
            }
        }
        EnumC3630a enumC3630a = kwaiRewardAdLoaderListener.mKwaiError;
        if (enumC3630a == null) {
            logInfo("showRewarded time out");
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.TIMEOUT);
            return;
        }
        StringBuilder sb2 = new StringBuilder("showRewardedAd code = ");
        int i7 = enumC3630a.f32819a;
        sb2.append(i7);
        sb2.append(" msg = ");
        sb2.append(enumC3630a.f32820b);
        logInfo(sb2.toString());
        maxRewardedAdapterListener.onRewardedAdLoadFailed(new MaxAdapterError(i7, enumC3630a.f32820b));
    }
}
