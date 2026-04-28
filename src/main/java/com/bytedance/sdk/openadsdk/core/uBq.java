package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class uBq {
    private static int JXf(View view, int i7) {
        if (i7 == 3) {
            return DZJ.ys(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean ZAy(View view, int i7) {
        float fZAy = ZAy(view);
        return fZAy > 0.0f && fZAy >= ((float) i7) / 100.0f;
    }

    private static boolean ed(View view) {
        return view != null && view.isShown();
    }

    public static float ZAy(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static int ed(View view, int i7) {
        if (i7 == 3) {
            return (int) (((double) DZJ.JXf(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    private static int ed(View view, int i7, int i9, boolean z3) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!ed(view)) {
            return 1;
        }
        if (ZAy(view, i9, z3)) {
            return !ZAy(view, i7) ? 3 : 0;
        }
        return 6;
    }

    private static boolean ZAy(View view, int i7, boolean z3) {
        return (i7 == 1 && z3) ? view.getWidth() > 0 && view.getHeight() > 0 : view.getWidth() >= ed(view, i7) && view.getHeight() >= JXf(view, i7);
    }

    public static boolean ZAy(View view, int i7, int i9, boolean z3) {
        if (i9 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() != 0) {
                        return false;
                    }
                    if ((view instanceof com.bytedance.sdk.openadsdk.core.CjQ.VN) || (view instanceof com.bytedance.sdk.openadsdk.core.JXf.pc)) {
                        break;
                    }
                    view = (View) view.getParent();
                } catch (Throwable unused) {
                }
            }
            if (z3) {
                i7 = 0;
            }
        }
        return ed(view, i7, i9, z3) == 0;
    }
}
