package ba;

import K9.AbstractC0528l;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0991H implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f11839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f11840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type[] f11841c;

    public C0991H(Class rawType, Type type, ArrayList typeArguments) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        this.f11839a = rawType;
        this.f11840b = type;
        this.f11841c = (Type[]) typeArguments.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (Intrinsics.areEqual(this.f11839a, parameterizedType.getRawType()) && Intrinsics.areEqual(this.f11840b, parameterizedType.getOwnerType())) {
                if (Arrays.equals(this.f11841c, parameterizedType.getActualTypeArguments())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f11841c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f11840b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f11839a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Class cls = this.f11839a;
        Type type = this.f11840b;
        if (type != null) {
            sb2.append(S3.b.e(type));
            sb2.append("$");
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(S3.b.e(cls));
        }
        Type[] typeArr = this.f11841c;
        if (typeArr.length != 0) {
            AbstractC0528l.y0(typeArr, sb2, ", ", "<", ">", -1, "...", C0990G.f11838a);
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int iHashCode = this.f11839a.hashCode();
        Type type = this.f11840b;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(this.f11841c);
    }

    public final String toString() {
        return getTypeName();
    }
}
