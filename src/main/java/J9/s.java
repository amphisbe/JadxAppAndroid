package J9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f4487b = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4488a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.f4488a ^ Integer.MIN_VALUE, ((s) obj).f4488a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f4488a == ((s) obj).f4488a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4488a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f4488a) & 4294967295L);
    }
}
