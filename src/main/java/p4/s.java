package p4;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f36009d;

    public s(v vVar) {
        this.f36009d = vVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        super.onPageSelected(i7);
        this.f36009d.o().f38163h = i7;
    }
}
