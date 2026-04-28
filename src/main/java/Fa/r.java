package fa;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends w implements InterfaceC3486f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31975f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Method method, Object obj) {
        super(method, false, 4);
        Intrinsics.checkNotNullParameter(method, "method");
        this.f31975f = obj;
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        return e(this.f31975f, args);
    }
}
