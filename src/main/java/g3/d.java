package G3;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.example.shortsky.ad.model.AdInfoModel;
import h8.EnumC3630a;
import kotlin.jvm.internal.Intrinsics;
import m8.InterfaceC3925a;
import y0.AbstractC4653o;
import y2.g;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements PAGRewardedAdInteractionListener, InterfaceC3925a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0.c f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3246b;

    public /* synthetic */ d(J0.c cVar, AdInfoModel adInfoModel) {
        this.f3245a = cVar;
        this.f3246b = adInfoModel;
    }

    @Override // o8.InterfaceC4126a
    public void onAdClick() {
        this.f3245a.w(this.f3246b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        this.f3245a.w(this.f3246b);
    }

    @Override // o8.InterfaceC4126a
    public void onAdClose() {
        g.a("kwai", "onAdClose");
        this.f3245a.t(this.f3246b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        this.f3245a.t(this.f3246b);
    }

    @Override // o8.InterfaceC4126a
    public void onAdPlayComplete() {
        g.a("kwai", "onAdPlayComplete");
    }

    @Override // o8.InterfaceC4126a
    public void onAdShow() {
        this.f3245a.f(this.f3246b);
    }

    @Override // o8.InterfaceC4126a
    public void onAdShowFailed(EnumC3630a kwaiError) {
        Intrinsics.checkNotNullParameter(kwaiError, "kwaiError");
        StringBuilder sbP = Z1.a.p(kwaiError.f32819a, "code=", " msg=", kwaiError.f32820b, " - ");
        AdInfoModel adInfoModel = this.f3246b;
        sbP.append(adInfoModel);
        g.a("kwai", sbP.toString());
        J0.c cVar = this.f3245a;
        String str = kwaiError.f32820b;
        StringBuilder sb2 = new StringBuilder("code=");
        AbstractC4653o.c(kwaiError.f32819a, " msg=", str, " - ", sb2);
        sb2.append(adInfoModel);
        cVar.q(adInfoModel, sb2.toString());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        this.f3245a.f(this.f3246b);
    }

    @Override // m8.InterfaceC3925a
    public void onRewardEarned() {
        g.a("kwai", "onRewardEarned");
        this.f3245a.r(this.f3246b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
    public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
        this.f3245a.r(this.f3246b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
    public void onUserEarnedRewardFail(int i7, String str) {
    }
}
