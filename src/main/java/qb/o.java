package qb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f36509a;

    public o(Throwable th) {
        this.f36509a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            if (Intrinsics.areEqual(this.f36509a, ((o) obj).f36509a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f36509a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // qb.p
    public final String toString() {
        return "Closed(" + this.f36509a + ')';
    }
}
