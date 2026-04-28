package H3;

import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N3.a f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f3803c;

    public c(N3.a aVar, AdInfoModel adInfoModel, d dVar) {
        this.f3801a = aVar;
        this.f3802b = adInfoModel;
        this.f3803c = dVar;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError adError) {
        Intrinsics.checkNotNullParameter(adError, "adError");
        N3.a aVar = this.f3801a;
        String message = adError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
        aVar.q(this.f3802b, message);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        Intrinsics.checkNotNullParameter(interstitialAd2, "interstitialAd");
        N3.a aVar = this.f3801a;
        AdInfoModel adInfoModel = this.f3802b;
        aVar.v(adInfoModel);
        d dVar = this.f3803c;
        dVar.f3804a = interstitialAd2;
        dVar.f3805b = adInfoModel;
        boolean z3 = M3.b.f5630a;
        M3.b.e(adInfoModel.getPosition(), dVar);
    }
}
