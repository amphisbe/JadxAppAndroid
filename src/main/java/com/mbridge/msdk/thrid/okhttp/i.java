package com.mbridge.msdk.thrid.okhttp;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f[] f28214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f[] f28215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f28216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f28217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f28218i;
    public static final i j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f28219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f28220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String[] f28221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String[] f28222d;

    static {
        f fVar = f.f28175n1;
        f fVar2 = f.f28178o1;
        f fVar3 = f.f28181p1;
        f fVar4 = f.f28184q1;
        f fVar5 = f.f28187r1;
        f fVar6 = f.f28137Z0;
        f fVar7 = f.f28148d1;
        f fVar8 = f.f28139a1;
        f fVar9 = f.f28151e1;
        f fVar10 = f.f28167k1;
        f fVar11 = f.f28165j1;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11};
        f28214e = fVarArr;
        f[] fVarArr2 = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, f.f28107K0, f.f28109L0, f.f28162i0, f.f28164j0, f.f28099G, f.f28106K, f.k};
        f28215f = fVarArr2;
        a aVarA = new a(true).a(fVarArr);
        b0 b0Var = b0.TLS_1_3;
        b0 b0Var2 = b0.TLS_1_2;
        f28216g = aVarA.a(b0Var, b0Var2).a(true).a();
        a aVarA2 = new a(true).a(fVarArr2);
        b0 b0Var3 = b0.TLS_1_1;
        b0 b0Var4 = b0.TLS_1_0;
        f28217h = aVarA2.a(b0Var, b0Var2, b0Var3, b0Var4).a(true).a();
        f28218i = new a(true).a(fVarArr2).a(b0Var4).a(true).a();
        j = new a(false).a();
    }

    public i(a aVar) {
        this.f28219a = aVar.f28223a;
        this.f28221c = aVar.f28224b;
        this.f28222d = aVar.f28225c;
        this.f28220b = aVar.f28226d;
    }

    public List<f> a() {
        String[] strArr = this.f28221c;
        if (strArr != null) {
            return f.a(strArr);
        }
        return null;
    }

    public boolean b() {
        return this.f28219a;
    }

    public boolean c() {
        return this.f28220b;
    }

    public List<b0> d() {
        String[] strArr = this.f28222d;
        if (strArr != null) {
            return b0.a(strArr);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        i iVar = (i) obj;
        boolean z3 = this.f28219a;
        if (z3 != iVar.f28219a) {
            return false;
        }
        return !z3 || (Arrays.equals(this.f28221c, iVar.f28221c) && Arrays.equals(this.f28222d, iVar.f28222d) && this.f28220b == iVar.f28220b);
    }

    public int hashCode() {
        if (this.f28219a) {
            return ((((Arrays.hashCode(this.f28221c) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + Arrays.hashCode(this.f28222d)) * 31) + (!this.f28220b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f28219a) {
            return "ConnectionSpec()";
        }
        StringBuilder sbQ = Z1.a.q("ConnectionSpec(cipherSuites=", this.f28221c != null ? a().toString() : "[all enabled]", ", tlsVersions=", this.f28222d != null ? d().toString() : "[all enabled]", ", supportsTlsExtensions=");
        sbQ.append(this.f28220b);
        sbQ.append(")");
        return sbQ.toString();
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f28223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String[] f28224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String[] f28225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f28226d;

        public a(boolean z3) {
            this.f28223a = z3;
        }

        public a a(f... fVarArr) {
            if (!this.f28223a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[fVarArr.length];
            for (int i7 = 0; i7 < fVarArr.length; i7++) {
                strArr[i7] = fVarArr[i7].f28204a;
            }
            return a(strArr);
        }

        public a b(String... strArr) {
            if (!this.f28223a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f28225c = (String[]) strArr.clone();
            return this;
        }

        public a(i iVar) {
            this.f28223a = iVar.f28219a;
            this.f28224b = iVar.f28221c;
            this.f28225c = iVar.f28222d;
            this.f28226d = iVar.f28220b;
        }

        public a a(String... strArr) {
            if (this.f28223a) {
                if (strArr.length != 0) {
                    this.f28224b = (String[]) strArr.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a a(b0... b0VarArr) {
            if (this.f28223a) {
                String[] strArr = new String[b0VarArr.length];
                for (int i7 = 0; i7 < b0VarArr.length; i7++) {
                    strArr[i7] = b0VarArr[i7].f28057a;
                }
                return b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a a(boolean z3) {
            if (this.f28223a) {
                this.f28226d = z3;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public i a() {
            return new i(this);
        }
    }

    private i b(SSLSocket sSLSocket, boolean z3) {
        String[] strArrA = this.f28221c != null ? com.mbridge.msdk.thrid.okhttp.internal.c.a(f.f28140b, sSLSocket.getEnabledCipherSuites(), this.f28221c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrA2 = this.f28222d != null ? com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.f28243q, sSLSocket.getEnabledProtocols(), this.f28222d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iA = com.mbridge.msdk.thrid.okhttp.internal.c.a(f.f28140b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z3 && iA != -1) {
            strArrA = com.mbridge.msdk.thrid.okhttp.internal.c.a(strArrA, supportedCipherSuites[iA]);
        }
        return new a(this).a(strArrA).b(strArrA2).a();
    }

    public void a(SSLSocket sSLSocket, boolean z3) {
        i iVarB = b(sSLSocket, z3);
        String[] strArr = iVarB.f28222d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = iVarB.f28221c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.f28219a) {
            return false;
        }
        String[] strArr = this.f28222d;
        if (strArr != null && !com.mbridge.msdk.thrid.okhttp.internal.c.b(com.mbridge.msdk.thrid.okhttp.internal.c.f28243q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f28221c;
        return strArr2 == null || com.mbridge.msdk.thrid.okhttp.internal.c.b(f.f28140b, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
