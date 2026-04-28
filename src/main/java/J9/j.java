package J9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4472b;

    public j(Object obj, Object obj2) {
        this.f4471a = obj;
        this.f4472b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f4471a, jVar.f4471a) && Intrinsics.areEqual(this.f4472b, jVar.f4472b);
    }

    public final int hashCode() {
        Object obj = this.f4471a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f4472b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f4471a + ", " + this.f4472b + ')';
    }
}
