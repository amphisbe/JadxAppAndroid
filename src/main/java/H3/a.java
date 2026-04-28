package H3;

import com.example.shortsky.ad.model.AdInfoModel;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3796c;

    public /* synthetic */ a(int i7, Object obj, Object obj2) {
        this.f3794a = i7;
        this.f3795b = obj;
        this.f3796c = obj2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdClicked() {
        switch (this.f3794a) {
            case 0:
                ((M3.a) this.f3795b).w((AdInfoModel) this.f3796c);
                break;
            case 1:
                N3.a aVar = (N3.a) this.f3795b;
                AdInfoModel adInfoModel = ((d) this.f3796c).f3805b;
                Intrinsics.checkNotNull(adInfoModel);
                aVar.w(adInfoModel);
                break;
            case 2:
                AdInfoModel adInfoModel2 = ((f) this.f3795b).f3810a;
                if (adInfoModel2 != null) {
                    ((N3.a) this.f3796c).w(adInfoModel2);
                }
                break;
            case 3:
                ((J0.c) this.f3795b).w((AdInfoModel) this.f3796c);
                break;
            default:
                super.onAdClicked();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        switch (this.f3794a) {
            case 0:
                ((M3.a) this.f3795b).t((AdInfoModel) this.f3796c);
                break;
            case 1:
                N3.a aVar = (N3.a) this.f3795b;
                d dVar = (d) this.f3796c;
                AdInfoModel adInfoModel = dVar.f3805b;
                Intrinsics.checkNotNull(adInfoModel);
                aVar.t(adInfoModel);
                dVar.f3804a = null;
                break;
            case 2:
                f fVar = (f) this.f3795b;
                fVar.f3811b = null;
                fVar.f3813d = false;
                AdInfoModel adInfoModel2 = fVar.f3810a;
                if (adInfoModel2 != null) {
                    ((N3.a) this.f3796c).t(adInfoModel2);
                }
                break;
            case 3:
                ((J0.c) this.f3795b).t((AdInfoModel) this.f3796c);
                break;
            default:
                ((MediationInterstitialListener) this.f3796c).onAdClosed((AbstractAdViewAdapter) this.f3795b);
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdFailedToShowFullScreenContent(AdError adError) {
        switch (this.f3794a) {
            case 0:
                Intrinsics.checkNotNullParameter(adError, "adError");
                M3.a aVar = (M3.a) this.f3795b;
                String message = adError.getMessage();
                Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                aVar.q((AdInfoModel) this.f3796c, message);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(adError, "adError");
                N3.a aVar2 = (N3.a) this.f3795b;
                d dVar = (d) this.f3796c;
                AdInfoModel adInfoModel = dVar.f3805b;
                Intrinsics.checkNotNull(adInfoModel);
                String message2 = adError.getMessage();
                Intrinsics.checkNotNullExpressionValue(message2, "getMessage(...)");
                aVar2.q(adInfoModel, message2);
                dVar.f3804a = null;
                break;
            case 2:
                Intrinsics.checkNotNullParameter(adError, "adError");
                f fVar = (f) this.f3795b;
                fVar.f3811b = null;
                fVar.f3813d = false;
                AdInfoModel adInfoModel2 = fVar.f3810a;
                if (adInfoModel2 != null) {
                    N3.a aVar3 = (N3.a) this.f3796c;
                    String message3 = adError.getMessage();
                    Intrinsics.checkNotNullExpressionValue(message3, "getMessage(...)");
                    aVar3.q(adInfoModel2, message3);
                }
                break;
            case 3:
                Intrinsics.checkNotNullParameter(adError, "adError");
                J0.c cVar = (J0.c) this.f3795b;
                String message4 = adError.getMessage();
                Intrinsics.checkNotNullExpressionValue(message4, "getMessage(...)");
                cVar.q((AdInfoModel) this.f3796c, message4);
                break;
            default:
                super.onAdFailedToShowFullScreenContent(adError);
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdImpression() {
        switch (this.f3794a) {
            case 0:
            case 1:
            case 3:
                break;
            case 2:
            default:
                super.onAdImpression();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        switch (this.f3794a) {
            case 0:
                ((M3.a) this.f3795b).f((AdInfoModel) this.f3796c);
                break;
            case 1:
                N3.a aVar = (N3.a) this.f3795b;
                AdInfoModel adInfoModel = ((d) this.f3796c).f3805b;
                Intrinsics.checkNotNull(adInfoModel);
                aVar.f(adInfoModel);
                break;
            case 2:
                AdInfoModel adInfoModel2 = ((f) this.f3795b).f3810a;
                if (adInfoModel2 != null) {
                    ((N3.a) this.f3796c).f(adInfoModel2);
                }
                break;
            case 3:
                ((J0.c) this.f3795b).f((AdInfoModel) this.f3796c);
                break;
            default:
                ((MediationInterstitialListener) this.f3796c).onAdOpened((AbstractAdViewAdapter) this.f3795b);
                break;
        }
    }

    public a(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f3794a = 4;
        this.f3795b = abstractAdViewAdapter;
        this.f3796c = mediationInterstitialListener;
    }
}
