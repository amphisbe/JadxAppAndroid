package J3;

import A0.s;
import android.widget.FrameLayout;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.example.shortsky.ad.model.AdInfoModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends MaxNativeAdListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f4334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f4335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f4336i;
    public final /* synthetic */ FrameLayout j;

    public b(s sVar, AdInfoModel adInfoModel, c cVar, FrameLayout frameLayout) {
        this.f4334g = sVar;
        this.f4335h = adInfoModel;
        this.f4336i = cVar;
        this.j = frameLayout;
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public final void onNativeAdClicked(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.f4334g.w(this.f4335h);
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public final void onNativeAdExpired(MaxAd nativeAd) {
        Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public final void onNativeAdLoadFailed(String adUnitId, MaxError error) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(error, "error");
        s sVar = this.f4334g;
        StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
        AdInfoModel adInfoModel = this.f4335h;
        sbP.append(adInfoModel);
        sVar.q(adInfoModel, sbP.toString());
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public final void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd ad) {
        N3.c cVar;
        Intrinsics.checkNotNullParameter(ad, "ad");
        s sVar = this.f4334g;
        AdInfoModel adInfoModel = this.f4335h;
        sVar.v(adInfoModel);
        c ad2 = this.f4336i;
        if (ad2.f4339c != null) {
            MaxNativeAdLoader maxNativeAdLoader = ad2.f4337a;
            if (maxNativeAdLoader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nativeAdLoader");
                maxNativeAdLoader = null;
            }
            maxNativeAdLoader.destroy(ad2.f4339c);
        }
        ad2.f4339c = ad;
        FrameLayout frameLayout = this.j;
        frameLayout.removeAllViews();
        frameLayout.addView(maxNativeAdView);
        sVar.f(adInfoModel);
        LinkedHashMap linkedHashMap = O3.d.f6117a;
        String key = adInfoModel.getDestroyKey();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(ad2, "ad");
        if (key.length() == 0) {
            return;
        }
        LinkedHashMap linkedHashMap2 = O3.d.f6117a;
        if (linkedHashMap2.containsKey(key) && (cVar = (N3.c) linkedHashMap2.get(key)) != null) {
            cVar.destroy();
        }
        linkedHashMap2.put(key, ad2);
    }
}
