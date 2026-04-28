package Na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.b f5976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5977b;

    public f(Ia.b classId, int i7) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f5976a = classId;
        this.f5977b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f5976a, fVar.f5976a) && this.f5977b == fVar.f5977b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5977b) + (this.f5976a.hashCode() * 31);
    }

    public final String toString() {
        int i7;
        StringBuilder sb2 = new StringBuilder();
        int i9 = 0;
        while (true) {
            i7 = this.f5977b;
            if (i9 >= i7) {
                break;
            }
            sb2.append("kotlin/Array<");
            i9++;
        }
        sb2.append(this.f5976a);
        for (int i10 = 0; i10 < i7; i10++) {
            sb2.append(">");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
