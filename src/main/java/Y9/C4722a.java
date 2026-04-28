package y9;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: y9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4722a extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC4723b f39802d;

    public C4722a(AbstractC4723b abstractC4723b) {
        this.f39802d = abstractC4723b;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i7) {
        this.f39802d.getClass();
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i7, float f5, int i9) {
        this.f39802d.onPageScrolled(i7, f5, i9);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        this.f39802d.onPageSelected(i7);
    }
}
