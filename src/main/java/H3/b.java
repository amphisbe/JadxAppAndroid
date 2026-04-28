package H3;

import G0.m;
import android.app.Activity;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M3.a f3797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f3799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f3800d;

    public b(M3.a aVar, AdInfoModel adInfoModel, Activity activity, Ref.ObjectRef objectRef) {
        this.f3797a = aVar;
        this.f3798b = adInfoModel;
        this.f3799c = activity;
        this.f3800d = objectRef;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError adError) {
        Intrinsics.checkNotNullParameter(adError, "adError");
        M3.a aVar = this.f3797a;
        String message = adError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
        aVar.q(this.f3798b, message);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        Intrinsics.checkNotNullParameter(interstitialAd2, "interstitialAd");
        M3.a aVar = this.f3797a;
        AdInfoModel adInfoModel = this.f3798b;
        aVar.v(adInfoModel);
        interstitialAd2.setFullScreenContentCallback(new a(0, aVar, adInfoModel));
        interstitialAd2.setOnPaidEventListener(new m(1, adInfoModel, interstitialAd2, this.f3800d));
        interstitialAd2.show(this.f3799c);
    }
}
