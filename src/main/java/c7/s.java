package c7;

import F0.C0455b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f12218b;

    public s(Method method) {
        this.f12218b = method;
    }

    @Override // c7.u
    public final Object a(Class cls) {
        String strD = C0455b.d(cls);
        if (strD != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strD));
        }
        return this.f12218b.invoke(null, cls, Object.class);
    }
}
