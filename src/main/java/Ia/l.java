package ia;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f33256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33257b;

    public l(k kind, int i7) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f33256a = kind;
        this.f33257b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f33256a, lVar.f33256a) && this.f33257b == lVar.f33257b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33257b) + (this.f33256a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
        sb2.append(this.f33256a);
        sb2.append(", arity=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f33257b, ')');
    }
}
