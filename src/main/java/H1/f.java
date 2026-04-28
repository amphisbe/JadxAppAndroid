package H1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f3709b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g callbackName, Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(callbackName, "callbackName");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f3708a = callbackName;
        this.f3709b = cause;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f3709b;
    }
}
