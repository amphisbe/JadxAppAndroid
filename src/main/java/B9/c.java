package b9;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.unity3d.services.banners.BannerView;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AbstractC0982a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BannerView f11802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11803i;
    public int j;
    public AdView k;

    @Override // b9.AbstractC0982a
    public final void b(AdRequest adRequest) {
        AdView adView;
        BannerView bannerView = this.f11802h;
        if (bannerView == null || (adView = this.k) == null) {
            return;
        }
        bannerView.addView(adView);
        adView.setAdSize(new AdSize(this.f11803i, this.j));
        adView.setAdUnitId(this.f11797d.f8486c);
        adView.setAdListener(((e) ((AbstractC0983b) this.f11800g)).f11808d);
        adView.loadAd(adRequest);
    }
}
