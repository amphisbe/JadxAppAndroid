package n5;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f34978a;

    public m(ArrayList arrayList) {
        this.f34978a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        return this.f34978a.equals(((m) ((w) obj)).f34978a);
    }

    public final int hashCode() {
        return this.f34978a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f34978a + "}";
    }
}
