package ba;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0996a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f11848a;

    public C0996a(Type elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.f11848a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            if (Intrinsics.areEqual(this.f11848a, ((GenericArrayType) obj).getGenericComponentType())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f11848a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return S3.b.e(this.f11848a) + "[]";
    }

    public final int hashCode() {
        return this.f11848a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
