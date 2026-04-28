package ka;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ka.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3790E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.b f33971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f33972b;

    public C3790E(Ia.b classId, List typeParametersCount) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
        this.f33971a = classId;
        this.f33972b = typeParametersCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3790E)) {
            return false;
        }
        C3790E c3790e = (C3790E) obj;
        return Intrinsics.areEqual(this.f33971a, c3790e.f33971a) && Intrinsics.areEqual(this.f33972b, c3790e.f33972b);
    }

    public final int hashCode() {
        return this.f33972b.hashCode() + (this.f33971a.hashCode() * 31);
    }

    public final String toString() {
        return "ClassRequest(classId=" + this.f33971a + ", typeParametersCount=" + this.f33972b + ')';
    }
}
