package com.kwai.network.maxadapter.feature.reward;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener;
import com.kwai.network.maxadapter.feature.base.interf.ILogListener;
import h8.EnumC3630a;
import l8.InterfaceC3851a;

/* JADX INFO: loaded from: classes3.dex */
public class KwaiRewardAdLoaderListener extends AbsAdLoadListener<InterfaceC3851a> {

    @NonNull
    private final MaxRewardedAdapterListener mMaxRewardedAdapterListener;

    public KwaiRewardAdLoaderListener(@NonNull ILogListener iLogListener, @NonNull MaxRewardedAdapterListener maxRewardedAdapterListener) {
        super(iLogListener);
        this.mMaxRewardedAdapterListener = maxRewardedAdapterListener;
    }

    @Override // com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener
    @NonNull
    public String adType() {
        return "KwaiRewardAd";
    }

    @Override // com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener, p8.InterfaceC4223a
    public void onAdLoadFailed(@Nullable String str, @NonNull EnumC3630a enumC3630a) {
        super.onAdLoadFailed(str, enumC3630a);
        this.mMaxRewardedAdapterListener.onRewardedAdLoadFailed(new MaxAdapterError(enumC3630a.f32819a, enumC3630a.f32820b));
    }

    @Override // com.kwai.network.maxadapter.feature.base.abs.AbsAdLoadListener, p8.InterfaceC4223a
    public void onAdLoadSuccess(@Nullable String str, @NonNull InterfaceC3851a interfaceC3851a) {
        super.onAdLoadSuccess(str, interfaceC3851a);
        this.mMaxRewardedAdapterListener.onRewardedAdLoaded();
    }
}
