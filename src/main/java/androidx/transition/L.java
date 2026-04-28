package androidx.transition;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f10253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U5.g f10254b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f10253a = new S();
        } else {
            f10253a = new Q();
        }
        f10254b = new U5.g("translationAlpha", 8, Float.class);
        new U5.g("clipBounds", 9, Rect.class);
    }

    public static void a(View view, int i7, int i9, int i10, int i11) {
        f10253a.O(view, i7, i9, i10, i11);
    }

    public static void b(View view, int i7) {
        f10253a.I(view, i7);
    }
}
