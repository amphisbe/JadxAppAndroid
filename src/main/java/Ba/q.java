package Ba;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f625a;

    public q(String str) {
        this.f625a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f625a, ((q) obj).f625a);
    }

    public final int hashCode() {
        return this.f625a.hashCode();
    }

    public final String toString() {
        return N.n(new StringBuilder("MemberSignature(signature="), this.f625a, ')');
    }
}
