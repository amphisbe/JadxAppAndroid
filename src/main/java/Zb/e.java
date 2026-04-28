package Zb;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements k {
    @Override // Zb.k
    public final boolean a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        String name = sslSocket.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "sslSocket.javaClass.name");
        return u.g0(name, "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // Zb.k
    public final m b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        e eVar = f.f9030f;
        Class<?> cls = sslSocket.getClass();
        Class<?> superclass = cls;
        while (!Intrinsics.areEqual(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError(Z1.a.i(cls, "No OpenSSLSocketImpl superclass of socket of type "));
            }
        }
        Intrinsics.checkNotNull(superclass);
        return new f(superclass);
    }
}
