package Y6;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8656a;

    public e(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f8656a = sessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.areEqual(this.f8656a, ((e) obj).f8656a);
    }

    public final int hashCode() {
        return this.f8656a.hashCode();
    }

    public final String toString() {
        return N.n(new StringBuilder("SessionDetails(sessionId="), this.f8656a, ')');
    }
}
