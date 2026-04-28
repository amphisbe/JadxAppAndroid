package Aa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f289b;

    public k(j qualifier, boolean z3) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.f288a = qualifier;
        this.f289b = z3;
    }

    public static k a(k kVar, j qualifier, boolean z3, int i7) {
        if ((i7 & 1) != 0) {
            qualifier = kVar.f288a;
        }
        if ((i7 & 2) != 0) {
            z3 = kVar.f289b;
        }
        kVar.getClass();
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new k(qualifier, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f288a == kVar.f288a && this.f289b == kVar.f289b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f289b) + (this.f288a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f288a);
        sb2.append(", isForWarningOnly=");
        return Z1.a.o(sb2, this.f289b, ')');
    }
}
