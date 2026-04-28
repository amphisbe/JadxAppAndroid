package Q8;

import M.E;
import M.InterfaceC0586t;
import M.InterfaceC0590x;
import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.viewpager.widget.ViewPager;
import com.formal.shortsky.R;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f6751a = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f6752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f6753c;

    static {
        float fH = 1.0f / h(1.0f);
        f6752b = fH;
        f6753c = 1.0f - (h(1.0f) * fH);
    }

    public static boolean a(View view, PointF pointF, boolean z3) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !e(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (f(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(R.id.srl_tag);
                    if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zA = a(childAt, pointF, z3);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zA;
                }
            }
        }
        return z3 || view.canScrollVertically(-1);
    }

    public static boolean b(View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (f(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(R.id.srl_tag);
                if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zB = b(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zB;
            }
        }
        return true;
    }

    public static int c(float f5) {
        return (int) ((f5 * f6751a) + 0.5f);
    }

    public static boolean d(View view) {
        if (view instanceof L8.a) {
            return false;
        }
        return e(view) || (view instanceof ViewPager) || (view instanceof InterfaceC0590x);
    }

    public static boolean e(View view) {
        if (view instanceof L8.a) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof E) || (view instanceof WebView) || (view instanceof InterfaceC0586t);
    }

    public static boolean f(View view, View view2, float f5, float f10, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f5, f10};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f5;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f11 = fArr[0];
        boolean z3 = f11 >= 0.0f && scrollY >= 0.0f && f11 < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z3) {
            pointF.set(fArr[0] - f5, fArr[1] - f10);
        }
        return z3;
    }

    public static int g(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i7 = layoutParams.height;
        view.measure(childMeasureSpec, i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    public static float h(float f5) {
        float f10 = f5 * 8.0f;
        return f10 < 1.0f ? f10 - (1.0f - ((float) Math.exp(-f10))) : AbstractC3879d.e(1.0f, (float) Math.exp(1.0f - f10), 0.63212055f, 0.36787945f);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f5) {
        float fH = h(f5) * f6752b;
        return fH > 0.0f ? fH + f6753c : fH;
    }
}
