package lc;

import M4.l;
import Pb.A;
import Pb.B;
import Pb.C;
import Pb.C0606n;
import Pb.C0612u;
import Pb.D;
import Pb.O;
import Pb.X;
import Pb.d0;
import Ub.h;
import Yb.n;
import com.just.agentweb.DefaultWebClient;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import dc.C3336g;
import dc.C3337h;
import dc.C3340k;
import dc.J;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f34270l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f34272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f34274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D f34277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f34278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f34279i;
    public final long j;

    static {
        n.f8716a.getClass();
        k = "OkHttp-Sent-Millis";
        n.f8716a.getClass();
        f34270l = "OkHttp-Received-Millis";
    }

    public c(J j) throws IOException {
        C0606n cipherSuite;
        try {
            dc.D d9 = U8.b.d(j);
            this.f34271a = d9.p(Long.MAX_VALUE);
            this.f34273c = d9.p(Long.MAX_VALUE);
            C c5 = new C(0);
            int iA = d.a(d9);
            for (int i7 = 0; i7 < iA; i7++) {
                a(c5, d9.p(Long.MAX_VALUE));
            }
            this.f34272b = c5.e();
            h hVarM = android.support.v4.media.session.a.M(d9.p(Long.MAX_VALUE));
            this.f34274d = hVarM.f7896a;
            this.f34275e = hVarM.f7897b;
            this.f34276f = hVarM.f7898c;
            C c8 = new C(0);
            int iA2 = d.a(d9);
            for (int i9 = 0; i9 < iA2; i9++) {
                a(c8, d9.p(Long.MAX_VALUE));
            }
            String str = k;
            String strG = c8.g(str);
            String str2 = f34270l;
            String strG2 = c8.g(str2);
            c8.h(str);
            c8.h(str2);
            this.f34279i = strG != null ? Long.parseLong(strG) : 0L;
            this.j = strG2 != null ? Long.parseLong(strG2) : 0L;
            this.f34277g = c8.e();
            if (this.f34271a.startsWith(DefaultWebClient.HTTPS_SCHEME)) {
                String strP = d9.p(Long.MAX_VALUE);
                if (strP.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strP + "\"");
                }
                String strP2 = d9.p(Long.MAX_VALUE);
                C0612u c0612u = C0606n.f6604b;
                synchronized (C0606n.class) {
                    cipherSuite = C0606n.f6604b.e(strP2);
                }
                List peerCertificates = b(d9);
                List localCertificates = b(d9);
                d0 tlsVersion = !d9.d() ? Yb.d.X(d9.p(Long.MAX_VALUE)) : d0.SSL_3_0;
                Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
                Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
                Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
                Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
                this.f34278h = new B(tlsVersion, cipherSuite, Qb.c.w(localCertificates), new A(Qb.c.w(peerCertificates), 0));
            } else {
                this.f34278h = null;
            }
            j.close();
        } catch (Throwable th) {
            j.close();
            throw th;
        }
    }

    public static void a(C c5, String str) {
        int iIndexOf = str.indexOf(":", 1);
        if (iIndexOf != -1) {
            c5.d(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        } else if (str.startsWith(":")) {
            c5.d("", str.substring(1));
        } else {
            c5.d("", str);
        }
    }

    public static List b(dc.D d9) throws IOException {
        int iA = d.a(d9);
        if (iA == -1) {
            return Collections.emptyList();
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            ArrayList arrayList = new ArrayList(iA);
            for (int i7 = 0; i7 < iA; i7++) {
                String strP = d9.p(Long.MAX_VALUE);
                C3337h c3337h = new C3337h();
                C3340k c3340k = C3340k.f31224d;
                c3337h.P(C4350b.o(strP));
                arrayList.add(certificateFactory.generateCertificate(new C3336g(c3337h, 0)));
            }
            return arrayList;
        } catch (CertificateException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public static void c(dc.C c5, List list) throws IOException {
        try {
            c5.C(list.size());
            c5.writeByte(10);
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                c5.A(C3340k.l(((Certificate) list.get(i7)).getEncoded()).a());
                c5.writeByte(10);
            }
        } catch (CertificateEncodingException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public final void d(G1.b bVar) {
        dc.C c5 = U8.b.c(bVar.g(0));
        String str = this.f34271a;
        c5.A(str);
        c5.writeByte(10);
        c5.A(this.f34273c);
        c5.writeByte(10);
        D d9 = this.f34272b;
        c5.C(d9.size());
        c5.writeByte(10);
        int size = d9.size();
        for (int i7 = 0; i7 < size; i7++) {
            c5.A(d9.g(i7));
            c5.A(": ");
            c5.A(d9.j(i7));
            c5.writeByte(10);
        }
        O protocol = this.f34274d;
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        String message = this.f34276f;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb2 = new StringBuilder();
        if (protocol == O.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f34275e);
        sb2.append(' ');
        sb2.append(message);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        c5.A(string);
        c5.writeByte(10);
        D d10 = this.f34277g;
        c5.C(d10.size() + 2);
        c5.writeByte(10);
        int size2 = d10.size();
        for (int i9 = 0; i9 < size2; i9++) {
            c5.A(d10.g(i9));
            c5.A(": ");
            c5.A(d10.j(i9));
            c5.writeByte(10);
        }
        c5.A(k);
        c5.A(": ");
        c5.C(this.f34279i);
        c5.writeByte(10);
        c5.A(f34270l);
        c5.A(": ");
        c5.C(this.j);
        c5.writeByte(10);
        if (str.startsWith(DefaultWebClient.HTTPS_SCHEME)) {
            c5.writeByte(10);
            B b8 = this.f34278h;
            c5.A(b8.f6400b.f6621a);
            c5.writeByte(10);
            c(c5, b8.a());
            c(c5, b8.f6401c);
            c5.A(b8.f6399a.f6573a);
            c5.writeByte(10);
        }
        c5.close();
    }

    public c(X x3) {
        D d9;
        this.f34271a = x3.f6528a.f6504a.f6421i;
        D d10 = x3.f6535h.f6528a.f6506c;
        Set setEmptySet = Collections.emptySet();
        D d11 = x3.f6533f;
        int size = d11.size();
        for (int i7 = 0; i7 < size; i7++) {
            if ("Vary".equalsIgnoreCase(d11.g(i7))) {
                String strJ = d11.j(i7);
                setEmptySet = setEmptySet.isEmpty() ? new TreeSet(String.CASE_INSENSITIVE_ORDER) : setEmptySet;
                for (String str : strJ.split(",")) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        if (setEmptySet.isEmpty()) {
            d9 = new D((String[]) new ArrayList(20).toArray(new String[0]));
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size2 = d10.size();
            for (int i9 = 0; i9 < size2; i9++) {
                String name = d10.g(i9);
                if (setEmptySet.contains(name)) {
                    String value = d10.j(i9);
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    l.c(name);
                    l.d(value, name);
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    arrayList.add(name);
                    arrayList.add(u.s0(value).toString());
                }
            }
            d9 = new D((String[]) arrayList.toArray(new String[0]));
        }
        this.f34272b = d9;
        this.f34273c = x3.f6528a.f6505b;
        this.f34274d = x3.f6529b;
        this.f34275e = x3.f6531d;
        this.f34276f = x3.f6530c;
        this.f34277g = d11;
        this.f34278h = x3.f6532e;
        this.f34279i = x3.k;
        this.j = x3.f6537l;
    }
}
