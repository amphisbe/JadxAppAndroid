package ec;

import K9.p;
import K9.t;
import dc.A;
import dc.C3337h;
import dc.C3340k;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3340k f31644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3340k f31645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3340k f31646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3340k f31647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3340k f31648e;

    static {
        C3340k c3340k = C3340k.f31224d;
        f31644a = C4350b.r("/");
        f31645b = C4350b.r("\\");
        f31646c = C4350b.r("/\\");
        f31647d = C4350b.r(".");
        f31648e = C4350b.r("..");
    }

    public static final int a(A a3) {
        if (a3.f31174a.d() == 0) {
            return -1;
        }
        C3340k c3340k = a3.f31174a;
        if (c3340k.i(0) != 47) {
            if (c3340k.i(0) != 92) {
                if (c3340k.d() <= 2 || c3340k.i(1) != 58 || c3340k.i(2) != 92) {
                    return -1;
                }
                char cI = (char) c3340k.i(0);
                return (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) ? -1 : 3;
            }
            if (c3340k.d() > 2 && c3340k.i(1) == 92) {
                C3340k other = f31645b;
                Intrinsics.checkNotNullParameter(other, "other");
                int iF = c3340k.f(2, other.f31225a);
                return iF == -1 ? c3340k.d() : iF;
            }
        }
        return 1;
    }

    public static final A b(A a3, A child, boolean z3) {
        Intrinsics.checkNotNullParameter(a3, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        child.getClass();
        if (a(child) != -1 || child.g() != null) {
            return child;
        }
        C3340k c3340kC = c(a3);
        if (c3340kC == null && (c3340kC = c(child)) == null) {
            String str = A.f31173b;
            c3340kC = e();
        }
        C3337h c3337h = new C3337h();
        c3337h.P(a3.f31174a);
        if (c3337h.f31223b > 0) {
            c3337h.P(c3340kC);
        }
        c3337h.P(child.f31174a);
        return d(c3337h, z3);
    }

    public static final C3340k c(A a3) {
        C3340k c3340k = a3.f31174a;
        C3340k c3340k2 = f31644a;
        if (C3340k.g(c3340k, c3340k2) != -1) {
            return c3340k2;
        }
        C3340k c3340k3 = f31645b;
        if (C3340k.g(a3.f31174a, c3340k3) != -1) {
            return c3340k3;
        }
        return null;
    }

    public static final A d(C3337h c3337h, boolean z3) throws EOFException {
        C3340k c3340k;
        C3340k c3340k2;
        char cO;
        C3340k c3340k3;
        C3340k c3340kX;
        Intrinsics.checkNotNullParameter(c3337h, "<this>");
        C3337h c3337h2 = new C3337h();
        C3340k c3340kF = null;
        int i7 = 0;
        while (true) {
            if (!c3337h.N(0L, f31644a)) {
                c3340k = f31645b;
                if (!c3337h.N(0L, c3340k)) {
                    break;
                }
            }
            byte b8 = c3337h.readByte();
            if (c3340kF == null) {
                c3340kF = f(b8);
            }
            i7++;
        }
        boolean z7 = i7 >= 2 && Intrinsics.areEqual(c3340kF, c3340k);
        C3340k c3340k4 = f31646c;
        if (z7) {
            Intrinsics.checkNotNull(c3340kF);
            c3337h2.P(c3340kF);
            c3337h2.P(c3340kF);
        } else if (i7 > 0) {
            Intrinsics.checkNotNull(c3340kF);
            c3337h2.P(c3340kF);
        } else {
            long jQ = c3337h.q(c3340k4);
            if (c3340kF == null) {
                if (jQ == -1) {
                    String str = A.f31173b;
                    c3340kF = e();
                } else {
                    c3340kF = f(c3337h.o(jQ));
                }
            }
            if (Intrinsics.areEqual(c3340kF, c3340k)) {
                c3340k2 = c3340kF;
                if (c3337h.f31223b >= 2 && c3337h.o(1L) == 58 && (('a' <= (cO = (char) c3337h.o(0L)) && cO < '{') || ('A' <= cO && cO < '['))) {
                    if (jQ == 2) {
                        c3337h2.S(c3337h, 3L);
                    } else {
                        c3337h2.S(c3337h, 2L);
                    }
                }
            } else {
                c3340k2 = c3340kF;
            }
            c3340kF = c3340k2;
        }
        boolean z10 = c3337h2.f31223b > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean zN = c3337h.n();
            c3340k3 = f31647d;
            if (zN) {
                break;
            }
            long jQ2 = c3337h.q(c3340k4);
            if (jQ2 == -1) {
                c3340kX = c3337h.x(c3337h.f31223b);
            } else {
                c3340kX = c3337h.x(jQ2);
                c3337h.readByte();
            }
            C3340k c3340k5 = f31648e;
            if (Intrinsics.areEqual(c3340kX, c3340k5)) {
                if (!z10 || !arrayList.isEmpty()) {
                    if (!z3 || (!z10 && (arrayList.isEmpty() || Intrinsics.areEqual(t.L0(arrayList), c3340k5)))) {
                        arrayList.add(c3340kX);
                    } else if (!z7 || arrayList.size() != 1) {
                        Intrinsics.checkNotNullParameter(arrayList, "<this>");
                        if (!arrayList.isEmpty()) {
                            arrayList.remove(p.e0(arrayList));
                        }
                    }
                }
            } else if (!Intrinsics.areEqual(c3340kX, c3340k3) && !Intrinsics.areEqual(c3340kX, C3340k.f31224d)) {
                arrayList.add(c3340kX);
            }
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 > 0) {
                c3337h2.P(c3340kF);
            }
            c3337h2.P((C3340k) arrayList.get(i9));
        }
        if (c3337h2.f31223b == 0) {
            c3337h2.P(c3340k3);
        }
        return new A(c3337h2.x(c3337h2.f31223b));
    }

    public static final C3340k e() {
        String str = A.f31173b;
        if (Intrinsics.areEqual(str, "/")) {
            return f31644a;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return f31645b;
        }
        throw new IllegalArgumentException(Z1.a.l("not a directory separator: ", str));
    }

    public static final C3340k f(byte b8) {
        if (b8 == 47) {
            return f31644a;
        }
        if (b8 == 92) {
            return f31645b;
        }
        throw new IllegalArgumentException(AbstractC3879d.k(b8, "not a directory separator: "));
    }
}
