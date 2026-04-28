package M;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {
    public static L0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        L0 l0H = L0.h(null, rootWindowInsets);
        J0 j02 = l0H.f5489a;
        j02.s(l0H);
        j02.d(view.getRootView());
        return l0H;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i7) {
        view.setScrollIndicators(i7);
    }

    public static void d(View view, int i7, int i9) {
        view.setScrollIndicators(i7, i9);
    }
}
