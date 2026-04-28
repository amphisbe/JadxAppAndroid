package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f31978f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Method method, int i7) {
        super(method, false, 6);
        this.f31978f = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, true, 4);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(method, "method");
                super(method, false, 6);
                break;
            default:
                Intrinsics.checkNotNullParameter(method, "method");
                break;
        }
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        switch (this.f31978f) {
            case 0:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                return e(args[0], args.length <= 1 ? new Object[0] : Yb.d.N(args, 1, args.length));
            case 1:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                d(AbstractC0528l.u0(args));
                return e(null, args.length <= 1 ? new Object[0] : Yb.d.N(args, 1, args.length));
            default:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                return e(null, args);
        }
    }
}
