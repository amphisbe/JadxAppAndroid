package xa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xa.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4627q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.f f38853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qa.n f38854b;

    public C4627q(Ia.f name, qa.n nVar) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f38853a = name;
        this.f38854b = nVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4627q) {
            if (Intrinsics.areEqual(this.f38853a, ((C4627q) obj).f38853a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f38853a.hashCode();
    }
}
