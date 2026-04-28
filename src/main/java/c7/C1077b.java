package c7;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: c7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1077b implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f12172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f12173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type[] f12174c;

    public C1077b(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type == null && (type2 instanceof Class)) {
            Class cls = (Class) type2;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
                throw new IllegalArgumentException("Must specify owner type for " + type2);
            }
        }
        this.f12172a = type == null ? null : AbstractC1079d.a(type);
        this.f12173b = AbstractC1079d.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f12174c = typeArr2;
        int length = typeArr2.length;
        for (int i7 = 0; i7 < length; i7++) {
            Objects.requireNonNull(this.f12174c[i7]);
            AbstractC1079d.c(this.f12174c[i7]);
            Type[] typeArr3 = this.f12174c;
            typeArr3[i7] = AbstractC1079d.a(typeArr3[i7]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && AbstractC1079d.e(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f12174c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f12172a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f12173b;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.f12174c) ^ this.f12173b.hashCode();
        Type type = this.f12172a;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f12174c;
        int length = typeArr.length;
        Type type = this.f12173b;
        if (length == 0) {
            return AbstractC1079d.m(type);
        }
        StringBuilder sb2 = new StringBuilder((length + 1) * 30);
        sb2.append(AbstractC1079d.m(type));
        sb2.append("<");
        sb2.append(AbstractC1079d.m(typeArr[0]));
        for (int i7 = 1; i7 < length; i7++) {
            sb2.append(", ");
            sb2.append(AbstractC1079d.m(typeArr[i7]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
