package M;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.formal.shortsky.R;
import java.util.List;
import u0.C4480a;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f5559e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4480a f5560f = new C4480a(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f5561g = new DecelerateInterpolator();

    public static void e(View view) {
        I5.n nVarJ = j(view);
        if (nVarJ != null) {
            ((View) nVarJ.f4071d).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                e(viewGroup.getChildAt(i7));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z3) {
        I5.n nVarJ = j(view);
        if (nVarJ != null) {
            nVarJ.f4070c = windowInsets;
            if (!z3) {
                View view2 = (View) nVarJ.f4071d;
                int[] iArr = (int[]) nVarJ.f4072e;
                view2.getLocationOnScreen(iArr);
                z3 = true;
                nVarJ.f4068a = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                f(viewGroup.getChildAt(i7), windowInsets, z3);
            }
        }
    }

    public static void g(View view, L0 l0, List list) {
        I5.n nVarJ = j(view);
        if (nVarJ != null) {
            nVarJ.a(l0, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                g(viewGroup.getChildAt(i7), l0, list);
            }
        }
    }

    public static void h(View view, qc.c cVar) {
        I5.n nVarJ = j(view);
        if (nVarJ != null) {
            View view2 = (View) nVarJ.f4071d;
            int[] iArr = (int[]) nVarJ.f4072e;
            view2.getLocationOnScreen(iArr);
            int i7 = nVarJ.f4068a - iArr[1];
            nVarJ.f4069b = i7;
            view2.setTranslationY(i7);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                h(viewGroup.getChildAt(i9), cVar);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static I5.n j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof s0) {
            return ((s0) tag).f5557a;
        }
        return null;
    }
}
