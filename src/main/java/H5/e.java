package h5;

import android.content.Context;
import android.util.Log;
import com.facebook.appevents.g;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoWithCodeListener;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends RewardVideoWithCodeListener implements MediationRewardedAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediationRewardedAdConfiguration f32648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdLoadCallback f32649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediationRewardedAdCallback f32650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BaseExtraInterfaceForHandler f32652e;

    public e(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, int i7) {
        this.f32651d = i7;
        this.f32648a = mediationRewardedAdConfiguration;
        this.f32649b = mediationAdLoadCallback;
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        if (this.f32650c == null) {
            return;
        }
        if (rewardInfo == null || !rewardInfo.isCompleteView()) {
            Log.w(MintegralMediationAdapter.TAG, "Mintegral SDK failed to reward user due to missing rewarded settings or rewarded ad playback not completed.");
        } else {
            this.f32650c.onUserEarnedReward();
        }
        this.f32650c.onAdClosed();
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onAdShow(MBridgeIds mBridgeIds) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f32650c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdOpened();
            this.f32650c.reportAdImpression();
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onLoadSuccess(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoWithCodeListener
    public final void onShowFailWithCode(MBridgeIds mBridgeIds, int i7, String str) {
        AdError adErrorJ = g.j(i7, str);
        Log.w(MintegralMediationAdapter.TAG, adErrorJ.toString());
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f32650c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adErrorJ);
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onVideoAdClicked(MBridgeIds mBridgeIds) {
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f32650c;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoWithCodeListener
    public final void onVideoLoadFailWithCode(MBridgeIds mBridgeIds, int i7, String str) {
        AdError adErrorJ = g.j(i7, str);
        Log.w(MintegralMediationAdapter.TAG, adErrorJ.toString());
        this.f32649b.onFailure(adErrorJ);
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        this.f32650c = (MediationRewardedAdCallback) this.f32649b.onSuccess(this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public final void showAd(Context context) {
        MediationRewardedAdConfiguration mediationRewardedAdConfiguration = this.f32648a;
        switch (this.f32651d) {
            case 0:
                ((MBBidRewardVideoHandler) this.f32652e).playVideoMute(mediationRewardedAdConfiguration.getMediationExtras().getBoolean("mute_audio") ? 1 : 2);
                ((MBBidRewardVideoHandler) this.f32652e).showFromBid();
                break;
            default:
                ((MBRewardVideoHandler) this.f32652e).playVideoMute(mediationRewardedAdConfiguration.getMediationExtras().getBoolean("mute_audio") ? 1 : 2);
                ((MBRewardVideoHandler) this.f32652e).show();
                break;
        }
    }
}
