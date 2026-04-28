package Zb;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes4.dex */
public class f implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f9030f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f9031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f9032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f9033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f9034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f9035e;

    static {
        Intrinsics.checkNotNullParameter("com.google.android.gms.org.conscrypt", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
        f9030f = new e();
    }

    public f(Class sslSocketClass) throws NoSuchMethodException {
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        this.f9031a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        Intrinsics.checkNotNullExpressionValue(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f9032b = declaredMethod;
        this.f9033c = sslSocketClass.getMethod("setHostname", String.class);
        this.f9034d = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f9035e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // Zb.m
    public final boolean a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f9031a.isInstance(sslSocket);
    }

    @Override // Zb.m
    public final String b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (!a(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f9034d.invoke(sslSocket, null);
            if (bArr != null) {
                return new String(bArr, AbstractC3930a.f34522a);
            }
            return null;
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if ((cause instanceof NullPointerException) && Intrinsics.areEqual(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e10);
        }
    }

    @Override // Zb.m
    public final void c(SSLSocket sslSocket, String str, List protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (a(sslSocket)) {
            try {
                this.f9032b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f9033c.invoke(sslSocket, str);
                }
                Method method = this.f9035e;
                Yb.n nVar = Yb.n.f8716a;
                method.invoke(sslSocket, Rb.c.y(protocols));
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    @Override // Zb.m
    public final boolean isSupported() {
        boolean z3 = Yb.c.f8694e;
        return Yb.c.f8694e;
    }
}
