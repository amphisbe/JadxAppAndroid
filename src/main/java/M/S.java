package M;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static L0 b(View view, L0 l0, Rect rect) {
        WindowInsets windowInsetsG = l0.g();
        if (windowInsetsG != null) {
            return L0.h(view, view.computeSystemWindowInsets(windowInsetsG, rect));
        }
        rect.setEmpty();
        return l0;
    }

    public static boolean c(View view, float f5, float f10, boolean z3) {
        return view.dispatchNestedFling(f5, f10, z3);
    }

    public static boolean d(View view, float f5, float f10) {
        return view.dispatchNestedPreFling(f5, f10);
    }

    public static boolean e(View view, int i7, int i9, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i7, i9, iArr, iArr2);
    }

    public static boolean f(View view, int i7, int i9, int i10, int i11, int[] iArr) {
        return view.dispatchNestedScroll(i7, i9, i10, i11, iArr);
    }

    public static ColorStateList g(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode h(View view) {
        return view.getBackgroundTintMode();
    }

    public static float i(View view) {
        return view.getElevation();
    }

    public static L0 j(View view) {
        if (!y0.f5582d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = y0.f5579a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) y0.f5580b.get(obj);
            Rect rect2 = (Rect) y0.f5581c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            int i7 = Build.VERSION.SDK_INT;
            C0 b02 = i7 >= 30 ? new B0() : i7 >= 29 ? new A0() : new z0();
            b02.e(E.d.b(rect.left, rect.top, rect.right, rect.bottom));
            b02.g(E.d.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
            L0 l0B = b02.b();
            l0B.f5489a.s(l0B);
            l0B.f5489a.d(view.getRootView());
            return l0B;
        } catch (IllegalAccessException e2) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e2.getMessage(), e2);
            return null;
        }
    }

    public static String k(View view) {
        return view.getTransitionName();
    }

    public static float l(View view) {
        return view.getTranslationZ();
    }

    public static float m(View view) {
        return view.getZ();
    }

    public static boolean n(View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean o(View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean p(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void s(View view, float f5) {
        view.setElevation(f5);
    }

    public static void t(View view, boolean z3) {
        view.setNestedScrollingEnabled(z3);
    }

    public static void u(View view, InterfaceC0592z interfaceC0592z) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, interfaceC0592z);
        }
        if (interfaceC0592z == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new Q(view, interfaceC0592z));
        }
    }

    public static void v(View view, String str) {
        view.setTransitionName(str);
    }

    public static void w(View view, float f5) {
        view.setTranslationZ(f5);
    }

    public static void x(View view, float f5) {
        view.setZ(f5);
    }

    public static boolean y(View view, int i7) {
        return view.startNestedScroll(i7);
    }

    public static void z(View view) {
        view.stopNestedScroll();
    }
}
