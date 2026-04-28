package ea;

import K9.AbstractC0528l;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class X implements Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type[] f31514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31515b;

    public X(Type[] types) {
        Intrinsics.checkNotNullParameter(types, "types");
        this.f31514a = types;
        this.f31515b = Arrays.hashCode(types);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X) {
            if (Arrays.equals(this.f31514a, ((X) obj).f31514a)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return AbstractC0528l.z0(this.f31514a, ", ", "[", "]", null, 56);
    }

    public final int hashCode() {
        return this.f31515b;
    }

    public final String toString() {
        return getTypeName();
    }
}
