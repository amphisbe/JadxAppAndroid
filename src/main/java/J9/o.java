package J9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4483c;

    public o(Object obj, Object obj2, Object obj3) {
        this.f4481a = obj;
        this.f4482b = obj2;
        this.f4483c = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f4481a, oVar.f4481a) && Intrinsics.areEqual(this.f4482b, oVar.f4482b) && Intrinsics.areEqual(this.f4483c, oVar.f4483c);
    }

    public final int hashCode() {
        Object obj = this.f4481a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f4482b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f4483c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f4481a + ", " + this.f4482b + ", " + this.f4483c + ')';
    }
}
