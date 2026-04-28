package Za;

import ab.C0716f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class U {
    public abstract f0 a();

    public abstract AbstractC0685y b();

    public abstract boolean c();

    public abstract U d(C0716f c0716f);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u10 = (U) obj;
        return c() == u10.c() && a() == u10.a() && b().equals(u10.b());
    }

    public final int hashCode() {
        int iHashCode = a().hashCode();
        if (c0.l(b())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == f0.f8984c) {
            return b().toString();
        }
        return a() + " " + b();
    }
}
