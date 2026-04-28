package H3;

import G0.m;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AppOpenAd.AppOpenAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f3806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N6.e f3807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f3808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f3809d;

    public e(f fVar, N6.e eVar, AdInfoModel adInfoModel, Ref.ObjectRef objectRef) {
        this.f3806a = fVar;
        this.f3807b = eVar;
        this.f3808c = adInfoModel;
        this.f3809d = objectRef;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        Intrinsics.checkNotNullParameter(loadAdError, "loadAdError");
        this.f3806a.f3812c = false;
        N6.e eVar = this.f3807b;
        String message = loadAdError.getMessage();
        Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
        eVar.q(this.f3808c, message);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AppOpenAd appOpenAd) {
        AppOpenAd ad = appOpenAd;
        Intrinsics.checkNotNullParameter(ad, "ad");
        f fVar = this.f3806a;
        fVar.f3811b = ad;
        fVar.f3812c = false;
        fVar.f3814e = new Date().getTime();
        N6.e eVar = this.f3807b;
        AdInfoModel adInfoModel = this.f3808c;
        eVar.v(adInfoModel);
        ad.setOnPaidEventListener(new m(2, adInfoModel, ad, this.f3809d));
    }
}
