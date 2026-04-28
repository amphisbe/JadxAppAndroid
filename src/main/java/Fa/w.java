package fa;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31979e;

    public /* synthetic */ w(Method method, boolean z3, int i7) {
        this(method, (i7 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z3, method.getGenericParameterTypes());
    }

    public final Object e(Object obj, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f31979e ? J9.A.f4453a : ((Method) this.f31980a).invoke(obj, Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(Method method, boolean z3, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
        super(method, genericReturnType, z3 ? method.getDeclaringClass() : null, typeArr);
        this.f31979e = Intrinsics.areEqual(genericReturnType, Void.TYPE);
    }
}
