package U4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7772b;

    public a(String name, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f7771a = name;
        this.f7772b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f7771a, aVar.f7771a) && this.f7772b == aVar.f7772b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f7771a.hashCode() * 31;
        boolean z3 = this.f7772b;
        ?? r12 = z3;
        if (z3) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GateKeeper(name=");
        sb2.append(this.f7771a);
        sb2.append(", value=");
        return Z1.a.o(sb2, this.f7772b, ')');
    }
}
