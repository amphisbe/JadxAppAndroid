package N9;

import W9.p;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5971a = new j();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return f5971a;
    }

    @Override // N9.i
    public final Object fold(Object obj, p operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return obj;
    }

    @Override // N9.i
    public final g get(h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // N9.i
    public final i minusKey(h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this;
    }

    @Override // N9.i
    public final i plus(i context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
