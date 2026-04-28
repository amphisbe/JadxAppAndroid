package fa;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends AbstractC3477A implements InterfaceC3486f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Method unboxMethod, Object obj) {
        super(unboxMethod, K9.w.f4882a);
        Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
        this.f31984d = obj;
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f31933a.invoke(this.f31984d, Arrays.copyOf(args, args.length));
    }
}
