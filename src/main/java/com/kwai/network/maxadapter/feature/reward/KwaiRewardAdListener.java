package com.kwai.network.maxadapter.feature.reward;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.kwai.network.maxadapter.feature.base.interf.ILogListener;
import h8.EnumC3630a;
import m8.InterfaceC3925a;

/* JADX INFO: loaded from: classes3.dex */
public class KwaiRewardAdListener implements InterfaceC3925a {

    @NonNull
    private final ILogListener mLogListener;

    @Nullable
    private final MaxRewardedAdapterListener mMaxRewardedAdapterListener;

    @Nullable
    private final IRewardListener mRewardListener;

    public interface IRewardListener {
        @Nullable
        MaxReward getMaxReward();
    }

    public KwaiRewardAdListener(@NonNull ILogListener iLogListener, @Nullable IRewardListener iRewardListener, @Nullable MaxRewardedAdapterListener maxRewardedAdapterListener) {
        this.mLogListener = iLogListener;
        this.mRewardListener = iRewardListener;
        this.mMaxRewardedAdapterListener = maxRewardedAdapterListener;
    }

    @Override // o8.InterfaceC4126a
    public void onAdClick() {
        this.mLogListener.logInfo("onAdClick");
        MaxRewardedAdapterListener maxRewardedAdapterListener = this.mMaxRewardedAdapterListener;
        if (maxRewardedAdapterListener != null) {
            maxRewardedAdapterListener.onRewardedAdClicked();
        }
    }

    @Override // o8.InterfaceC4126a
    public void onAdClose() {
        this.mLogListener.logInfo("onAdClose");
        MaxRewardedAdapterListener maxRewardedAdapterListener = this.mMaxRewardedAdapterListener;
        if (maxRewardedAdapterListener != null) {
            maxRewardedAdapterListener.onRewardedAdHidden();
        }
    }

    @Override // o8.InterfaceC4126a
    public void onAdPlayComplete() {
        this.mLogListener.logInfo("onAdPlayComplete");
        MaxRewardedAdapterListener maxRewardedAdapterListener = this.mMaxRewardedAdapterListener;
        if (maxRewardedAdapterListener != null) {
            maxRewardedAdapterListener.onRewardedAdVideoCompleted();
        }
    }

    @Override // o8.InterfaceC4126a
    public void onAdShow() {
        this.mLogListener.logInfo("onAdShow");
        MaxRewardedAdapterListener maxRewardedAdapterListener = this.mMaxRewardedAdapterListener;
        if (maxRewardedAdapterListener != null) {
            maxRewardedAdapterListener.onRewardedAdDisplayed();
        }
    }

    @Override // o8.InterfaceC4126a
    public void onAdShowFailed(@NonNull EnumC3630a enumC3630a) {
        this.mLogListener.logInfo("onAdShowFailed code = " + enumC3630a.f32819a + " error message = " + enumC3630a);
        MaxRewardedAdapterListener maxRewardedAdapterListener = this.mMaxRewardedAdapterListener;
        if (maxRewardedAdapterListener != null) {
            maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(enumC3630a.f32819a, enumC3630a.f32820b));
        }
    }

    @Override // m8.InterfaceC3925a
    public void onRewardEarned() {
        this.mLogListener.logInfo("onRewardEarned");
        IRewardListener iRewardListener = this.mRewardListener;
        MaxReward maxReward = iRewardListener == null ? null : iRewardListener.getMaxReward();
        MaxRewardedAdapterListener maxRewardedAdapterListener = this.mMaxRewardedAdapterListener;
        if (maxRewardedAdapterListener != null) {
            maxRewardedAdapterListener.onUserRewarded(maxReward);
        }
    }
}
