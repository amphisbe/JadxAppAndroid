package J3;

import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.example.shortsky.ad.model.AdInfoModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements MaxRewardedAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0.c f4340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f4341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f4342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaxRewardedAd f4343d;

    public d(J0.c cVar, AdInfoModel adInfoModel, Activity activity, MaxRewardedAd maxRewardedAd) {
        this.f4340a = cVar;
        this.f4341b = adInfoModel;
        this.f4342c = activity;
        this.f4343d = maxRewardedAd;
    }

    @Override // com.applovin.mediation.MaxAdListener
    public final void onAdClicked(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.f4340a.w(this.f4341b);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public final void onAdDisplayFailed(MaxAd ad, MaxError error) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(error, "error");
        J0.c cVar = this.f4340a;
        StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
        AdInfoModel adInfoModel = this.f4341b;
        sbP.append(adInfoModel);
        cVar.q(adInfoModel, sbP.toString());
    }

    @Override // com.applovin.mediation.MaxAdListener
    public final void onAdDisplayed(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.f4340a.f(this.f4341b);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public final void onAdHidden(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.f4340a.t(this.f4341b);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public final void onAdLoadFailed(String adUnitId, MaxError error) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(error, "error");
        J0.c cVar = this.f4340a;
        StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
        AdInfoModel adInfoModel = this.f4341b;
        sbP.append(adInfoModel);
        cVar.q(adInfoModel, sbP.toString());
    }

    @Override // com.applovin.mediation.MaxAdListener
    public final void onAdLoaded(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        J0.c cVar = this.f4340a;
        AdInfoModel adInfoModel = this.f4341b;
        cVar.v(adInfoModel);
        Activity activity = this.f4342c;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            MaxRewardedAd maxRewardedAd = this.f4343d;
            if (maxRewardedAd.isReady()) {
                maxRewardedAd.showAd(adInfoModel.getPosition(), activity);
                return;
            }
        }
        cVar.q(adInfoModel, "not ready");
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public final void onUserRewarded(MaxAd p02, MaxReward p12) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        Intrinsics.checkNotNullParameter(p12, "p1");
        this.f4340a.r(this.f4341b);
    }
}
