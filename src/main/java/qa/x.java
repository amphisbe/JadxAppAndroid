package qa;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4749b;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends r implements InterfaceC4749b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.c f36436a;

    public x(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f36436a = fqName;
    }

    @Override // za.InterfaceC4749b
    public final C4286d a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            if (Intrinsics.areEqual(this.f36436a, ((x) obj).f36436a)) {
                return true;
            }
        }
        return false;
    }

    @Override // za.InterfaceC4749b
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return K9.w.f4882a;
    }

    public final int hashCode() {
        return this.f36436a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(x.class, sb2, ": ");
        sb2.append(this.f36436a);
        return sb2.toString();
    }
}
