package T3;

import androidx.viewpager2.widget.ViewPager2;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicIndicator f7547d;

    public o(MagicIndicator magicIndicator) {
        this.f7547d = magicIndicator;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i7) {
        super.onPageScrollStateChanged(i7);
        Jb.a aVar = this.f7547d.f35220a;
        if (aVar != null) {
            Lb.b bVar = (Lb.b) aVar;
            if (bVar.f5442e != null) {
                bVar.f5443f.f4157g = i7;
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i7, float f5, int i9) {
        super.onPageScrolled(i7, f5, i9);
        Jb.a aVar = this.f7547d.f35220a;
        if (aVar != null) {
            ((Lb.b) aVar).b(f5, i7);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        super.onPageSelected(i7);
        Jb.a aVar = this.f7547d.f35220a;
        if (aVar != null) {
            ((Lb.b) aVar).c(i7);
        }
    }
}
