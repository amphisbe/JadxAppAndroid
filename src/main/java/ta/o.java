package ta;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Aa.k f37584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Collection f37585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37586c;

    public o(Aa.k nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z3) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f37584a = nullabilityQualifier;
        this.f37585b = qualifierApplicabilityTypes;
        this.f37586c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f37584a, oVar.f37584a) && Intrinsics.areEqual(this.f37585b, oVar.f37585b) && this.f37586c == oVar.f37586c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37586c) + ((this.f37585b.hashCode() + (this.f37584a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f37584a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f37585b);
        sb2.append(", definitelyNotNull=");
        return Z1.a.o(sb2, this.f37586c, ')');
    }

    public o(Aa.k kVar, Collection collection) {
        this(kVar, collection, kVar.f288a == Aa.j.f286c);
    }
}
