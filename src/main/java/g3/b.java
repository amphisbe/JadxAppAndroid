package G3;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.example.shortsky.ad.model.AdInfoModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements PAGInterstitialAdLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N3.a f3241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3242d;

    public /* synthetic */ b(N3.a aVar, AdInfoModel adInfoModel, Object obj, int i7) {
        this.f3239a = i7;
        this.f3241c = aVar;
        this.f3240b = adInfoModel;
        this.f3242d = obj;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
        Object obj = this.f3242d;
        AdInfoModel adInfoModel = this.f3240b;
        N3.a aVar = this.f3241c;
        switch (this.f3239a) {
            case 0:
                PAGInterstitialAd interstitialAd = pAGInterstitialAd;
                Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
                M3.a aVar2 = (M3.a) aVar;
                aVar2.v(adInfoModel);
                Activity activity = (Activity) obj;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    interstitialAd.setAdInteractionListener(new a(aVar2, adInfoModel));
                    interstitialAd.show(activity);
                    break;
                }
                break;
            default:
                PAGInterstitialAd interstitialAd2 = pAGInterstitialAd;
                Intrinsics.checkNotNullParameter(interstitialAd2, "interstitialAd");
                ((M3.a) aVar).v(adInfoModel);
                c cVar = (c) obj;
                cVar.f3243a = interstitialAd2;
                cVar.f3244b = adInfoModel;
                boolean z3 = M3.b.f5630a;
                M3.b.e(adInfoModel.getPosition(), cVar);
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
    public final void onError(int i7, String message) {
        switch (this.f3239a) {
            case 0:
                Intrinsics.checkNotNullParameter(message, "message");
                M3.a aVar = (M3.a) this.f3241c;
                StringBuilder sbP = Z1.a.p(i7, "code=", ",message=", message, " - ");
                AdInfoModel adInfoModel = this.f3240b;
                sbP.append(adInfoModel);
                aVar.q(adInfoModel, sbP.toString());
                break;
            default:
                Intrinsics.checkNotNullParameter(message, "message");
                M3.a aVar2 = (M3.a) this.f3241c;
                StringBuilder sbP2 = Z1.a.p(i7, "code=", ",message=", message, " - ");
                AdInfoModel adInfoModel2 = this.f3240b;
                sbP2.append(adInfoModel2);
                aVar2.q(adInfoModel2, sbP2.toString());
                c cVar = (c) this.f3242d;
                cVar.f3243a = null;
                cVar.f3244b = null;
                break;
        }
    }
}
