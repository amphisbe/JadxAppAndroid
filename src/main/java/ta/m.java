package ta;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.b f37580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f37581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qa.n f37582c;

    public m(Ia.b classId, qa.n nVar, int i7) {
        nVar = (i7 & 4) != 0 ? null : nVar;
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f37580a = classId;
        this.f37581b = null;
        this.f37582c = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f37580a, mVar.f37580a) && Intrinsics.areEqual(this.f37581b, mVar.f37581b) && Intrinsics.areEqual(this.f37582c, mVar.f37582c);
    }

    public final int hashCode() {
        int iHashCode = this.f37580a.hashCode() * 31;
        byte[] bArr = this.f37581b;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        qa.n nVar = this.f37582c;
        return iHashCode2 + (nVar != null ? nVar.f36427a.hashCode() : 0);
    }

    public final String toString() {
        return "Request(classId=" + this.f37580a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f37581b) + ", outerClass=" + this.f37582c + ')';
    }
}
