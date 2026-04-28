package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.i;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i> f28261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28262b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28264d;

    public b(List<i> list) {
        this.f28261a = list;
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i7 = this.f28262b; i7 < this.f28261a.size(); i7++) {
            if (this.f28261a.get(i7).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public i a(SSLSocket sSLSocket) throws IOException {
        i iVar;
        int i7 = this.f28262b;
        int size = this.f28261a.size();
        while (true) {
            if (i7 >= size) {
                iVar = null;
                break;
            }
            iVar = this.f28261a.get(i7);
            if (iVar.a(sSLSocket)) {
                this.f28262b = i7 + 1;
                break;
            }
            i7++;
        }
        if (iVar != null) {
            this.f28263c = b(sSLSocket);
            com.mbridge.msdk.thrid.okhttp.internal.a.f28227a.a(iVar, sSLSocket, this.f28264d);
            return iVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f28264d + ", modes=" + this.f28261a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean a(IOException iOException) {
        this.f28264d = true;
        if (!this.f28263c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z3 = iOException instanceof SSLHandshakeException;
        if ((z3 && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z3 || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
    }
}
