package v9;

import android.content.res.Resources;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4533a implements ViewPager2.PageTransformer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f38343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f38344b;

    public C4533a(float f5) {
        this.f38343a = f5;
        if (0.0f > f5 || f5 > 1.0f) {
            throw new IllegalArgumentException("minScale value should be between 1.0 to 0.0");
        }
        this.f38344b = 0.2f;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public final void transformPage(View page, float f5) {
        Intrinsics.checkNotNullParameter(page, "page");
        float f10 = this.f38343a;
        double d9 = f10;
        this.f38344b = d9 >= 0.8d ? 0.2f : d9 >= 0.6d ? 0.3f : 0.4f;
        page.setElevation(-Math.abs(f5));
        Math.max(1.0f - Math.abs(f5 * 0.5f), 0.5f);
        float fMax = Math.max(1.0f - Math.abs(this.f38344b * f5), f10);
        page.setScaleX(fMax);
        page.setScaleY(fMax);
        Intrinsics.checkExpressionValueIsNotNull(Resources.getSystem(), "Resources.getSystem()");
        page.setTranslationX((((int) (((((int) 0.0f) / 2) * r5.getDisplayMetrics().density) + 0.5f)) * f5) + ((1.0f - fMax) * (f5 > 0.0f ? -page.getWidth() : page.getWidth())));
    }
}
