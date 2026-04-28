package c7;

import F0.C0455b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f12216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12217c;

    public r(Method method, int i7) {
        this.f12216b = method;
        this.f12217c = i7;
    }

    @Override // c7.u
    public final Object a(Class cls) {
        String strD = C0455b.d(cls);
        if (strD != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strD));
        }
        return this.f12216b.invoke(null, cls, Integer.valueOf(this.f12217c));
    }
}
