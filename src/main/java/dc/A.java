package dc;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class A implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f31173b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3340k f31174a;

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        f31173b = separator;
    }

    public A(C3340k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f31174a = bytes;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = ec.c.a(this);
        C3340k c3340k = this.f31174a;
        if (iA == -1) {
            iA = 0;
        } else if (iA < c3340k.d() && c3340k.i(iA) == 92) {
            iA++;
        }
        int iD = c3340k.d();
        int i7 = iA;
        while (iA < iD) {
            if (c3340k.i(iA) == 47 || c3340k.i(iA) == 92) {
                arrayList.add(c3340k.o(i7, iA));
                i7 = iA + 1;
            }
            iA++;
        }
        if (i7 < c3340k.d()) {
            arrayList.add(c3340k.o(i7, c3340k.d()));
        }
        return arrayList;
    }

    public final A b() {
        C3340k c3340k = ec.c.f31647d;
        C3340k c3340k2 = this.f31174a;
        if (Intrinsics.areEqual(c3340k2, c3340k)) {
            return null;
        }
        C3340k c3340k3 = ec.c.f31644a;
        if (Intrinsics.areEqual(c3340k2, c3340k3)) {
            return null;
        }
        C3340k prefix = ec.c.f31645b;
        if (Intrinsics.areEqual(c3340k2, prefix)) {
            return null;
        }
        C3340k suffix = ec.c.f31648e;
        c3340k2.getClass();
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int iD = c3340k2.d();
        byte[] bArr = suffix.f31225a;
        if (c3340k2.n(iD - bArr.length, suffix, bArr.length) && (c3340k2.d() == 2 || c3340k2.n(c3340k2.d() - 3, c3340k3, 1) || c3340k2.n(c3340k2.d() - 3, prefix, 1))) {
            return null;
        }
        int iK = C3340k.k(c3340k2, c3340k3);
        if (iK == -1) {
            iK = C3340k.k(c3340k2, prefix);
        }
        if (iK == 2 && g() != null) {
            if (c3340k2.d() == 3) {
                return null;
            }
            return new A(C3340k.p(c3340k2, 0, 3, 1));
        }
        if (iK == 1) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            if (c3340k2.n(0, prefix, prefix.d())) {
                return null;
            }
        }
        if (iK != -1 || g() == null) {
            return iK == -1 ? new A(c3340k) : iK == 0 ? new A(C3340k.p(c3340k2, 0, 1, 1)) : new A(C3340k.p(c3340k2, 0, iK, 1));
        }
        if (c3340k2.d() == 2) {
            return null;
        }
        return new A(C3340k.p(c3340k2, 0, 2, 1));
    }

    public final A c(A other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iA = ec.c.a(this);
        C3340k c3340k = this.f31174a;
        A a3 = iA == -1 ? null : new A(c3340k.o(0, iA));
        other.getClass();
        int iA2 = ec.c.a(other);
        C3340k c3340k2 = other.f31174a;
        if (!Intrinsics.areEqual(a3, iA2 != -1 ? new A(c3340k2.o(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = other.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i7 = 0;
        while (i7 < iMin && Intrinsics.areEqual(arrayListA.get(i7), arrayListA2.get(i7))) {
            i7++;
        }
        if (i7 == iMin && c3340k.d() == c3340k2.d()) {
            return B8.c.l(".", false);
        }
        if (arrayListA2.subList(i7, arrayListA2.size()).indexOf(ec.c.f31648e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        C3337h c3337h = new C3337h();
        C3340k c3340kC = ec.c.c(other);
        if (c3340kC == null && (c3340kC = ec.c.c(this)) == null) {
            c3340kC = ec.c.e();
        }
        int size = arrayListA2.size();
        for (int i9 = i7; i9 < size; i9++) {
            c3337h.P(ec.c.f31648e);
            c3337h.P(c3340kC);
        }
        int size2 = arrayListA.size();
        while (i7 < size2) {
            c3337h.P((C3340k) arrayListA.get(i7));
            c3337h.P(c3340kC);
            i7++;
        }
        return ec.c.d(c3337h, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        A other = (A) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f31174a.compareTo(other.f31174a);
    }

    public final A d(String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        C3337h c3337h = new C3337h();
        c3337h.c0(child);
        return ec.c.b(this, ec.c.d(c3337h, false), false);
    }

    public final File e() {
        return new File(this.f31174a.r());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof A) && Intrinsics.areEqual(((A) obj).f31174a, this.f31174a);
    }

    public final Path f() {
        Path path = Paths.get(this.f31174a.r(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    public final Character g() {
        C3340k c3340k = ec.c.f31644a;
        C3340k c3340k2 = this.f31174a;
        if (C3340k.g(c3340k2, c3340k) != -1 || c3340k2.d() < 2 || c3340k2.i(1) != 58) {
            return null;
        }
        char cI = (char) c3340k2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.f31174a.hashCode();
    }

    public final String toString() {
        return this.f31174a.r();
    }
}
