package qa;

import K9.AbstractC0528l;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4751d;

/* JADX INFO: renamed from: qa.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4282D extends AbstractC4279A implements InterfaceC4751d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WildcardType f36403a;

    public C4282D(WildcardType reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f36403a = reflectType;
    }

    @Override // qa.AbstractC4279A
    public final Type b() {
        return this.f36403a;
    }

    public final AbstractC4279A c() {
        AbstractC4279A hVar;
        WildcardType wildcardType = this.f36403a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length != 1) {
            if (upperBounds.length == 1) {
                Intrinsics.checkNotNull(upperBounds);
                Type type = (Type) AbstractC0528l.D0(upperBounds);
                if (!Intrinsics.areEqual(type, Object.class)) {
                    Intrinsics.checkNotNull(type);
                    Intrinsics.checkNotNullParameter(type, "type");
                    boolean z3 = type instanceof Class;
                    if (z3) {
                        Class cls = (Class) type;
                        if (cls.isPrimitive()) {
                            return new y(cls);
                        }
                    }
                    hVar = ((type instanceof GenericArrayType) || (z3 && ((Class) type).isArray())) ? new h(type) : type instanceof WildcardType ? new C4282D((WildcardType) type) : new p(type);
                }
            }
            return null;
        }
        Intrinsics.checkNotNull(lowerBounds);
        Object objD0 = AbstractC0528l.D0(lowerBounds);
        Intrinsics.checkNotNullExpressionValue(objD0, "single(...)");
        Type type2 = (Type) objD0;
        Intrinsics.checkNotNullParameter(type2, "type");
        boolean z7 = type2 instanceof Class;
        if (z7) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new y(cls2);
            }
        }
        hVar = ((type2 instanceof GenericArrayType) || (z7 && ((Class) type2).isArray())) ? new h(type2) : type2 instanceof WildcardType ? new C4282D((WildcardType) type2) : new p(type2);
        return hVar;
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        return K9.w.f4882a;
    }
}
