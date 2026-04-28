package E5;

import M.AbstractC0561e0;
import M.L0;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import java.util.WeakHashMap;
import z.AbstractC4735c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2360f;

    public f() {
        this.f2357c = new Rect();
        this.f2358d = new Rect();
        this.f2359e = 0;
    }

    @Override // z.AbstractC4735c
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i7, int i9, int i10) {
        AppBarLayout appBarLayoutZ;
        L0 lastWindowInsets;
        int i11 = view.getLayoutParams().height;
        if ((i11 != -1 && i11 != -2) || (appBarLayoutZ = AppBarLayout.ScrollingViewBehavior.z(coordinatorLayout.j(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (size > 0) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (appBarLayoutZ.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int totalScrollRange = appBarLayoutZ.getTotalScrollRange() + size;
        int measuredHeight = appBarLayoutZ.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.r(i7, i9, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i11 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // E5.g
    public final void x(CoordinatorLayout coordinatorLayout, View view, int i7) {
        AppBarLayout appBarLayoutZ = AppBarLayout.ScrollingViewBehavior.z(coordinatorLayout.j(view));
        if (appBarLayoutZ == null) {
            coordinatorLayout.q(i7, view);
            this.f2359e = 0;
            return;
        }
        z.f fVar = (z.f) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
        int bottom = appBarLayoutZ.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
        int bottom2 = ((appBarLayoutZ.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
        Rect rect = this.f2357c;
        rect.set(paddingLeft, bottom, width, bottom2);
        L0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i9 = fVar.f39832c;
        if (i9 == 0) {
            i9 = 8388659;
        }
        int i10 = i9;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f2358d;
        Gravity.apply(i10, measuredWidth, measuredHeight, rect, rect2, i7);
        int iY = y(appBarLayoutZ);
        view.layout(rect2.left, rect2.top - iY, rect2.right, rect2.bottom - iY);
        this.f2359e = rect2.top - appBarLayoutZ.getBottom();
    }

    public final int y(View view) {
        int i7;
        if (this.f2360f == 0) {
            return 0;
        }
        float f5 = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            AbstractC4735c abstractC4735c = ((z.f) appBarLayout.getLayoutParams()).f39830a;
            int iY = abstractC4735c instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) abstractC4735c).y() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iY > downNestedPreScrollRange) && (i7 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f5 = (iY / i7) + 1.0f;
            }
        }
        int i9 = this.f2360f;
        return android.support.v4.media.session.a.j((int) (f5 * i9), 0, i9);
    }

    public f(int i7) {
        super(0);
        this.f2357c = new Rect();
        this.f2358d = new Rect();
        this.f2359e = 0;
    }
}
