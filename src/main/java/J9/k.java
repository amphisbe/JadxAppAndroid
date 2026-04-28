package J9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f4473a;

    public k(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f4473a = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            if (Intrinsics.areEqual(this.f4473a, ((k) obj).f4473a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4473a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f4473a + ')';
    }
}
