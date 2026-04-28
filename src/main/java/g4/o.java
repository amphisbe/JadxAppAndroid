package g4;

import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.sdk.shortplay.api.PSSDK;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f32294d;

    public o(p pVar) {
        this.f32294d = pVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i7) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f32294d.f32302M;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onItemSelected(i7, PSSDK.ShortPlayDetailPageListener.ItemType.VIDEO, i7 + 1);
        }
    }
}
