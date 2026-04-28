package ea;

import d4.C3303a;
import kotlin.jvm.internal.Intrinsics;
import na.C4070h;

/* JADX INFO: loaded from: classes4.dex */
public final class F extends C3303a {
    @Override // d4.C3303a, ka.InterfaceC3819n
    public final Object p(C4070h descriptor, Object obj) {
        J9.A data = (J9.A) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        throw new IllegalStateException("No constructors should appear here: " + descriptor);
    }
}
