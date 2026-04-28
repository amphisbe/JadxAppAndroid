package J3;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.example.shortsky.ad.model.AdInfoModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements MaxAdRevenueListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f4333b;

    public /* synthetic */ a(AdInfoModel adInfoModel, int i7) {
        this.f4332a = i7;
        this.f4333b = adInfoModel;
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public final void onAdRevenuePaid(MaxAd maxAd) {
        switch (this.f4332a) {
            case 0:
                AdInfoModel adInfo = this.f4333b;
                Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
                Intrinsics.checkNotNullParameter(maxAd, "maxAd");
                O3.c.b(maxAd, adInfo);
                O3.c.d(maxAd);
                break;
            case 1:
                AdInfoModel adInfo2 = this.f4333b;
                Intrinsics.checkNotNullParameter(adInfo2, "$adInfo");
                Intrinsics.checkNotNullParameter(maxAd, "maxAd");
                O3.c.b(maxAd, adInfo2);
                O3.c.d(maxAd);
                break;
            case 2:
                AdInfoModel adInfo3 = this.f4333b;
                Intrinsics.checkNotNullParameter(adInfo3, "$adInfo");
                Intrinsics.checkNotNullParameter(maxAd, "maxAd");
                O3.c.b(maxAd, adInfo3);
                O3.c.d(maxAd);
                break;
            case 3:
                AdInfoModel adInfo4 = this.f4333b;
                Intrinsics.checkNotNullParameter(adInfo4, "$adInfo");
                Intrinsics.checkNotNullParameter(maxAd, "maxAd");
                O3.c.b(maxAd, adInfo4);
                O3.c.d(maxAd);
                break;
            default:
                AdInfoModel adInfo5 = this.f4333b;
                Intrinsics.checkNotNullParameter(adInfo5, "$adInfo");
                Intrinsics.checkNotNullParameter(maxAd, "maxAd");
                O3.c.b(maxAd, adInfo5);
                O3.c.d(maxAd);
                break;
        }
    }
}
