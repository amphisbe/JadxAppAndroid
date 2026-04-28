package Pb;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import dc.C3336g;
import dc.C3337h;
import dc.C3340k;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import r6.C4350b;
import y6.u0;

/* JADX INFO: renamed from: Pb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0597e {
    public static final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f6574l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f6575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f6576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f6578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D f6581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f6582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6583i;
    public final long j;

    static {
        Yb.n nVar = Yb.n.f8716a;
        Yb.n.f8716a.getClass();
        k = "OkHttp-Sent-Millis";
        Yb.n.f8716a.getClass();
        f6574l = "OkHttp-Received-Millis";
    }

    public C0597e(dc.J rawSource) {
        F fA;
        Intrinsics.checkNotNullParameter(rawSource, "rawSource");
        try {
            dc.D d9 = U8.b.d(rawSource);
            String strP = d9.p(Long.MAX_VALUE);
            Intrinsics.checkNotNullParameter(strP, "<this>");
            try {
                Intrinsics.checkNotNullParameter(strP, "<this>");
                E e2 = new E();
                e2.d(strP, null);
                fA = e2.a();
            } catch (IllegalArgumentException unused) {
                fA = null;
            }
            if (fA == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(strP));
                Yb.n nVar = Yb.n.f8716a;
                Yb.n.f8716a.getClass();
                Yb.n.i(5, "cache corruption", iOException);
                throw iOException;
            }
            this.f6575a = fA;
            this.f6577c = d9.p(Long.MAX_VALUE);
            C c5 = new C(0);
            int iD = u0.D(d9);
            for (int i7 = 0; i7 < iD; i7++) {
                c5.b(d9.p(Long.MAX_VALUE));
            }
            this.f6576b = c5.e();
            Ub.h hVarX = M4.l.x(d9.p(Long.MAX_VALUE));
            this.f6578d = hVarX.f7896a;
            this.f6579e = hVarX.f7897b;
            this.f6580f = hVarX.f7898c;
            C c8 = new C(0);
            int iD2 = u0.D(d9);
            for (int i9 = 0; i9 < iD2; i9++) {
                c8.b(d9.p(Long.MAX_VALUE));
            }
            String str = k;
            String strG = c8.g(str);
            String str2 = f6574l;
            String strG2 = c8.g(str2);
            c8.h(str);
            c8.h(str2);
            this.f6583i = strG != null ? Long.parseLong(strG) : 0L;
            this.j = strG2 != null ? Long.parseLong(strG2) : 0L;
            this.f6581g = c8.e();
            if (Intrinsics.areEqual(this.f6575a.f6413a, "https")) {
                String strP2 = d9.p(Long.MAX_VALUE);
                if (strP2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strP2 + '\"');
                }
                C0606n cipherSuite = C0606n.f6604b.e(d9.p(Long.MAX_VALUE));
                List peerCertificates = a(d9);
                List localCertificates = a(d9);
                d0 tlsVersion = !d9.d() ? Yb.d.X(d9.p(Long.MAX_VALUE)) : d0.SSL_3_0;
                Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
                Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
                Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
                Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
                this.f6582h = new B(tlsVersion, cipherSuite, Qb.c.w(localCertificates), new A(Qb.c.w(peerCertificates), 0));
            } else {
                this.f6582h = null;
            }
            u0.e(rawSource, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                u0.e(rawSource, th);
                throw th2;
            }
        }
    }

    public static List a(dc.D d9) throws IOException {
        int iD = u0.D(d9);
        if (iD == -1) {
            return K9.w.f4882a;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            ArrayList arrayList = new ArrayList(iD);
            for (int i7 = 0; i7 < iD; i7++) {
                String strP = d9.p(Long.MAX_VALUE);
                C3337h c3337h = new C3337h();
                C3340k c3340k = C3340k.f31224d;
                C3340k c3340kO = C4350b.o(strP);
                if (c3340kO == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                c3337h.P(c3340kO);
                arrayList.add(certificateFactory.generateCertificate(new C3336g(c3337h, 0)));
            }
            return arrayList;
        } catch (CertificateException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public static void b(dc.C c5, List list) throws IOException {
        try {
            c5.C(list.size());
            c5.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] bytes = ((Certificate) it.next()).getEncoded();
                C3340k c3340k = C3340k.f31224d;
                Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                c5.A(C4350b.v(bytes).a());
                c5.writeByte(10);
            }
        } catch (CertificateEncodingException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public final void c(G1.b editor) {
        F f5 = this.f6575a;
        B b8 = this.f6582h;
        D d9 = this.f6581g;
        D d10 = this.f6576b;
        Intrinsics.checkNotNullParameter(editor, "editor");
        dc.C c5 = U8.b.c(editor.g(0));
        try {
            c5.A(f5.f6421i);
            c5.writeByte(10);
            c5.A(this.f6577c);
            c5.writeByte(10);
            c5.C(d10.size());
            c5.writeByte(10);
            int size = d10.size();
            for (int i7 = 0; i7 < size; i7++) {
                c5.A(d10.g(i7));
                c5.A(": ");
                c5.A(d10.j(i7));
                c5.writeByte(10);
            }
            O protocol = this.f6578d;
            int i9 = this.f6579e;
            String message = this.f6580f;
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            Intrinsics.checkNotNullParameter(message, "message");
            StringBuilder sb2 = new StringBuilder();
            if (protocol == O.HTTP_1_0) {
                sb2.append("HTTP/1.0");
            } else {
                sb2.append("HTTP/1.1");
            }
            sb2.append(' ');
            sb2.append(i9);
            sb2.append(' ');
            sb2.append(message);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            c5.A(string);
            c5.writeByte(10);
            c5.C(d9.size() + 2);
            c5.writeByte(10);
            int size2 = d9.size();
            for (int i10 = 0; i10 < size2; i10++) {
                c5.A(d9.g(i10));
                c5.A(": ");
                c5.A(d9.j(i10));
                c5.writeByte(10);
            }
            c5.A(k);
            c5.A(": ");
            c5.C(this.f6583i);
            c5.writeByte(10);
            c5.A(f6574l);
            c5.A(": ");
            c5.C(this.j);
            c5.writeByte(10);
            if (Intrinsics.areEqual(f5.f6413a, "https")) {
                c5.writeByte(10);
                Intrinsics.checkNotNull(b8);
                c5.A(b8.f6400b.f6621a);
                c5.writeByte(10);
                b(c5, b8.a());
                b(c5, b8.f6401c);
                c5.A(b8.f6399a.f6573a);
                c5.writeByte(10);
            }
            u0.e(c5, null);
        } finally {
        }
    }

    public C0597e(X response) {
        D d9;
        Intrinsics.checkNotNullParameter(response, "response");
        Q q10 = response.f6528a;
        this.f6575a = q10.f6504a;
        Intrinsics.checkNotNullParameter(response, "<this>");
        X x3 = response.f6535h;
        Intrinsics.checkNotNull(x3);
        D d10 = x3.f6528a.f6506c;
        D d11 = response.f6533f;
        Set setN = u0.N(d11);
        if (setN.isEmpty()) {
            d9 = Qb.c.f6779b;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = d10.size();
            for (int i7 = 0; i7 < size; i7++) {
                String name = d10.g(i7);
                if (setN.contains(name)) {
                    String value = d10.j(i7);
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    M4.l.c(name);
                    M4.l.d(value, name);
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    arrayList.add(name);
                    arrayList.add(mb.u.s0(value).toString());
                }
            }
            d9 = new D((String[]) arrayList.toArray(new String[0]));
        }
        this.f6576b = d9;
        this.f6577c = q10.f6505b;
        this.f6578d = response.f6529b;
        this.f6579e = response.f6531d;
        this.f6580f = response.f6530c;
        this.f6581g = d11;
        this.f6582h = response.f6532e;
        this.f6583i = response.k;
        this.j = response.f6537l;
    }
}
