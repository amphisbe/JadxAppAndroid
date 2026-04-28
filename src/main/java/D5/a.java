package D5;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import m.AbstractC3879d;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f1465a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4480a f1466b = new C4480a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4480a f1467c = new C4480a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4480a f1468d = new C4480a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f1469e = new DecelerateInterpolator();

    public static float a(float f5, float f10, float f11) {
        return AbstractC3879d.e(f10, f5, f11, f5);
    }

    public static float b(float f5, float f10, float f11, float f12, float f13) {
        return f13 <= f11 ? f5 : f13 >= f12 ? f10 : a(f5, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(float f5, int i7, int i9) {
        return Math.round(f5 * (i9 - i7)) + i7;
    }
}
