package qa;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4751d;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends AbstractC4279A implements InterfaceC4751d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f36419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC4279A f36420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K9.w f36421c;

    /* JADX WARN: Multi-variable type inference failed */
    public h(Type reflectType) {
        AbstractC4279A hVar;
        AbstractC4279A yVar;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f36419a = reflectType;
        if (!(reflectType instanceof GenericArrayType)) {
            if (reflectType instanceof Class) {
                Class cls = (Class) reflectType;
                if (cls.isArray()) {
                    Class<?> type = cls.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(type, "getComponentType(...)");
                    Intrinsics.checkNotNullParameter(type, "type");
                    hVar = (type == 0 || !type.isPrimitive()) ? ((type instanceof GenericArrayType) || (type != 0 && type.isArray())) ? new h(type) : type instanceof WildcardType ? new C4282D((WildcardType) type) : new p(type) : new y(type);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + reflectType.getClass() + "): " + reflectType);
        }
        Type type2 = ((GenericArrayType) reflectType).getGenericComponentType();
        Intrinsics.checkNotNullExpressionValue(type2, "getGenericComponentType(...)");
        Intrinsics.checkNotNullParameter(type2, "type");
        boolean z3 = type2 instanceof Class;
        if (z3) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                yVar = new y(cls2);
                this.f36420b = yVar;
                this.f36421c = K9.w.f4882a;
            }
        }
        hVar = ((type2 instanceof GenericArrayType) || (z3 && ((Class) type2).isArray())) ? new h(type2) : type2 instanceof WildcardType ? new C4282D((WildcardType) type2) : new p(type2);
        yVar = hVar;
        this.f36420b = yVar;
        this.f36421c = K9.w.f4882a;
    }

    @Override // qa.AbstractC4279A
    public final Type b() {
        return this.f36419a;
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        return this.f36421c;
    }
}
