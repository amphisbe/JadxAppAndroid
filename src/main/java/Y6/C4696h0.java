package y6;

import java.util.List;

/* JADX INFO: renamed from: y6.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4696h0 extends J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f39637a;

    public C4696h0(List list) {
        this.f39637a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        return this.f39637a.equals(((C4696h0) ((J0) obj)).f39637a);
    }

    public final int hashCode() {
        return this.f39637a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f39637a + "}";
    }
}
