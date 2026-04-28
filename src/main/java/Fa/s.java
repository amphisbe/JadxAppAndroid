package fa;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends w implements InterfaceC3486f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Method method) {
        super(method, false, 4);
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        return e(null, args);
    }
}
