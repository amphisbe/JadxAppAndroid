package t4;

import androidx.viewpager2.widget.ViewPager2;
import com.example.shortsky.modules.main.MainActivity;
import y4.s;

/* JADX INFO: renamed from: t4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4441b extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f37435d;

    public C4441b(MainActivity mainActivity) {
        this.f37435d = mainActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        MainActivity.f19344f.getClass();
        MainActivity.f19346h = i7;
        MainActivity mainActivity = this.f37435d;
        if (i7 == mainActivity.f19348e.size() - 1) {
            mainActivity.t(false);
        } else if (i7 == 2) {
            s.f39377P = true;
        }
        mainActivity.s(true);
    }
}
