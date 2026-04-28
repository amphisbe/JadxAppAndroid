package Pb;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0608p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0608p f6622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0608p f6623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0608p f6624g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f6627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f6628d;

    static {
        C0606n c0606n = C0606n.f6618r;
        C0606n c0606n2 = C0606n.f6619s;
        C0606n c0606n3 = C0606n.f6620t;
        C0606n c0606n4 = C0606n.f6612l;
        C0606n c0606n5 = C0606n.f6614n;
        C0606n c0606n6 = C0606n.f6613m;
        C0606n c0606n7 = C0606n.f6615o;
        C0606n c0606n8 = C0606n.f6617q;
        C0606n c0606n9 = C0606n.f6616p;
        C0606n[] c0606nArr = {c0606n, c0606n2, c0606n3, c0606n4, c0606n5, c0606n6, c0606n7, c0606n8, c0606n9, C0606n.j, C0606n.k, C0606n.f6610h, C0606n.f6611i, C0606n.f6608f, C0606n.f6609g, C0606n.f6607e};
        I.e eVar = new I.e();
        eVar.d((C0606n[]) Arrays.copyOf(new C0606n[]{c0606n, c0606n2, c0606n3, c0606n4, c0606n5, c0606n6, c0606n7, c0606n8, c0606n9}, 9));
        d0 d0Var = d0.TLS_1_3;
        d0 d0Var2 = d0.TLS_1_2;
        eVar.f(d0Var, d0Var2);
        if (!eVar.f3869a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        eVar.f3870b = true;
        eVar.b();
        I.e eVar2 = new I.e();
        eVar2.d((C0606n[]) Arrays.copyOf(c0606nArr, 16));
        eVar2.f(d0Var, d0Var2);
        if (!eVar2.f3869a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        eVar2.f3870b = true;
        f6622e = eVar2.b();
        I.e eVar3 = new I.e();
        eVar3.d((C0606n[]) Arrays.copyOf(c0606nArr, 16));
        eVar3.f(d0Var, d0Var2, d0.TLS_1_1, d0.TLS_1_0);
        if (!eVar3.f3869a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        eVar3.f3870b = true;
        f6623f = eVar3.b();
        f6624g = new C0608p(false, false, null, null);
    }

    public C0608p(boolean z3, boolean z7, String[] strArr, String[] strArr2) {
        this.f6625a = z3;
        this.f6626b = z7;
        this.f6627c = strArr;
        this.f6628d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f6627c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C0606n.f6604b.e(str));
        }
        return K9.t.c1(arrayList);
    }

    public final boolean b(SSLSocket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.f6625a) {
            return false;
        }
        String[] strArr = this.f6628d;
        if (strArr != null) {
            String[] enabledProtocols = socket.getEnabledProtocols();
            M9.a aVar = M9.a.f5816b;
            Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
            if (!Qb.c.i(aVar, strArr, enabledProtocols)) {
                return false;
            }
        }
        String[] strArr2 = this.f6627c;
        if (strArr2 != null) {
            return Qb.c.i(C0606n.f6605c, strArr2, socket.getEnabledCipherSuites());
        }
        return true;
    }

    public final List c() {
        String[] strArr = this.f6628d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Yb.d.X(str));
        }
        return K9.t.c1(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0608p)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0608p c0608p = (C0608p) obj;
        boolean z3 = c0608p.f6625a;
        boolean z7 = this.f6625a;
        if (z7 != z3) {
            return false;
        }
        return !z7 || (Arrays.equals(this.f6627c, c0608p.f6627c) && Arrays.equals(this.f6628d, c0608p.f6628d) && this.f6626b == c0608p.f6626b);
    }

    public final int hashCode() {
        if (!this.f6625a) {
            return 17;
        }
        String[] strArr = this.f6627c;
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f6628d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f6626b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f6625a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return Z1.a.o(sb2, this.f6626b, ')');
    }
}
