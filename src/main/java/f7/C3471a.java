package f7;

import c7.AbstractC1079d;
import c7.C1077b;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: f7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3471a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f31913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f31914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31915c;

    public C3471a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == C3471a.class) {
                Type typeA = AbstractC1079d.a(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    b(typeA);
                }
                this.f31914b = typeA;
                this.f31913a = AbstractC1079d.i(typeA);
                this.f31915c = typeA.hashCode();
                return;
            }
        } else if (genericSuperclass == C3471a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("type-token-raw"));
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public static C3471a a(Type... typeArr) {
        TypeVariable[] typeParameters = List.class.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(List.class.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        if (typeArr.length == 0) {
            return new C3471a(List.class);
        }
        if (!Modifier.isStatic(List.class.getModifiers()) && List.class.getDeclaringClass() != null) {
            throw new IllegalArgumentException("Raw type " + List.class.getName() + " is not supported because it requires specifying an owner type");
        }
        for (int i7 = 0; i7 < length; i7++) {
            Type type = typeArr[i7];
            Objects.requireNonNull(type, "Type argument must not be null");
            Class<?> clsI = AbstractC1079d.i(type);
            TypeVariable typeVariable = typeParameters[i7];
            for (Type type2 : typeVariable.getBounds()) {
                if (!AbstractC1079d.i(type2).isAssignableFrom(clsI)) {
                    throw new IllegalArgumentException("Type argument " + type + " does not satisfy bounds for type variable " + typeVariable + " declared by " + List.class);
                }
            }
        }
        return new C3471a(new C1077b(null, List.class, typeArr));
    }

    public static void b(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("typetoken-type-variable"));
        }
        if (type instanceof GenericArrayType) {
            b(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i7 = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                b(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i7 < length) {
                b(actualTypeArguments[i7]);
                i7++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            b(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i7 < length2) {
            b(upperBounds[i7]);
            i7++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3471a) {
            if (AbstractC1079d.e(this.f31914b, ((C3471a) obj).f31914b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f31915c;
    }

    public final String toString() {
        return AbstractC1079d.m(this.f31914b);
    }

    public C3471a(Type type) {
        Objects.requireNonNull(type);
        Type typeA = AbstractC1079d.a(type);
        this.f31914b = typeA;
        this.f31913a = AbstractC1079d.i(typeA);
        this.f31915c = typeA.hashCode();
    }
}
