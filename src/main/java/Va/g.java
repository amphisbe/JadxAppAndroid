package Va;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.b f7989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0633e f7990b;

    public g(Ia.b classId, C0633e c0633e) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f7989a = classId;
        this.f7990b = c0633e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (Intrinsics.areEqual(this.f7989a, ((g) obj).f7989a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7989a.hashCode();
    }
}
