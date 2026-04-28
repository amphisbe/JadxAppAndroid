package c6;

import M.AbstractC0561e0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import r6.C4350b;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends LinearLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12146c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f12147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout f12148b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TabLayout tabLayout, Context context) {
        super(context);
        this.f12148b = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i7) {
        TabLayout tabLayout = this.f12148b;
        if (tabLayout.f20341T == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i7);
            C4350b c4350b = tabLayout.H;
            Drawable drawable = tabLayout.f20355o;
            c4350b.getClass();
            RectF rectFN = C4350b.n(tabLayout, childAt);
            drawable.setBounds((int) rectFN.left, drawable.getBounds().top, (int) rectFN.right, drawable.getBounds().bottom);
            tabLayout.f20343a = i7;
        }
    }

    public final void b(int i7) {
        TabLayout tabLayout = this.f12148b;
        Rect bounds = tabLayout.f20355o.getBounds();
        tabLayout.f20355o.setBounds(bounds.left, 0, bounds.right, i7);
        requestLayout();
    }

    public final void c(View view, View view2, float f5) {
        TabLayout tabLayout = this.f12148b;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f20355o;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f20355o.getBounds().bottom);
        } else {
            tabLayout.H.y(tabLayout, view, view2, f5, tabLayout.f20355o);
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        postInvalidateOnAnimation();
    }

    public final void d(int i7, int i9, boolean z3) {
        TabLayout tabLayout = this.f12148b;
        if (tabLayout.f20343a == i7) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i7);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.f20343a = i7;
        e eVar = new e(this, childAt, childAt2);
        if (!z3) {
            this.f12147a.removeAllUpdateListeners();
            this.f12147a.addUpdateListener(eVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f12147a = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.f20330I);
        valueAnimator.setDuration(i9);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(eVar);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f12148b;
        int iHeight = tabLayout.f20355o.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f20355o.getIntrinsicHeight();
        }
        int i7 = tabLayout.f20323A;
        if (i7 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i7 != 1) {
            height = 0;
            if (i7 != 2) {
                iHeight = i7 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f20355o.getBounds().width() > 0) {
            Rect bounds = tabLayout.f20355o.getBounds();
            tabLayout.f20355o.setBounds(bounds.left, height, bounds.right, iHeight);
            tabLayout.f20355o.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        ValueAnimator valueAnimator = this.f12147a;
        TabLayout tabLayout = this.f12148b;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.f20343a == -1) {
            tabLayout.f20343a = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.f20343a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f12148b;
        boolean z3 = true;
        if (tabLayout.f20365y == 1 || tabLayout.f20324B == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) R5.k.d(getContext(), 16)) * 2)) {
                boolean z7 = false;
                for (int i11 = 0; i11 < childCount; i11++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i11).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z7 = true;
                    }
                }
                z3 = z7;
            } else {
                tabLayout.f20365y = 0;
                tabLayout.j(false);
            }
            if (z3) {
                super.onMeasure(i7, i9);
            }
        }
    }
}
