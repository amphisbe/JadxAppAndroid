package P3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f6318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6319b;

    public g(f state, Object obj) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f6318a = state;
        this.f6319b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f6318a == gVar.f6318a && Intrinsics.areEqual(this.f6319b, gVar.f6319b);
    }

    public final int hashCode() {
        int iHashCode = this.f6318a.hashCode() * 31;
        Object obj = this.f6319b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "StateModel(state=" + this.f6318a + ", tag=" + this.f6319b + ")";
    }
}
