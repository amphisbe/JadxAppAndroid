package p4;

import androidx.viewpager2.widget.ViewPager2;
import com.example.shortsky.model.HomeBannerModel;
import com.zhpan.bannerview.BannerViewPager;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BannerViewPager f35989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f35990e;

    public i(BannerViewPager bannerViewPager, m mVar) {
        this.f35989d = bannerViewPager;
        this.f35990e = mVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        BannerViewPager bannerViewPager = this.f35989d;
        if (bannerViewPager.getData().isEmpty()) {
            return;
        }
        this.f35990e.u((HomeBannerModel) bannerViewPager.getData().get(i7));
    }
}
