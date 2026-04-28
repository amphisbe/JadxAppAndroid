package com.mbridge.msdk.foundation.tools;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f25884a = false;

    private static int a(View view, ViewGroup viewGroup) {
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            if (viewGroup.getChildAt(i7) == view) {
                return i7;
            }
        }
        return -1;
    }

    private static boolean a(View view, View view2, float f5) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        view2.getGlobalVisibleRect(rect2);
        Rect rect3 = new Rect();
        if (!rect3.setIntersect(rect, rect2)) {
            return false;
        }
        int iHeight = rect3.height() * rect3.width();
        int iHeight2 = rect.height() * rect.width();
        int measuredHeight = view.getMeasuredHeight() * view.getMeasuredWidth();
        if (f5 == 0.0f) {
            return iHeight2 < measuredHeight || iHeight >= measuredHeight;
        }
        float f10 = measuredHeight * f5;
        float f11 = iHeight;
        if (f11 >= f10) {
            return true;
        }
        int i7 = iHeight2 - iHeight;
        return iHeight + i7 >= measuredHeight ? f11 > f10 : ((float) i7) <= f10;
    }

    private static boolean a(View view, ViewGroup viewGroup, float f5) {
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            p0.b("ViewUtils", "View Judge : Start Loop");
            View childAt = viewGroup.getChildAt(i7);
            if (childAt.getVisibility() == 0 && a(view, childAt, f5)) {
                if ((childAt instanceof WebView) && childAt.getVisibility() == 0) {
                    p0.b("ViewUtils", "View Judge : View Covered by WebView.");
                    f25884a = true;
                }
                if (a(childAt)) {
                    p0.b("ViewUtils", "View Judge : View Covered and Cover ViewGroup is not transparent.");
                    f25884a = true;
                }
                if (f25884a) {
                    break;
                }
                if (childAt instanceof ViewGroup) {
                    a(view, (ViewGroup) childAt, f5);
                }
            }
        }
        return f25884a;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.view.View r10, int r11) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.d1.a(android.view.View, int):boolean");
    }

    public static boolean a(View view) {
        if (view == null) {
            return true;
        }
        if (!((view.getTag() instanceof String) && "mb_wm".equals(view.getTag())) && view.getAlpha() > 0.5f) {
            return view.getBackground() == null || view.getBackground().getAlpha() > 127;
        }
        return false;
    }
}
