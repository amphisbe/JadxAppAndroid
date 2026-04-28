package y0;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class X implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f39025a = new U();

    public int a(boolean z3) {
        return o() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z3) {
        if (o()) {
            return -1;
        }
        return n() - 1;
    }

    public final int d(int i7, V v10, W w9, int i9, boolean z3) {
        int i10 = f(i7, v10, false).f39003c;
        if (m(i10, w9, 0L).f39023o != i7) {
            return i7 + 1;
        }
        int iE = e(i10, i9, z3);
        if (iE == -1) {
            return -1;
        }
        return m(iE, w9, 0L).f39022n;
    }

    public int e(int i7, int i9, boolean z3) {
        if (i9 == 0) {
            if (i7 == c(z3)) {
                return -1;
            }
            return i7 + 1;
        }
        if (i9 == 1) {
            return i7;
        }
        if (i9 == 2) {
            return i7 == c(z3) ? a(z3) : i7 + 1;
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x3 = (X) obj;
        if (x3.n() != n() || x3.h() != h()) {
            return false;
        }
        W w9 = new W();
        V v10 = new V();
        W w10 = new W();
        V v11 = new V();
        for (int i7 = 0; i7 < n(); i7++) {
            if (!m(i7, w9, 0L).equals(x3.m(i7, w10, 0L))) {
                return false;
            }
        }
        for (int i9 = 0; i9 < h(); i9++) {
            if (!f(i9, v10, true).equals(x3.f(i9, v11, true))) {
                return false;
            }
        }
        return true;
    }

    public abstract V f(int i7, V v10, boolean z3);

    public V g(Object obj, V v10) {
        return f(b(obj), v10, true);
    }

    public abstract int h();

    public final int hashCode() {
        W w9 = new W();
        V v10 = new V();
        int iN = n() + 217;
        for (int i7 = 0; i7 < n(); i7++) {
            iN = (iN * 31) + m(i7, w9, 0L).hashCode();
        }
        int iH = h() + (iN * 31);
        for (int i9 = 0; i9 < h(); i9++) {
            iH = (iH * 31) + f(i9, v10, true).hashCode();
        }
        return iH;
    }

    public final Pair i(W w9, V v10, int i7, long j) {
        Pair pairJ = j(w9, v10, i7, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(W w9, V v10, int i7, long j, long j9) {
        A0.b.f(i7, n());
        m(i7, w9, j9);
        if (j == -9223372036854775807L) {
            j = w9.f39020l;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = w9.f39022n;
        f(i9, v10, false);
        while (i9 < w9.f39023o && v10.f39005e != j) {
            int i10 = i9 + 1;
            if (f(i10, v10, false).f39005e > j) {
                break;
            }
            i9 = i10;
        }
        f(i9, v10, true);
        long jMin = j - v10.f39005e;
        long j10 = v10.f39004d;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(jMin, j10 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = v10.f39002b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i7, int i9, boolean z3) {
        if (i9 == 0) {
            if (i7 == a(z3)) {
                return -1;
            }
            return i7 - 1;
        }
        if (i9 == 1) {
            return i7;
        }
        if (i9 == 2) {
            return i7 == a(z3) ? c(z3) : i7 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i7);

    public abstract W m(int i7, W w9, long j);

    public abstract int n();

    public final boolean o() {
        return n() == 0;
    }
}
