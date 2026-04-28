package I4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f3940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f3941b;

    public f(o oVar, m field) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.f3940a = oVar;
        this.f3941b = field;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3940a == fVar.f3940a && this.f3941b == fVar.f3941b;
    }

    public final int hashCode() {
        o oVar = this.f3940a;
        return this.f3941b.hashCode() + ((oVar == null ? 0 : oVar.hashCode()) * 31);
    }

    public final String toString() {
        return "SectionCustomEventFieldMapping(section=" + this.f3940a + ", field=" + this.f3941b + ')';
    }
}
