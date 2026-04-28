package nb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements e, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35216a;

    public static long a(long j) {
        long jB = d.b();
        c unit = c.f35206b;
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (1 | (j - 1)) == Long.MAX_VALUE ? C4088a.j(T8.a.o(j)) : T8.a.r(jB, j, unit);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long jO;
        f other = (f) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(other, "other");
        long j = this.f35216a;
        if (other == null) {
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) ("ValueTimeMark(reading=" + j + ')')) + " and " + other);
        }
        int i7 = d.f35215b;
        c unit = c.f35206b;
        Intrinsics.checkNotNullParameter(unit, "unit");
        long j9 = other.f35216a;
        if (((j9 - 1) | 1) != Long.MAX_VALUE) {
            jO = (1 | (j - 1)) == Long.MAX_VALUE ? T8.a.o(j) : T8.a.r(j, j9, unit);
        } else if (j == j9) {
            g gVar = C4088a.f35201b;
            jO = 0;
        } else {
            jO = C4088a.j(T8.a.o(j9));
        }
        return C4088a.c(jO, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f35216a == ((f) obj).f35216a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35216a);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.f35216a + ')';
    }
}
