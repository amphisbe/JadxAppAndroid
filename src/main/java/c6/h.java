package c6;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements androidx.viewpager.widget.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f12155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12157c;

    public h(TabLayout tabLayout) {
        this.f12155a = new WeakReference(tabLayout);
    }

    @Override // androidx.viewpager.widget.h
    public final void onPageScrollStateChanged(int i7) {
        this.f12156b = this.f12157c;
        this.f12157c = i7;
        TabLayout tabLayout = (TabLayout) this.f12155a.get();
        if (tabLayout != null) {
            tabLayout.f20341T = this.f12157c;
        }
    }

    @Override // androidx.viewpager.widget.h
    public final void onPageScrolled(int i7, float f5, int i9) {
        TabLayout tabLayout = (TabLayout) this.f12155a.get();
        if (tabLayout != null) {
            int i10 = this.f12157c;
            tabLayout.h(i7, f5, i10 != 2 || this.f12156b == 1, (i10 == 2 && this.f12156b == 0) ? false : true, false);
        }
    }

    @Override // androidx.viewpager.widget.h
    public final void onPageSelected(int i7) {
        TabLayout tabLayout = (TabLayout) this.f12155a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i7 || i7 >= tabLayout.getTabCount()) {
            return;
        }
        int i9 = this.f12157c;
        tabLayout.f((i7 < 0 || i7 >= tabLayout.getTabCount()) ? null : (g) tabLayout.f20344b.get(i7), i9 == 0 || (i9 == 2 && this.f12156b == 0));
    }
}
