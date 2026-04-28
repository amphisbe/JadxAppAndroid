package J9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f4484b = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f4485a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.f4485a & 255, ((q) obj).f4485a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f4485a == ((q) obj).f4485a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f4485a);
    }

    public final String toString() {
        return String.valueOf(this.f4485a & 255);
    }
}
