package c7;

import F0.C0455b;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f12214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12215c;

    public q(Method method, Object obj) {
        this.f12214b = method;
        this.f12215c = obj;
    }

    @Override // c7.u
    public final Object a(Class cls) {
        String strD = C0455b.d(cls);
        if (strD != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strD));
        }
        return this.f12214b.invoke(this.f12215c, cls);
    }
}
