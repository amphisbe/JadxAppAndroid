package p2;

import K9.F;
import K9.x;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f35916b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f35917a;

    static {
        F.x();
        f35916b = new p(x.f4883a);
    }

    public p(Map map) {
        this.f35917a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            if (Intrinsics.areEqual(this.f35917a, ((p) obj).f35917a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f35917a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f35917a + ')';
    }
}
