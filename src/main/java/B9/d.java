package b9;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.unity3d.services.banners.BannerView;
import f9.C3474a;
import f9.C3475b;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends AdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11805b;

    public /* synthetic */ d(Object obj, int i7) {
        this.f11804a = i7;
        this.f11805b = obj;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        switch (this.f11804a) {
            case 0:
                super.onAdClicked();
                ((e) this.f11805b).f11806b.onAdClicked();
                break;
            default:
                super.onAdClicked();
                ((C3475b) this.f11805b).f31920b.onAdClicked();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        switch (this.f11804a) {
            case 0:
                super.onAdClosed();
                ((e) this.f11805b).f11806b.onAdClosed();
                break;
            default:
                super.onAdClosed();
                ((C3475b) this.f11805b).f31920b.onAdClosed();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        AdView adView;
        AdView adView2;
        switch (this.f11804a) {
            case 0:
                super.onAdFailedToLoad(loadAdError);
                e eVar = (e) this.f11805b;
                c cVar = eVar.f11807c;
                BannerView bannerView = cVar.f11802h;
                if (bannerView != null && (adView = cVar.k) != null) {
                    bannerView.removeView(adView);
                }
                eVar.f11806b.onAdFailedToLoad(loadAdError.getCode(), loadAdError.getMessage());
                break;
            default:
                super.onAdFailedToLoad(loadAdError);
                C3475b c3475b = (C3475b) this.f11805b;
                C3474a c3474a = c3475b.f31921c;
                BannerView bannerView2 = c3474a.f31918h;
                if (bannerView2 != null && (adView2 = c3474a.k) != null) {
                    bannerView2.removeView(adView2);
                }
                c3475b.f31920b.onAdFailedToLoad(loadAdError.getCode(), loadAdError.getMessage());
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        switch (this.f11804a) {
            case 0:
                super.onAdImpression();
                ((e) this.f11805b).f11806b.onAdImpression();
                break;
            default:
                super.onAdImpression();
                ((C3475b) this.f11805b).f31920b.onAdImpression();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        switch (this.f11804a) {
            case 0:
                super.onAdLoaded();
                ((e) this.f11805b).f11806b.onAdLoaded();
                break;
            default:
                super.onAdLoaded();
                ((C3475b) this.f11805b).f31920b.onAdLoaded();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        switch (this.f11804a) {
            case 0:
                super.onAdOpened();
                ((e) this.f11805b).f11806b.onAdOpened();
                break;
            default:
                super.onAdOpened();
                ((C3475b) this.f11805b).f31920b.onAdOpened();
                break;
        }
    }
}
