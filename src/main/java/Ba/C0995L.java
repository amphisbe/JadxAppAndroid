package ba;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0995L implements WildcardType, Type {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0995L f11845c = new C0995L(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f11846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f11847b;

    public C0995L(Type type, Type type2) {
        this.f11846a = type;
        this.f11847b = type2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f11847b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.f11847b;
        if (type != null) {
            return "? super " + S3.b.e(type);
        }
        Type type2 = this.f11846a;
        if (type2 == null || Intrinsics.areEqual(type2, Object.class)) {
            return "?";
        }
        return "? extends " + S3.b.e(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f11846a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public final int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    public final String toString() {
        return getTypeName();
    }
}
