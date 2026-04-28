package M;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class D0 extends J0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f5459h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f5460i;
    public static Class j;
    public static Field k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f5461l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f5462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E.d[] f5463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E.d f5464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L0 f5465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E.d f5466g;

    public D0(L0 l0, WindowInsets windowInsets) {
        super(l0);
        this.f5464e = null;
        this.f5462c = windowInsets;
    }

    private E.d u(int i7, boolean z3) {
        E.d dVarA = E.d.f2029e;
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i7 & i9) != 0) {
                dVarA = E.d.a(dVarA, v(i9, z3));
            }
        }
        return dVarA;
    }

    private E.d w() {
        L0 l0 = this.f5465f;
        return l0 != null ? l0.f5489a.i() : E.d.f2029e;
    }

    private E.d x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f5459h) {
            z();
        }
        Method method = f5460i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) k.get(f5461l.get(objInvoke));
                if (rect != null) {
                    return E.d.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    private static void z() {
        try {
            f5460i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            f5461l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            f5461l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f5459h = true;
    }

    @Override // M.J0
    public void d(View view) {
        E.d dVarX = x(view);
        if (dVarX == null) {
            dVarX = E.d.f2029e;
        }
        r(dVarX);
    }

    @Override // M.J0
    public void e(L0 l0) {
        l0.f5489a.s(this.f5465f);
        l0.f5489a.r(this.f5466g);
    }

    @Override // M.J0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f5466g, ((D0) obj).f5466g);
        }
        return false;
    }

    @Override // M.J0
    public E.d g(int i7) {
        return u(i7, false);
    }

    @Override // M.J0
    public final E.d k() {
        if (this.f5464e == null) {
            WindowInsets windowInsets = this.f5462c;
            this.f5464e = E.d.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f5464e;
    }

    @Override // M.J0
    public L0 m(int i7, int i9, int i10, int i11) {
        L0 l0H = L0.h(null, this.f5462c);
        int i12 = Build.VERSION.SDK_INT;
        C0 b02 = i12 >= 30 ? new B0(l0H) : i12 >= 29 ? new A0(l0H) : new z0(l0H);
        b02.g(L0.e(k(), i7, i9, i10, i11));
        b02.e(L0.e(i(), i7, i9, i10, i11));
        return b02.b();
    }

    @Override // M.J0
    public boolean o() {
        return this.f5462c.isRound();
    }

    @Override // M.J0
    public boolean p(int i7) {
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i7 & i9) != 0 && !y(i9)) {
                return false;
            }
        }
        return true;
    }

    @Override // M.J0
    public void q(E.d[] dVarArr) {
        this.f5463d = dVarArr;
    }

    @Override // M.J0
    public void r(E.d dVar) {
        this.f5466g = dVar;
    }

    @Override // M.J0
    public void s(L0 l0) {
        this.f5465f = l0;
    }

    public E.d v(int i7, boolean z3) {
        E.d dVarI;
        int i9;
        if (i7 == 1) {
            return z3 ? E.d.b(0, Math.max(w().f2031b, k().f2031b), 0, 0) : E.d.b(0, k().f2031b, 0, 0);
        }
        if (i7 == 2) {
            if (z3) {
                E.d dVarW = w();
                E.d dVarI2 = i();
                return E.d.b(Math.max(dVarW.f2030a, dVarI2.f2030a), 0, Math.max(dVarW.f2032c, dVarI2.f2032c), Math.max(dVarW.f2033d, dVarI2.f2033d));
            }
            E.d dVarK = k();
            L0 l0 = this.f5465f;
            dVarI = l0 != null ? l0.f5489a.i() : null;
            int iMin = dVarK.f2033d;
            if (dVarI != null) {
                iMin = Math.min(iMin, dVarI.f2033d);
            }
            return E.d.b(dVarK.f2030a, 0, dVarK.f2032c, iMin);
        }
        E.d dVar = E.d.f2029e;
        if (i7 == 8) {
            E.d[] dVarArr = this.f5463d;
            dVarI = dVarArr != null ? dVarArr[3] : null;
            if (dVarI != null) {
                return dVarI;
            }
            E.d dVarK2 = k();
            E.d dVarW2 = w();
            int i10 = dVarK2.f2033d;
            if (i10 > dVarW2.f2033d) {
                return E.d.b(0, 0, 0, i10);
            }
            E.d dVar2 = this.f5466g;
            return (dVar2 == null || dVar2.equals(dVar) || (i9 = this.f5466g.f2033d) <= dVarW2.f2033d) ? dVar : E.d.b(0, 0, 0, i9);
        }
        if (i7 == 16) {
            return j();
        }
        if (i7 == 32) {
            return h();
        }
        if (i7 == 64) {
            return l();
        }
        if (i7 != 128) {
            return dVar;
        }
        L0 l02 = this.f5465f;
        C0568i c0568iF = l02 != null ? l02.f5489a.f() : f();
        if (c0568iF == null) {
            return dVar;
        }
        int i11 = Build.VERSION.SDK_INT;
        return E.d.b(i11 >= 28 ? AbstractC0566h.d(c0568iF.f5529a) : 0, i11 >= 28 ? AbstractC0566h.f(c0568iF.f5529a) : 0, i11 >= 28 ? AbstractC0566h.e(c0568iF.f5529a) : 0, i11 >= 28 ? AbstractC0566h.c(c0568iF.f5529a) : 0);
    }

    public boolean y(int i7) {
        if (i7 != 1 && i7 != 2) {
            if (i7 == 4) {
                return false;
            }
            if (i7 != 8 && i7 != 128) {
                return true;
            }
        }
        return !v(i7, false).equals(E.d.f2029e);
    }

    public D0(L0 l0, D0 d02) {
        this(l0, new WindowInsets(d02.f5462c));
    }
}
