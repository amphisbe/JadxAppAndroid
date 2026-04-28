package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31974e;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(Field field, boolean z3, boolean z7) {
        Class TYPE = Void.TYPE;
        Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
        super(field, TYPE, z7 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()});
        this.f31974e = z3;
    }

    @Override // fa.x
    public void c(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        if (this.f31974e && AbstractC0528l.A0(args) == null) {
            throw new IllegalArgumentException("null is not allowed as a value for this property.");
        }
    }

    @Override // fa.InterfaceC3487g
    public Object call(Object[] args) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(args, "args");
        c(args);
        ((Field) this.f31980a).set(this.f31982c != null ? AbstractC0528l.t0(args) : null, AbstractC0528l.A0(args));
        return J9.A.f4453a;
    }
}
