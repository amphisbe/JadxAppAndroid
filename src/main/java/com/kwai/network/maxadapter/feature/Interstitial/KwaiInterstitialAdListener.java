package com.kwai.network.maxadapter.feature.Interstitial;

import androidx.annotation.NonNull;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.kwai.network.maxadapter.feature.base.interf.ILogListener;
import h8.EnumC3630a;
import k8.InterfaceC3785a;

/* JADX INFO: loaded from: classes3.dex */
public class KwaiInterstitialAdListener implements InterfaceC3785a {

    @NonNull
    private final ILogListener mLogListener;

    @NonNull
    private final MaxInterstitialAdapterListener mMaxInterstitialAdapterListener;

    public KwaiInterstitialAdListener(@NonNull ILogListener iLogListener, @NonNull MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        this.mLogListener = iLogListener;
        this.mMaxInterstitialAdapterListener = maxInterstitialAdapterListener;
    }

    @Override // o8.InterfaceC4126a
    public void onAdClick() {
        this.mLogListener.logInfo("onAdClick");
        this.mMaxInterstitialAdapterListener.onInterstitialAdClicked();
    }

    @Override // o8.InterfaceC4126a
    public void onAdClose() {
        this.mLogListener.logInfo("onAdClose");
        this.mMaxInterstitialAdapterListener.onInterstitialAdHidden();
    }

    @Override // o8.InterfaceC4126a
    public void onAdPlayComplete() {
        this.mLogListener.logInfo("onAdPlayComplete");
    }

    @Override // o8.InterfaceC4126a
    public void onAdShow() {
        this.mLogListener.logInfo("onAdShow");
        this.mMaxInterstitialAdapterListener.onInterstitialAdDisplayed();
    }

    @Override // o8.InterfaceC4126a
    public void onAdShowFailed(@NonNull EnumC3630a enumC3630a) {
        this.mLogListener.logInfo("onAdShowFailed code = " + enumC3630a.f32819a + " error message = " + enumC3630a);
        this.mMaxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(enumC3630a.f32819a, enumC3630a.f32820b));
    }
}
