package G3;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.example.shortsky.ad.model.AdInfoModel;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements N3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PAGInterstitialAd f3243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AdInfoModel f3244b;

    @Override // N3.d
    public final void a(Activity context, N3.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f3243a == null || this.f3244b == null) {
            aVar.q(this.f3244b, "mInterstitialAd == null || mAdInfo == null");
            return;
        }
        if (context.isFinishing() || context.isDestroyed()) {
            return;
        }
        PAGInterstitialAd pAGInterstitialAd = this.f3243a;
        Intrinsics.checkNotNull(pAGInterstitialAd);
        pAGInterstitialAd.setAdInteractionListener(new C4015c(14, aVar, this, false));
        PAGInterstitialAd pAGInterstitialAd2 = this.f3243a;
        if (pAGInterstitialAd2 != null) {
            pAGInterstitialAd2.show(context);
        }
    }
}
