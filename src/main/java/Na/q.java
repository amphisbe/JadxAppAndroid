package Na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f5988a;

    public q(f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f5988a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f5988a, ((q) obj).f5988a);
    }

    public final int hashCode() {
        return this.f5988a.hashCode();
    }

    public final String toString() {
        return "NormalClass(value=" + this.f5988a + ')';
    }
}
