package v9;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements ViewPager2.PageTransformer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f38345a;

    public b(float f5) {
        this.f38345a = f5;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public final void transformPage(View view, float f5) {
        int width = view.getWidth();
        view.setPivotY(view.getHeight() / 2.0f);
        float f10 = width;
        view.setPivotX(f10 / 2.0f);
        float f11 = this.f38345a;
        if (f5 < -1.0f) {
            view.setScaleX(f11);
            view.setScaleY(f11);
            view.setPivotX(f10);
            return;
        }
        if (f5 > 1.0f) {
            view.setPivotX(0.0f);
            view.setScaleX(f11);
            view.setScaleY(f11);
        } else {
            if (f5 < 0.0f) {
                float f12 = ((1.0f - f11) * (f5 + 1.0f)) + f11;
                view.setScaleX(f12);
                view.setScaleY(f12);
                view.setPivotX((((-f5) * 0.5f) + 0.5f) * f10);
                return;
            }
            float f13 = 1.0f - f5;
            float f14 = ((1.0f - f11) * f13) + f11;
            view.setScaleX(f14);
            view.setScaleY(f14);
            view.setPivotX(f13 * 0.5f * f10);
        }
    }
}
