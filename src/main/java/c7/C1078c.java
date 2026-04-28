package c7;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: renamed from: c7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1078c implements WildcardType, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f12175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f12176b;

    public C1078c(Type[] typeArr, Type[] typeArr2) {
        AbstractC1079d.b(typeArr2.length <= 1);
        AbstractC1079d.b(typeArr.length == 1);
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            AbstractC1079d.c(typeArr[0]);
            this.f12176b = null;
            this.f12175a = AbstractC1079d.a(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        AbstractC1079d.c(typeArr2[0]);
        AbstractC1079d.b(typeArr[0] == Object.class);
        this.f12176b = AbstractC1079d.a(typeArr2[0]);
        this.f12175a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && AbstractC1079d.e(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f12176b;
        return type != null ? new Type[]{type} : AbstractC1079d.f12177a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f12175a};
    }

    public final int hashCode() {
        Type type = this.f12176b;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f12175a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f12176b;
        if (type != null) {
            return "? super " + AbstractC1079d.m(type);
        }
        Type type2 = this.f12175a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + AbstractC1079d.m(type2);
    }
}
