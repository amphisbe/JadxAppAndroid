package Na;

import Za.AbstractC0685y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0685y f5987a;

    public p(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f5987a = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.areEqual(this.f5987a, ((p) obj).f5987a);
    }

    public final int hashCode() {
        return this.f5987a.hashCode();
    }

    public final String toString() {
        return "LocalClass(type=" + this.f5987a + ')';
    }
}
