package b9;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends RewardedAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11819b;

    public /* synthetic */ j(Object obj, int i7) {
        this.f11818a = i7;
        this.f11819b = obj;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        switch (this.f11818a) {
            case 0:
                super.onAdFailedToLoad(loadAdError);
                ((k) this.f11819b).f11821c.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
                break;
            default:
                super.onAdFailedToLoad(loadAdError);
                ((f9.e) this.f11819b).f31929c.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(RewardedAd rewardedAd) {
        switch (this.f11818a) {
            case 0:
                RewardedAd rewardedAd2 = rewardedAd;
                super.onAdLoaded(rewardedAd2);
                k kVar = (k) this.f11819b;
                kVar.f11821c.onAdLoaded();
                rewardedAd2.setFullScreenContentCallback(kVar.f11824f);
                kVar.f11820b.f11795b = rewardedAd2;
                X8.b bVar = kVar.f11801a;
                if (bVar != null) {
                    bVar.onAdLoaded();
                }
                break;
            default:
                RewardedAd rewardedAd3 = rewardedAd;
                super.onAdLoaded(rewardedAd3);
                f9.e eVar = (f9.e) this.f11819b;
                eVar.f31929c.onAdLoaded();
                rewardedAd3.setFullScreenContentCallback(eVar.f31932f);
                eVar.f31928b.f11795b = rewardedAd3;
                X8.b bVar2 = eVar.f11801a;
                if (bVar2 != null) {
                    bVar2.onAdLoaded();
                }
                break;
        }
    }
}
