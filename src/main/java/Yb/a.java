package Yb;

import K9.AbstractC0528l;
import a5.AbstractC0702b;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f8690d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8691c;

    static {
        f8690d = Rb.c.H() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        Zb.m[] elements = {(!Rb.c.H() || Build.VERSION.SDK_INT < 29) ? null : new Zb.a(), new Zb.l(Zb.f.f9030f), new Zb.l(Zb.j.f9037a), new Zb.l(Zb.h.f9036a)};
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayListS0 = AbstractC0528l.s0(elements);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListS0) {
            if (((Zb.m) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.f8691c = arrayList;
    }

    @Override // Yb.n
    public final AbstractC0702b b(X509TrustManager trustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        Zb.b bVar = x509TrustManagerExtensions != null ? new Zb.b(trustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : super.b(trustManager);
    }

    @Override // Yb.n
    public final void d(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Iterator it = this.f8691c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Zb.m) next).a(sslSocket)) {
                    break;
                }
            }
        }
        Zb.m mVar = (Zb.m) next;
        if (mVar != null) {
            mVar.c(sslSocket, str, protocols);
        }
    }

    @Override // Yb.n
    public final String f(SSLSocket sslSocket) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Iterator it = this.f8691c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Zb.m) next).a(sslSocket)) {
                break;
            }
        }
        Zb.m mVar = (Zb.m) next;
        if (mVar != null) {
            return mVar.b(sslSocket);
        }
        return null;
    }

    @Override // Yb.n
    public final boolean h(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
