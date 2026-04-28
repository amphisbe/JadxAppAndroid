package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m extends x {
    /* JADX WARN: Illegal instructions before constructor call */
    public m(Field field, boolean z3) {
        Type genericType = field.getGenericType();
        Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
        super(field, genericType, z3 ? field.getDeclaringClass() : null, new Type[0]);
    }

    @Override // fa.InterfaceC3487g
    public Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        c(args);
        return ((Field) this.f31980a).get(this.f31982c != null ? AbstractC0528l.t0(args) : null);
    }
}
