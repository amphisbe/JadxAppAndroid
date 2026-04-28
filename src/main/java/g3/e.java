package G3;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.example.shortsky.ad.model.AdInfoModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements PAGRewardedAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0.c f3247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f3249c;

    public e(J0.c cVar, AdInfoModel adInfoModel, Activity activity) {
        this.f3247a = cVar;
        this.f3248b = adInfoModel;
        this.f3249c = activity;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
        PAGRewardedAd rewardedAd = pAGRewardedAd;
        Intrinsics.checkNotNullParameter(rewardedAd, "rewardedAd");
        J0.c cVar = this.f3247a;
        AdInfoModel adInfoModel = this.f3248b;
        cVar.v(adInfoModel);
        Activity activity = this.f3249c;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        rewardedAd.setAdInteractionListener(new d(cVar, adInfoModel));
        rewardedAd.show(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        J0.c cVar = this.f3247a;
        StringBuilder sbP = Z1.a.p(i7, "code=", ",message=", message, " - ");
        AdInfoModel adInfoModel = this.f3248b;
        sbP.append(adInfoModel);
        cVar.q(adInfoModel, sbP.toString());
    }
}
