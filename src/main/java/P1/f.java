package P1;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f6280d;

    public f(i iVar) {
        this.f6280d = iVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i7) {
        this.f6280d.b(false);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        this.f6280d.b(false);
    }
}
