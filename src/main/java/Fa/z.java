package fa;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends AbstractC3477A {
    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        Object obj = args[0];
        Object[] args2 = args.length <= 1 ? new Object[0] : Yb.d.N(args, 1, args.length);
        Intrinsics.checkNotNullParameter(args2, "args");
        return this.f31933a.invoke(obj, Arrays.copyOf(args2, args2.length));
    }
}
