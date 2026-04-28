package b9;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11813b;

    public /* synthetic */ h(Object obj, int i7) {
        this.f11812a = i7;
        this.f11813b = obj;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        switch (this.f11812a) {
            case 0:
                super.onAdClicked();
                ((i) this.f11813b).f11815c.onAdClicked();
                break;
            case 1:
                super.onAdClicked();
                ((k) this.f11813b).f11821c.onAdClicked();
                break;
            case 2:
                super.onAdClicked();
                ((f9.d) this.f11813b).f31925c.onAdClicked();
                break;
            default:
                super.onAdClicked();
                ((f9.e) this.f11813b).f31929c.onAdClicked();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        switch (this.f11812a) {
            case 0:
                super.onAdDismissedFullScreenContent();
                ((i) this.f11813b).f11815c.onAdClosed();
                break;
            case 1:
                super.onAdDismissedFullScreenContent();
                ((k) this.f11813b).f11821c.onAdClosed();
                break;
            case 2:
                super.onAdDismissedFullScreenContent();
                ((f9.d) this.f11813b).f31925c.onAdClosed();
                break;
            default:
                super.onAdDismissedFullScreenContent();
                ((f9.e) this.f11813b).f31929c.onAdClosed();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        switch (this.f11812a) {
            case 0:
                super.onAdFailedToShowFullScreenContent(adError);
                ((i) this.f11813b).f11815c.onAdFailedToShow(adError.getCode(), adError.toString());
                break;
            case 1:
                super.onAdFailedToShowFullScreenContent(adError);
                ((k) this.f11813b).f11821c.onAdFailedToShow(adError.getCode(), adError.toString());
                break;
            case 2:
                super.onAdFailedToShowFullScreenContent(adError);
                ((f9.d) this.f11813b).f31925c.onAdFailedToShow(adError.getCode(), adError.toString());
                break;
            default:
                super.onAdFailedToShowFullScreenContent(adError);
                ((f9.e) this.f11813b).f31929c.onAdFailedToShow(adError.getCode(), adError.toString());
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        switch (this.f11812a) {
            case 0:
                super.onAdImpression();
                ((i) this.f11813b).f11815c.onAdImpression();
                break;
            case 1:
                super.onAdImpression();
                ((k) this.f11813b).f11821c.onAdImpression();
                break;
            case 2:
                super.onAdImpression();
                ((f9.d) this.f11813b).f31925c.onAdImpression();
                break;
            default:
                super.onAdImpression();
                ((f9.e) this.f11813b).f31929c.onAdImpression();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        switch (this.f11812a) {
            case 0:
                super.onAdShowedFullScreenContent();
                ((i) this.f11813b).f11815c.onAdOpened();
                break;
            case 1:
                super.onAdShowedFullScreenContent();
                ((k) this.f11813b).f11821c.onAdOpened();
                break;
            case 2:
                super.onAdShowedFullScreenContent();
                ((f9.d) this.f11813b).f31925c.onAdOpened();
                break;
            default:
                super.onAdShowedFullScreenContent();
                ((f9.e) this.f11813b).f31929c.onAdOpened();
                break;
        }
    }
}
