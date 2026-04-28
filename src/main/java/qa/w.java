package qa;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4752e;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends v implements InterfaceC4752e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f36435a;

    public w(Method member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f36435a = member;
    }

    @Override // qa.v
    public final Member b() {
        return this.f36435a;
    }

    public final AbstractC4279A f() {
        Type type = this.f36435a.getGenericReturnType();
        Intrinsics.checkNotNullExpressionValue(type, "getGenericReturnType(...)");
        Intrinsics.checkNotNullParameter(type, "type");
        boolean z3 = type instanceof Class;
        if (z3) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                return new y(cls);
            }
        }
        return ((type instanceof GenericArrayType) || (z3 && ((Class) type).isArray())) ? new h(type) : type instanceof WildcardType ? new C4282D((WildcardType) type) : new p(type);
    }

    public final List g() {
        Method method = this.f36435a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
        return d(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // za.InterfaceC4752e
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f36435a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new C4280B(typeVariable));
        }
        return arrayList;
    }
}
