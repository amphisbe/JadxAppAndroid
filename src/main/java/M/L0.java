package M;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0 f5488b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J0 f5489a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f5488b = I0.f5479q;
        } else {
            f5488b = J0.f5480b;
        }
    }

    public L0(WindowInsets windowInsets) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            this.f5489a = new I0(this, windowInsets);
            return;
        }
        if (i7 >= 29) {
            this.f5489a = new H0(this, windowInsets);
        } else if (i7 >= 28) {
            this.f5489a = new F0(this, windowInsets);
        } else {
            this.f5489a = new E0(this, windowInsets);
        }
    }

    public static E.d e(E.d dVar, int i7, int i9, int i10, int i11) {
        int iMax = Math.max(0, dVar.f2030a - i7);
        int iMax2 = Math.max(0, dVar.f2031b - i9);
        int iMax3 = Math.max(0, dVar.f2032c - i10);
        int iMax4 = Math.max(0, dVar.f2033d - i11);
        return (iMax == i7 && iMax2 == i9 && iMax3 == i10 && iMax4 == i11) ? dVar : E.d.b(iMax, iMax2, iMax3, iMax4);
    }

    public static L0 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        L0 l0 = new L0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            L0 l0A = T.a(view);
            J0 j02 = l0.f5489a;
            j02.s(l0A);
            j02.d(view.getRootView());
        }
        return l0;
    }

    public final int a() {
        return this.f5489a.k().f2033d;
    }

    public final int b() {
        return this.f5489a.k().f2030a;
    }

    public final int c() {
        return this.f5489a.k().f2032c;
    }

    public final int d() {
        return this.f5489a.k().f2031b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L0)) {
            return false;
        }
        return Objects.equals(this.f5489a, ((L0) obj).f5489a);
    }

    public final L0 f(int i7, int i9, int i10, int i11) {
        int i12 = Build.VERSION.SDK_INT;
        C0 b02 = i12 >= 30 ? new B0(this) : i12 >= 29 ? new A0(this) : new z0(this);
        b02.g(E.d.b(i7, i9, i10, i11));
        return b02.b();
    }

    public final WindowInsets g() {
        J0 j02 = this.f5489a;
        if (j02 instanceof D0) {
            return ((D0) j02).f5462c;
        }
        return null;
    }

    public final int hashCode() {
        J0 j02 = this.f5489a;
        if (j02 == null) {
            return 0;
        }
        return j02.hashCode();
    }

    public L0(L0 l0) {
        if (l0 != null) {
            J0 j02 = l0.f5489a;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 30 && (j02 instanceof I0)) {
                this.f5489a = new I0(this, (I0) j02);
            } else if (i7 >= 29 && (j02 instanceof H0)) {
                this.f5489a = new H0(this, (H0) j02);
            } else if (i7 >= 28 && (j02 instanceof F0)) {
                this.f5489a = new F0(this, (F0) j02);
            } else if (j02 instanceof E0) {
                this.f5489a = new E0(this, (E0) j02);
            } else if (j02 instanceof D0) {
                this.f5489a = new D0(this, (D0) j02);
            } else {
                this.f5489a = new J0(this);
            }
            j02.e(this);
            return;
        }
        this.f5489a = new J0(this);
    }
}
