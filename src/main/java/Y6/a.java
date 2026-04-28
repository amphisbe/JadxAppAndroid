package Y6;

import kotlin.jvm.internal.Intrinsics;
import v6.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xb.c f8640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f8641b;

    public a(xb.c mutex) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        this.f8640a = mutex;
        this.f8641b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f8640a, aVar.f8640a) && Intrinsics.areEqual(this.f8641b, aVar.f8641b);
    }

    public final int hashCode() {
        int iHashCode = this.f8640a.hashCode() * 31;
        i iVar = this.f8641b;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return "Dependency(mutex=" + this.f8640a + ", subscriber=" + this.f8641b + ')';
    }
}
