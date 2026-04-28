package M;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class J0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0 f5480b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f5481a;

    static {
        int i7 = Build.VERSION.SDK_INT;
        f5480b = (i7 >= 30 ? new B0() : i7 >= 29 ? new A0() : new z0()).b().f5489a.a().f5489a.b().f5489a.c();
    }

    public J0(L0 l0) {
        this.f5481a = l0;
    }

    public L0 a() {
        return this.f5481a;
    }

    public L0 b() {
        return this.f5481a;
    }

    public L0 c() {
        return this.f5481a;
    }

    public void d(View view) {
    }

    public void e(L0 l0) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        J0 j02 = (J0) obj;
        return o() == j02.o() && n() == j02.n() && Objects.equals(k(), j02.k()) && Objects.equals(i(), j02.i()) && Objects.equals(f(), j02.f());
    }

    public C0568i f() {
        return null;
    }

    public E.d g(int i7) {
        return E.d.f2029e;
    }

    public E.d h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
    }

    public E.d i() {
        return E.d.f2029e;
    }

    public E.d j() {
        return k();
    }

    public E.d k() {
        return E.d.f2029e;
    }

    public E.d l() {
        return k();
    }

    public L0 m(int i7, int i9, int i10, int i11) {
        return f5480b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i7) {
        return true;
    }

    public void q(E.d[] dVarArr) {
    }

    public void r(E.d dVar) {
    }

    public void s(L0 l0) {
    }

    public void t(E.d dVar) {
    }
}
