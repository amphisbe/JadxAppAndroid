package M;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: M.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0577m0 {
    public static boolean a(ViewParent viewParent, View view, float f5, float f10, boolean z3) {
        return viewParent.onNestedFling(view, f5, f10, z3);
    }

    public static boolean b(ViewParent viewParent, View view, float f5, float f10) {
        return viewParent.onNestedPreFling(view, f5, f10);
    }

    public static void c(ViewParent viewParent, View view, int i7, int i9, int[] iArr) {
        viewParent.onNestedPreScroll(view, i7, i9, iArr);
    }

    public static void d(ViewParent viewParent, View view, int i7, int i9, int i10, int i11) {
        viewParent.onNestedScroll(view, i7, i9, i10, i11);
    }

    public static void e(ViewParent viewParent, View view, View view2, int i7) {
        viewParent.onNestedScrollAccepted(view, view2, i7);
    }

    public static boolean f(ViewParent viewParent, View view, View view2, int i7) {
        return viewParent.onStartNestedScroll(view, view2, i7);
    }

    public static void g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
