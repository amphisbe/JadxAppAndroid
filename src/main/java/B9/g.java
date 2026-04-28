package b9;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11811b;

    public /* synthetic */ g(Object obj, int i7) {
        this.f11810a = i7;
        this.f11811b = obj;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        switch (this.f11810a) {
            case 0:
                super.onAdFailedToLoad(loadAdError);
                ((i) this.f11811b).f11815c.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
                break;
            default:
                super.onAdFailedToLoad(loadAdError);
                ((f9.d) this.f11811b).f31925c.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        switch (this.f11810a) {
            case 0:
                InterstitialAd interstitialAd2 = interstitialAd;
                super.onAdLoaded(interstitialAd2);
                i iVar = (i) this.f11811b;
                iVar.f11815c.onAdLoaded();
                interstitialAd2.setFullScreenContentCallback(iVar.f11817e);
                iVar.f11814b.f11795b = interstitialAd2;
                X8.b bVar = iVar.f11801a;
                if (bVar != null) {
                    bVar.onAdLoaded();
                }
                break;
            default:
                InterstitialAd interstitialAd3 = interstitialAd;
                super.onAdLoaded(interstitialAd3);
                f9.d dVar = (f9.d) this.f11811b;
                dVar.f31925c.onAdLoaded();
                interstitialAd3.setFullScreenContentCallback(dVar.f31927e);
                dVar.f31924b.f11795b = interstitialAd3;
                X8.b bVar2 = dVar.f11801a;
                if (bVar2 != null) {
                    bVar2.onAdLoaded();
                }
                break;
        }
    }
}
