package qc;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f36531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type[] f36532b;

    public d(Type type, Type type2) {
        this.f36531a = type;
        this.f36532b = new Type[]{type2};
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f36532b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return null;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f36531a;
    }
}
