package Pb;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f6399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0606n f6400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f6401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J9.n f6402d;

    public B(d0 tlsVersion, C0606n cipherSuite, List localCertificates, W9.a peerCertificatesFn) {
        Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
        Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
        Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
        Intrinsics.checkNotNullParameter(peerCertificatesFn, "peerCertificatesFn");
        this.f6399a = tlsVersion;
        this.f6400b = cipherSuite;
        this.f6401c = localCertificates;
        this.f6402d = C8.a.l(new Ab.f(peerCertificatesFn));
    }

    public final List a() {
        return (List) this.f6402d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            B b8 = (B) obj;
            if (b8.f6399a == this.f6399a && Intrinsics.areEqual(b8.f6400b, this.f6400b) && Intrinsics.areEqual(b8.a(), a()) && Intrinsics.areEqual(b8.f6401c, this.f6401c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6401c.hashCode() + ((a().hashCode() + ((this.f6400b.hashCode() + ((this.f6399a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listA = a();
        ArrayList arrayList = new ArrayList(K9.q.k0(listA, 10));
        for (Certificate certificate : listA) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "type");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f6399a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f6400b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f6401c;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                Intrinsics.checkNotNullExpressionValue(type, "type");
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
