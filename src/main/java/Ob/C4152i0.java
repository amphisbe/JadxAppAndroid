package ob;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4152i0 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient p0 f35628a;

    public C4152i0(String str, Throwable th, p0 p0Var) {
        super(str);
        this.f35628a = p0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C4152i0) {
                C4152i0 c4152i0 = (C4152i0) obj;
                if (!Intrinsics.areEqual(c4152i0.getMessage(), getMessage()) || !Intrinsics.areEqual(c4152i0.f35628a, this.f35628a) || !Intrinsics.areEqual(c4152i0.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        Intrinsics.checkNotNull(message);
        int iHashCode = (this.f35628a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f35628a;
    }
}
