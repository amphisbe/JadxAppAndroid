package G3;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.example.shortsky.ad.model.AdInfoModel;
import h8.EnumC3630a;
import k8.InterfaceC3785a;
import kotlin.jvm.internal.Intrinsics;
import y0.AbstractC4653o;
import y2.g;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements PAGInterstitialAdInteractionListener, InterfaceC3785a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M3.a f3237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3238b;

    public /* synthetic */ a(M3.a aVar, AdInfoModel adInfoModel) {
        this.f3237a = aVar;
        this.f3238b = adInfoModel;
    }

    @Override // o8.InterfaceC4126a
    public void onAdClick() {
        this.f3237a.w(this.f3238b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        this.f3237a.w(this.f3238b);
    }

    @Override // o8.InterfaceC4126a
    public void onAdClose() {
        g.a("kwai", "onAdClose");
        this.f3237a.t(this.f3238b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        this.f3237a.t(this.f3238b);
    }

    @Override // o8.InterfaceC4126a
    public void onAdPlayComplete() {
        g.a("kwai", "onAdPlayComplete");
    }

    @Override // o8.InterfaceC4126a
    public void onAdShow() {
        this.f3237a.f(this.f3238b);
    }

    @Override // o8.InterfaceC4126a
    public void onAdShowFailed(EnumC3630a kwaiError) {
        Intrinsics.checkNotNullParameter(kwaiError, "kwaiError");
        StringBuilder sbP = Z1.a.p(kwaiError.f32819a, "code=", " msg=", kwaiError.f32820b, " - ");
        AdInfoModel adInfoModel = this.f3238b;
        sbP.append(adInfoModel);
        g.a("kwai", sbP.toString());
        M3.a aVar = this.f3237a;
        String str = kwaiError.f32820b;
        StringBuilder sb2 = new StringBuilder("code=");
        AbstractC4653o.c(kwaiError.f32819a, " msg=", str, " - ", sb2);
        sb2.append(adInfoModel);
        aVar.q(adInfoModel, sb2.toString());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        this.f3237a.f(this.f3238b);
    }
}
