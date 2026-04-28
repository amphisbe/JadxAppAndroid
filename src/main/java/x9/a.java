package x9;

import M.C0591y;
import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.ads.b;
import kotlin.jvm.internal.Intrinsics;
import y9.AbstractC4723b;
import y9.C4722a;
import z9.AbstractC4747a;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC4723b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f38777e;

    @Override // y9.AbstractC4723b
    public final void a() {
        this.f38777e = new b(getMIndicatorOptions());
        ViewPager viewPager = this.f39804b;
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener(this);
            ViewPager viewPager2 = this.f39804b;
            if (viewPager2 != null) {
                viewPager2.addOnPageChangeListener(this);
            }
            ViewPager viewPager3 = this.f39804b;
            if (viewPager3 != null && viewPager3.getAdapter() != null) {
                ViewPager viewPager4 = this.f39804b;
                if (viewPager4 == null) {
                    Intrinsics.throwNpe();
                }
                PagerAdapter adapter = viewPager4.getAdapter();
                if (adapter == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(adapter, "mViewPager!!.adapter!!");
                this.f39803a.f256d = adapter.getCount();
            }
        }
        ViewPager2 viewPager22 = this.f39805c;
        if (viewPager22 != null) {
            C4722a c4722a = this.f39806d;
            viewPager22.unregisterOnPageChangeCallback(c4722a);
            ViewPager2 viewPager23 = this.f39805c;
            if (viewPager23 != null) {
                viewPager23.registerOnPageChangeCallback(c4722a);
            }
            ViewPager2 viewPager24 = this.f39805c;
            if (viewPager24 != null && viewPager24.getAdapter() != null) {
                ViewPager2 viewPager25 = this.f39805c;
                if (viewPager25 == null) {
                    Intrinsics.throwNpe();
                }
                RecyclerView.Adapter adapter2 = viewPager25.getAdapter();
                if (adapter2 == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(adapter2, "mViewPager2!!.adapter!!");
                this.f39803a.f256d = adapter2.getItemCount();
            }
        }
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        super.onDraw(canvas);
        if (getMIndicatorOptions().f253a == 1) {
            canvas.rotate(90.0f, getWidth() / 2.0f, getWidth() / 2.0f);
        } else if (getMIndicatorOptions().f253a == 3) {
            canvas.rotate(180.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        }
        this.f38777e.a(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        this.f38777e.getClass();
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        AbstractC4747a abstractC4747a = (AbstractC4747a) this.f38777e.f19468a;
        if (abstractC4747a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIDrawer");
        }
        A9.a aVar = abstractC4747a.f39944f;
        float f5 = aVar.f261i;
        float f10 = aVar.j;
        float f11 = f5 < f10 ? f10 : f5;
        abstractC4747a.f39940b = f11;
        if (f5 > f10) {
            f5 = f10;
        }
        abstractC4747a.f39941c = f5;
        int i10 = aVar.f253a;
        C0591y c0591y = abstractC4747a.f39939a;
        if (i10 == 1) {
            int iB = abstractC4747a.b();
            A9.a aVar2 = abstractC4747a.f39944f;
            float f12 = aVar2.f256d - 1;
            int i11 = ((int) ((f12 * abstractC4747a.f39941c) + (aVar2.f259g * f12) + abstractC4747a.f39940b)) + 6;
            c0591y.f5577a = iB;
            c0591y.f5578b = i11;
        } else {
            float f13 = aVar.f256d - 1;
            float f14 = (aVar.f259g * f13) + f11;
            int iB2 = abstractC4747a.b();
            c0591y.f5577a = ((int) ((f13 * f5) + f14)) + 6;
            c0591y.f5578b = iB2;
        }
        setMeasuredDimension(c0591y.f5577a, c0591y.f5578b);
    }

    @Override // y9.AbstractC4723b
    public void setIndicatorOptions(A9.a indicatorOptions) {
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "options");
        super.setIndicatorOptions(indicatorOptions);
        b bVar = this.f38777e;
        bVar.getClass();
        Intrinsics.checkParameterIsNotNull(indicatorOptions, "indicatorOptions");
        bVar.b(indicatorOptions);
    }

    public final void setOrientation(int i7) {
        getMIndicatorOptions().f253a = i7;
    }
}
