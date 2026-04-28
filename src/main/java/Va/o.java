package Va;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ha.f f8022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ha.f f8023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ha.f f8024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ia.b f8026f;

    public o(Object obj, Ha.f fVar, Ha.f fVar2, Ha.f fVar3, String filePath, Ia.b classId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f8021a = obj;
        this.f8022b = fVar;
        this.f8023c = fVar2;
        this.f8024d = fVar3;
        this.f8025e = filePath;
        this.f8026f = classId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f8021a, oVar.f8021a) && Intrinsics.areEqual(this.f8022b, oVar.f8022b) && Intrinsics.areEqual(this.f8023c, oVar.f8023c) && Intrinsics.areEqual(this.f8024d, oVar.f8024d) && Intrinsics.areEqual(this.f8025e, oVar.f8025e) && Intrinsics.areEqual(this.f8026f, oVar.f8026f);
    }

    public final int hashCode() {
        int iHashCode = this.f8021a.hashCode() * 31;
        Ha.f fVar = this.f8022b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Ha.f fVar2 = this.f8023c;
        return this.f8026f.hashCode() + AbstractC3879d.f((this.f8024d.hashCode() + ((iHashCode2 + (fVar2 != null ? fVar2.hashCode() : 0)) * 31)) * 31, 31, this.f8025e);
    }

    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f8021a + ", compilerVersion=" + this.f8022b + ", languageVersion=" + this.f8023c + ", expectedVersion=" + this.f8024d + ", filePath=" + this.f8025e + ", classId=" + this.f8026f + ')';
    }
}
