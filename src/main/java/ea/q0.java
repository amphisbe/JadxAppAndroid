package ea;

import K9.AbstractC0528l;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f31594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31596c;

    public q0(r0 r0Var, int i7, J9.g gVar) {
        this.f31594a = r0Var;
        this.f31595b = i7;
        this.f31596c = gVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        Type type;
        r0 r0Var = this.f31594a;
        Type javaType = r0Var.getJavaType();
        if (javaType instanceof Class) {
            Class cls = (Class) javaType;
            Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            Intrinsics.checkNotNull(componentType);
            return componentType;
        }
        boolean z3 = javaType instanceof GenericArrayType;
        int i7 = this.f31595b;
        if (z3) {
            if (i7 == 0) {
                Type genericComponentType = ((GenericArrayType) javaType).getGenericComponentType();
                Intrinsics.checkNotNull(genericComponentType);
                return genericComponentType;
            }
            throw new V9.a("Array type has been queried for a non-0th argument: " + r0Var);
        }
        if (!(javaType instanceof ParameterizedType)) {
            throw new V9.a("Non-generic type has been queried for arguments: " + r0Var);
        }
        Type type2 = (Type) ((List) this.f31596c.getValue()).get(i7);
        if (!(type2 instanceof WildcardType)) {
            return type2;
        }
        WildcardType wildcardType = (WildcardType) type2;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.checkNotNullExpressionValue(lowerBounds, "getLowerBounds(...)");
        Type type3 = (Type) AbstractC0528l.u0(lowerBounds);
        if (type3 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            type = (Type) AbstractC0528l.t0(upperBounds);
        } else {
            type = type3;
        }
        Intrinsics.checkNotNull(type);
        return type;
    }
}
