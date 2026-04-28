package ta;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f37595d = new s(EnumC4449C.f37517d, 6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC4449C f37596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.f f37597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC4449C f37598c;

    public s(EnumC4449C reportLevelBefore, J9.f fVar, EnumC4449C reportLevelAfter) {
        Intrinsics.checkNotNullParameter(reportLevelBefore, "reportLevelBefore");
        Intrinsics.checkNotNullParameter(reportLevelAfter, "reportLevelAfter");
        this.f37596a = reportLevelBefore;
        this.f37597b = fVar;
        this.f37598c = reportLevelAfter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f37596a == sVar.f37596a && Intrinsics.areEqual(this.f37597b, sVar.f37597b) && this.f37598c == sVar.f37598c;
    }

    public final int hashCode() {
        int iHashCode = this.f37596a.hashCode() * 31;
        J9.f fVar = this.f37597b;
        return this.f37598c.hashCode() + ((iHashCode + (fVar == null ? 0 : fVar.f4466d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f37596a + ", sinceVersion=" + this.f37597b + ", reportLevelAfter=" + this.f37598c + ')';
    }

    public s(EnumC4449C enumC4449C, int i7) {
        this(enumC4449C, (i7 & 2) != 0 ? new J9.f(1, 0, 0) : null, enumC4449C);
    }
}
