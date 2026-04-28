package H3;

import F0.C0470q;
import G0.m;
import android.app.Activity;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends RewardedAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0.c f3825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f3827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f3828d;

    public j(J0.c cVar, AdInfoModel adInfoModel, Activity activity, Ref.ObjectRef objectRef) {
        this.f3825a = cVar;
        this.f3826b = adInfoModel;
        this.f3827c = activity;
        this.f3828d = objectRef;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError adError) {
        Intrinsics.checkNotNullParameter(adError, "adError");
        J0.c cVar = this.f3825a;
        String message = adError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
        cVar.q(this.f3826b, message);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(RewardedAd rewardedAd) {
        RewardedAd rewardedAd2 = rewardedAd;
        Intrinsics.checkNotNullParameter(rewardedAd2, "rewardedAd");
        J0.c cVar = this.f3825a;
        AdInfoModel adInfoModel = this.f3826b;
        cVar.v(adInfoModel);
        rewardedAd2.setFullScreenContentCallback(new a(3, cVar, adInfoModel));
        rewardedAd2.setOnPaidEventListener(new m(4, adInfoModel, rewardedAd2, this.f3828d));
        rewardedAd2.show(this.f3827c, new C0470q(9, cVar, adInfoModel));
    }
}
