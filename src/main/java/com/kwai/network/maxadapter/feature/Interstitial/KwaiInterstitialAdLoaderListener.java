package com.kwai.network.maxadapter.feature.Interstitial;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener;
import com.kwai.network.maxadapter.feature.base.interf.ILogListener;
import h8.EnumC3630a;
import j8.InterfaceC3710a;

/* JADX INFO: loaded from: classes3.dex */
public class KwaiInterstitialAdLoaderListener extends AbsAdLoadListener<InterfaceC3710a> {

    @NonNull
    private final MaxInterstitialAdapterListener mMaxInterstitialAdapterListener;

    public KwaiInterstitialAdLoaderListener(@NonNull ILogListener iLogListener, @NonNull MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        super(iLogListener);
        this.mMaxInterstitialAdapterListener = maxInterstitialAdapterListener;
    }

    @Override // com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener
    @NonNull
    public String adType() {
        return "KwaiInterstitialAd";
    }

    @Override // com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener, p8.InterfaceC4223a
    public void onAdLoadFailed(@Nullable String str, @NonNull EnumC3630a enumC3630a) {
        super.onAdLoadFailed(str, enumC3630a);
        this.mMaxInterstitialAdapterListener.onInterstitialAdLoadFailed(new MaxAdapterError(enumC3630a.f32819a, enumC3630a.f32820b));
    }

    @Override // com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener, p8.InterfaceC4223a
    public void onAdLoadSuccess(@Nullable String str, @NonNull InterfaceC3710a interfaceC3710a) {
        super.onAdLoadSuccess(str, interfaceC3710a);
        this.mMaxInterstitialAdapterListener.onInterstitialAdLoaded();
    }
}
