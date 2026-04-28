package J9;

import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f4490b = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4491a;

    public /* synthetic */ u(long j) {
        this.f4491a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.f4491a ^ Long.MIN_VALUE, ((u) obj).f4491a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f4491a == ((u) obj).f4491a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4491a);
    }

    public final String toString() {
        long j = this.f4491a;
        if (j >= 0) {
            AbstractC3777b.g(10);
            String string = Long.toString(j, 10);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long j9 = 10;
        long j10 = ((j >>> 1) / j9) << 1;
        long j11 = j - (j10 * j9);
        if (j11 >= j9) {
            j11 -= j9;
            j10++;
        }
        StringBuilder sb2 = new StringBuilder();
        AbstractC3777b.g(10);
        String string2 = Long.toString(j10, 10);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb2.append(string2);
        AbstractC3777b.g(10);
        String string3 = Long.toString(j11, 10);
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        sb2.append(string3);
        return sb2.toString();
    }
}
