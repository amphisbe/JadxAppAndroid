package M;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends C0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f5583e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f5584f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f5585g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f5586h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f5587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E.d f5588d;

    public z0() {
        this.f5587c = i();
    }

    private static WindowInsets i() {
        if (!f5584f) {
            try {
                f5583e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f5584f = true;
        }
        Field field = f5583e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e10);
            }
        }
        if (!f5586h) {
            try {
                f5585g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e11) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e11);
            }
            f5586h = true;
        }
        Constructor constructor = f5585g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e12) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e12);
            }
        }
        return null;
    }

    @Override // M.C0
    public L0 b() {
        a();
        L0 l0H = L0.h(null, this.f5587c);
        E.d[] dVarArr = this.f5458b;
        J0 j02 = l0H.f5489a;
        j02.q(dVarArr);
        j02.t(this.f5588d);
        return l0H;
    }

    @Override // M.C0
    public void e(E.d dVar) {
        this.f5588d = dVar;
    }

    @Override // M.C0
    public void g(E.d dVar) {
        WindowInsets windowInsets = this.f5587c;
        if (windowInsets != null) {
            this.f5587c = windowInsets.replaceSystemWindowInsets(dVar.f2030a, dVar.f2031b, dVar.f2032c, dVar.f2033d);
        }
    }

    public z0(L0 l0) {
        super(l0);
        this.f5587c = l0.g();
    }
}
