package M4;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5645a;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method m3, Object[] objArr) {
        switch (this.f5645a) {
            case 0:
                if (!Y4.a.b(this)) {
                    try {
                        Intrinsics.checkNotNullParameter(proxy, "proxy");
                        Intrinsics.checkNotNullParameter(m3, "m");
                        if (Intrinsics.areEqual(m3.getName(), "onBillingSetupFinished")) {
                            d dVar = g.f5649s;
                            d.c().set(true);
                        } else {
                            String name = m3.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "m.name");
                            if (u.H(name, "onBillingServiceDisconnected", false)) {
                                d dVar2 = g.f5649s;
                                d.c().set(false);
                            }
                        }
                    } catch (Throwable th) {
                        Y4.a.a(this, th);
                    }
                }
                break;
            default:
                if (!Y4.a.b(this)) {
                    try {
                        Intrinsics.checkNotNullParameter(proxy, "proxy");
                        Intrinsics.checkNotNullParameter(m3, "m");
                    } catch (Throwable th2) {
                        Y4.a.a(this, th2);
                    }
                }
                break;
        }
        return null;
        return null;
    }
}
