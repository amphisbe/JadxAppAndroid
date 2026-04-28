package s9;

import androidx.viewpager2.widget.ViewPager2;
import com.zhpan.bannerview.BannerViewPager;
import p4.i;

/* JADX INFO: renamed from: s9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4416a extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BannerViewPager f37282d;

    public C4416a(BannerViewPager bannerViewPager) {
        this.f37282d = bannerViewPager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i7) {
        super.onPageScrollStateChanged(i7);
        BannerViewPager bannerViewPager = this.f37282d;
        x9.a aVar = bannerViewPager.f30883d;
        i iVar = bannerViewPager.j;
        if (iVar != null) {
            iVar.onPageScrollStateChanged(i7);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i7, float f5, int i9) {
        super.onPageScrolled(i7, f5, i9);
        BannerViewPager bannerViewPager = this.f37282d;
        int size = bannerViewPager.f30888i.f37283i.size();
        bannerViewPager.f30886g.a().getClass();
        int iS = com.bumptech.glide.e.s(i7, size);
        if (size > 0) {
            i iVar = bannerViewPager.j;
            if (iVar != null) {
                iVar.onPageScrolled(iS, f5, i9);
            }
            x9.a aVar = bannerViewPager.f30883d;
            if (aVar != null) {
                aVar.onPageScrolled(iS, f5, i9);
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        super.onPageSelected(i7);
        BannerViewPager bannerViewPager = this.f37282d;
        int size = bannerViewPager.f30888i.f37283i.size();
        boolean z3 = bannerViewPager.f30886g.a().f37501b;
        int iS = com.bumptech.glide.e.s(i7, size);
        bannerViewPager.f30880a = iS;
        if (size > 0 && z3 && (i7 == 0 || i7 == 999)) {
            if (bannerViewPager.e()) {
                bannerViewPager.f30885f.setCurrentItem((500 - (500 % bannerViewPager.f30888i.f37283i.size())) + iS, false);
            } else {
                bannerViewPager.f30885f.setCurrentItem(iS, false);
            }
        }
        i iVar = bannerViewPager.j;
        if (iVar != null) {
            iVar.onPageSelected(bannerViewPager.f30880a);
        }
        x9.a aVar = bannerViewPager.f30883d;
        if (aVar != null) {
            aVar.onPageSelected(bannerViewPager.f30880a);
        }
    }
}
