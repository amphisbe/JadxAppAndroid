package H3;

import F0.r;
import android.app.Activity;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements N3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterstitialAd f3804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AdInfoModel f3805b;

    @Override // N3.d
    public final void a(Activity context, N3.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f3804a == null || this.f3805b == null) {
            aVar.q(this.f3805b, "mInterstitialAd == null || mAdInfo == null");
            return;
        }
        if (context.isFinishing() || context.isDestroyed()) {
            return;
        }
        InterstitialAd interstitialAd = this.f3804a;
        Intrinsics.checkNotNull(interstitialAd);
        interstitialAd.setFullScreenContentCallback(new a(1, aVar, this));
        InterstitialAd interstitialAd2 = this.f3804a;
        if (interstitialAd2 != null) {
            interstitialAd2.setOnPaidEventListener(new r(this, 2));
        }
        InterstitialAd interstitialAd3 = this.f3804a;
        if (interstitialAd3 != null) {
            interstitialAd3.show(context);
        }
    }

    public final void b(Activity context, AdInfoModel adInfo, N3.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        String code = adInfo.getCode();
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        Intrinsics.checkNotNullExpressionValue(adRequestBuild, "build(...)");
        InterstitialAd.load(context.getApplicationContext(), code, adRequestBuild, new c(aVar, adInfo, this));
    }
}
