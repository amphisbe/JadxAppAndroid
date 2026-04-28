package fa;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends w implements InterfaceC3486f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31976f;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(Method method, Object obj) {
        Intrinsics.checkNotNullParameter(method, "method");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : Yb.d.N(genericParameterTypes, 1, genericParameterTypes.length)));
        this.f31976f = obj;
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(this.f31976f);
        spreadBuilder.addSpread(args);
        return e(null, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
    }
}
