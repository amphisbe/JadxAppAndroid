package f9;

import b9.AbstractC0982a;
import b9.AbstractC0983b;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.unity3d.services.banners.BannerView;

/* JADX INFO: renamed from: f9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3474a extends AbstractC0982a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BannerView f31918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f31919i;
    public int j;
    public AdView k;

    @Override // b9.AbstractC0982a
    public final void b(AdRequest adRequest) {
        AdView adView;
        BannerView bannerView = this.f31918h;
        if (bannerView == null || (adView = this.k) == null) {
            return;
        }
        bannerView.addView(adView);
        adView.setAdSize(new AdSize(this.f31919i, this.j));
        adView.setAdUnitId(this.f11797d.f8486c);
        adView.setAdListener(((C3475b) ((AbstractC0983b) this.f11800g)).f31922d);
        adView.loadAd(adRequest);
    }
}
