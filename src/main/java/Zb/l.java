package Zb;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f9038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f9039b;

    public l(k socketAdapterFactory) {
        Intrinsics.checkNotNullParameter(socketAdapterFactory, "socketAdapterFactory");
        this.f9038a = socketAdapterFactory;
    }

    @Override // Zb.m
    public final boolean a(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f9038a.a(sslSocket);
    }

    @Override // Zb.m
    public final String b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        m mVarD = d(sslSocket);
        if (mVarD != null) {
            return mVarD.b(sslSocket);
        }
        return null;
    }

    @Override // Zb.m
    public final void c(SSLSocket sslSocket, String str, List protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        m mVarD = d(sslSocket);
        if (mVarD != null) {
            mVarD.c(sslSocket, str, protocols);
        }
    }

    public final synchronized m d(SSLSocket sSLSocket) {
        try {
            if (this.f9039b == null && this.f9038a.a(sSLSocket)) {
                this.f9039b = this.f9038a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9039b;
    }

    @Override // Zb.m
    public final boolean isSupported() {
        return true;
    }
}
