package c7;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: renamed from: c7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1076a implements GenericArrayType, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f12171a;

    public C1076a(Type type) {
        Objects.requireNonNull(type);
        this.f12171a = AbstractC1079d.a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && AbstractC1079d.e(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f12171a;
    }

    public final int hashCode() {
        return this.f12171a.hashCode();
    }

    public final String toString() {
        return AbstractC1079d.m(this.f12171a) + "[]";
    }
}
