package Yb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements cc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f8692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f8693b;

    public b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        Intrinsics.checkNotNullParameter(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
        this.f8692a = trustManager;
        this.f8693b = findByIssuerAndSignatureMethod;
    }

    @Override // cc.d
    public final X509Certificate a(X509Certificate cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        try {
            Object objInvoke = this.f8693b.invoke(this.f8692a, cert);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
            return ((TrustAnchor) objInvoke).getTrustedCert();
        } catch (IllegalAccessException e2) {
            throw new AssertionError("unable to get issues and signature", e2);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f8692a, bVar.f8692a) && Intrinsics.areEqual(this.f8693b, bVar.f8693b);
    }

    public final int hashCode() {
        return this.f8693b.hashCode() + (this.f8692a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f8692a + ", findByIssuerAndSignatureMethod=" + this.f8693b + ')';
    }
}
