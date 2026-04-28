package J9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f4494b = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f4495a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.f4495a & 65535, ((x) obj).f4495a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f4495a == ((x) obj).f4495a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f4495a);
    }

    public final String toString() {
        return String.valueOf(65535 & this.f4495a);
    }
}
