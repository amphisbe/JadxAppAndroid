package I4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f3942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f3943b;

    public g(o section, p pVar) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.f3942a = section;
        this.f3943b = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f3942a == gVar.f3942a && this.f3943b == gVar.f3943b;
    }

    public final int hashCode() {
        int iHashCode = this.f3942a.hashCode() * 31;
        p pVar = this.f3943b;
        return iHashCode + (pVar == null ? 0 : pVar.hashCode());
    }

    public final String toString() {
        return "SectionFieldMapping(section=" + this.f3942a + ", field=" + this.f3943b + ')';
    }
}
