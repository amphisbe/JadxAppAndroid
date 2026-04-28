package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public class Q extends u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f10255d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f10256e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f10257f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f10258g = true;

    @Override // y6.u0
    public void I(View view, int i7) {
        if (Build.VERSION.SDK_INT == 28) {
            super.I(view, i7);
        } else if (f10258g) {
            try {
                P.a(view, i7);
            } catch (NoSuchMethodError unused) {
                f10258g = false;
            }
        }
    }

    public void O(View view, int i7, int i9, int i10, int i11) {
        if (f10257f) {
            try {
                O.a(view, i7, i9, i10, i11);
            } catch (NoSuchMethodError unused) {
                f10257f = false;
            }
        }
    }

    public void P(View view, Matrix matrix) {
        if (f10255d) {
            try {
                N.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f10255d = false;
            }
        }
    }

    public void Q(View view, Matrix matrix) {
        if (f10256e) {
            try {
                N.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f10256e = false;
            }
        }
    }
}
