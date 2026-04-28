package com.mbridge.msdk.tracker.network;

import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.core.network.core.OkHttp3Client;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile long f28885A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile long f28886B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private volatile long f28887C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile long f28888D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private volatile long f28889E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private volatile long f28890F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile long f28891G;
    private volatile long H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private volatile List<InetAddress> f28892I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private volatile InetSocketAddress f28893J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private volatile Proxy f28894K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private volatile com.mbridge.msdk.thrid.okhttp.o f28895L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private volatile com.mbridge.msdk.thrid.okhttp.u f28896M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile IOException f28897N;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private volatile Exception f28899P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f28901R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f28902S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f28903T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f28904U;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile String f28908d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile long f28910f;
    private volatile String j;
    private volatile String k;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile long f28921s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile long f28922t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile IOException f28923u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile long f28924v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile long f28925w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile long f28927y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile long f28928z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile String f28905a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f28906b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f28907c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile String f28909e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile int f28911g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile String f28912h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f28913i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile String f28914l = OkHttp3Client.NETWORK_CLIENT_OKHTTP;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f28915m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicInteger f28916n = new AtomicInteger(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile String f28917o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile long f28918p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile long f28919q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile long f28920r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile String f28926x = "system";

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private volatile boolean f28898O = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private volatile boolean f28900Q = false;

    public p(String str, String str2) {
        this.f28908d = "";
        this.j = "un_known";
        this.k = "";
        this.j = str;
        this.k = str2;
        this.f28908d = UUID.randomUUID().toString();
    }

    private void P() {
        try {
            JSONObject jSONObjectX = x();
            com.mbridge.msdk.tracker.e eVarA = a(jSONObjectX, "m_request_end");
            if (MBridgeConstans.DEBUG) {
                p0.a("NetworkMonitor_" + H(), "request  end  monitor = " + jSONObjectX.toString());
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().d().d(eVarA);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                p0.b("NetworkMonitor", "reportRequestEnd ", th);
            }
        }
    }

    private void Q() {
        try {
            JSONObject jSONObjectZ = z();
            com.mbridge.msdk.tracker.e eVarA = a(jSONObjectZ, "m_request_start");
            if (MBridgeConstans.DEBUG) {
                p0.a("NetworkMonitor_" + H(), "request start monitor = " + jSONObjectZ.toString());
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().d().d(eVarA);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                p0.b("NetworkMonitor", "reportRequestStart ", th);
            }
        }
    }

    private void T() {
        this.f28897N = null;
        this.f28923u = null;
        this.f28899P = null;
        this.f28921s = 0L;
        this.f28922t = 0L;
        this.f28924v = 0L;
        this.f28925w = 0L;
        this.f28927y = 0L;
        this.f28928z = 0L;
        this.f28885A = 0L;
        this.f28886B = 0L;
        this.f28887C = 0L;
        this.f28888D = 0L;
        this.f28889E = 0L;
        this.f28890F = 0L;
        this.f28891G = 0L;
        this.H = 0L;
        this.f28919q = 0L;
        this.f28920r = 0L;
        this.f28915m = false;
        this.f28911g = -1;
        this.f28913i = -1;
        this.f28912h = "";
        this.f28917o = "";
        this.f28918p = 0L;
        this.f28900Q = false;
    }

    private JSONObject x() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", "m_request_end");
        jSONObject.put("uuid", M());
        jSONObject.put("request_uuid", A());
        jSONObject.put("url", L());
        jSONObject.put("timeout", I());
        jSONObject.put("timeout_connection", e());
        jSONObject.put("timeout_read", s());
        jSONObject.put("timeout_write", N());
        jSONObject.put("scene", H());
        jSONObject.put("lrid", n());
        jSONObject.put("method", o());
        jSONObject.put("adtp", b());
        jSONObject.put("http_stack", m());
        jSONObject.put("retry_count", v() - 1);
        jSONObject.put("request_wait_duration", this.f28910f);
        jSONObject.put("duration", j());
        jSONObject.put("request_duration", w());
        jSONObject.put("response_code", E());
        String strH = h();
        jSONObject.put("dns_result", strH);
        jSONObject.put("dns_status", TextUtils.isEmpty(strH) ? 2 : 1);
        jSONObject.put("is_connection_acquired", O() ? 1 : 0);
        jSONObject.put("address", c());
        jSONObject.put("port", p());
        jSONObject.put("proxy", r());
        jSONObject.put("protocol", q());
        jSONObject.put("tls_version", J());
        jSONObject.put("content_type", f());
        int iG = G();
        jSONObject.put("result", iG);
        if (iG != 1) {
            jSONObject.put("error_type", l());
            jSONObject.put("reason", k());
        }
        jSONObject.put("dns_duration", g());
        jSONObject.put("connect_duration", d());
        jSONObject.put("request_header_duration", y());
        jSONObject.put("request_body_duration", t());
        jSONObject.put("request_body_size", u());
        jSONObject.put("response_header_duration", F());
        jSONObject.put("response_body_duration", C());
        jSONObject.put("response_body_size", D());
        jSONObject.put("transmission_duration", K());
        jSONObject.put("current_response_body_size", B());
        jSONObject.put("dns_type", i());
        return jSONObject;
    }

    private JSONObject z() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", "m_request_start");
        jSONObject.put("uuid", M());
        jSONObject.put("request_uuid", A());
        jSONObject.put("lrid", n());
        jSONObject.put("url", L());
        jSONObject.put("timeout", I());
        jSONObject.put("timeout_connection", e());
        jSONObject.put("timeout_read", s());
        jSONObject.put("timeout_write", N());
        jSONObject.put("scene", H());
        jSONObject.put("method", o());
        jSONObject.put("adtp", b());
        jSONObject.put("http_stack", m());
        jSONObject.put("retry_count", v() - 1);
        jSONObject.put("request_wait_duration", this.f28910f);
        return jSONObject;
    }

    public String A() {
        return TextUtils.isEmpty(this.f28909e) ? "" : this.f28909e;
    }

    public long B() {
        return this.f28920r;
    }

    public long C() {
        return this.H - this.f28891G;
    }

    public long D() {
        return this.f28919q;
    }

    public int E() {
        return this.f28913i;
    }

    public long F() {
        return this.f28890F - this.f28889E;
    }

    public int G() {
        return this.f28911g;
    }

    public String H() {
        return TextUtils.isEmpty(this.j) ? "un_known" : this.j;
    }

    public long I() {
        return this.f28901R;
    }

    public String J() {
        if (this.f28895L != null) {
            try {
                com.mbridge.msdk.thrid.okhttp.b0 b0VarC = this.f28895L.c();
                return b0VarC == null ? "" : b0VarC.a();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("NetworkMonitor", "getTlsVersion ", e2);
                }
            }
        }
        return "";
    }

    public long K() {
        return this.f28889E - this.f28885A;
    }

    public String L() {
        return TextUtils.isEmpty(this.f28905a) ? "" : this.f28905a;
    }

    public String M() {
        return TextUtils.isEmpty(this.f28908d) ? "" : this.f28908d;
    }

    public long N() {
        return this.f28904U;
    }

    public boolean O() {
        return this.f28915m;
    }

    public void R() {
        this.f28887C = SystemClock.elapsedRealtime();
    }

    public void S() {
        this.f28885A = SystemClock.elapsedRealtime();
    }

    public void U() {
        this.f28891G = SystemClock.elapsedRealtime();
    }

    public void V() {
        this.f28889E = SystemClock.elapsedRealtime();
    }

    public void W() {
    }

    public void a(String str) {
        this.f28907c = str;
    }

    public void b(com.mbridge.msdk.thrid.okhttp.g gVar) {
    }

    public void c(String str) {
        this.f28926x = str;
    }

    public void d(String str) {
        this.f28912h = str;
    }

    public void e(long j) {
        this.f28902S = j;
    }

    public void f(String str) {
        this.f28905a = str;
    }

    public long g() {
        return this.f28925w - this.f28924v;
    }

    public String h() {
        if (this.f28892I == null || this.f28892I.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < this.f28892I.size(); i7++) {
            try {
                InetAddress inetAddress = this.f28892I.get(i7);
                if (inetAddress != null) {
                    sb2.append(inetAddress.getHostAddress());
                    if (i7 != this.f28892I.size() - 1) {
                        sb2.append(",");
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("NetworkMonitor", "getDnsResult ", e2);
                }
            }
        }
        return sb2.toString();
    }

    public void i(long j) {
        this.f28901R = j;
    }

    public void j(long j) {
        this.f28904U = j;
    }

    public String k() {
        try {
            if (this.f28897N != null) {
                String name = this.f28897N.getClass().getName();
                String message = this.f28897N.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    return a("connection: %s ", name, message);
                }
            }
            if (this.f28923u != null) {
                String name2 = this.f28923u.getClass().getName();
                String message2 = this.f28923u.getMessage();
                if (!TextUtils.isEmpty(message2)) {
                    return a("call: %s ", name2, message2);
                }
            }
            if (this.f28899P == null) {
                return "un_known";
            }
            String name3 = this.f28899P.getClass().getName();
            String message3 = this.f28899P.getMessage();
            return !TextUtils.isEmpty(message3) ? a("error: %s ", name3, message3) : "un_known";
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return "un_known";
            }
            p0.b("NetworkMonitor", "getError ", e2);
            return "un_known";
        }
    }

    public String l() {
        return this.f28912h;
    }

    public String m() {
        return this.f28914l;
    }

    public String n() {
        return TextUtils.isEmpty(this.f28906b) ? "" : this.f28906b;
    }

    public String o() {
        return TextUtils.isEmpty(this.k) ? "" : this.k;
    }

    public int p() {
        if (this.f28893J != null) {
            return this.f28893J.getPort();
        }
        return -1;
    }

    public String q() {
        return this.f28896M != null ? this.f28896M.toString() : "";
    }

    public String r() {
        Proxy.Type type;
        return (this.f28894K == null || (type = this.f28894K.type()) == null) ? "" : type.toString();
    }

    public long s() {
        return this.f28903T;
    }

    public long t() {
        return this.f28888D - this.f28887C;
    }

    public long u() {
        return this.f28918p;
    }

    public int v() {
        return this.f28916n.getAndAdd(0);
    }

    public long w() {
        return this.f28922t - this.f28921s;
    }

    public long y() {
        return this.f28886B - this.f28885A;
    }

    public void a(com.mbridge.msdk.thrid.okhttp.d dVar) {
        this.f28921s = SystemClock.elapsedRealtime();
    }

    public String b() {
        return TextUtils.isEmpty(this.f28907c) ? "" : this.f28907c;
    }

    public String c() {
        if (this.f28893J != null) {
            try {
                InetAddress address = this.f28893J.getAddress();
                if (address == null) {
                    return "";
                }
                String hostAddress = address.getHostAddress();
                return TextUtils.isEmpty(hostAddress) ? "" : hostAddress;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("NetworkMonitor", "getAddress ", e2);
                }
            }
        }
        return "";
    }

    public long d() {
        return this.f28928z - this.f28927y;
    }

    public long e() {
        return this.f28902S;
    }

    public void f(long j) {
        this.f28903T = j;
    }

    public void g(long j) {
        this.f28918p = j;
    }

    public String i() {
        return TextUtils.isEmpty(this.f28926x) ? "system" : this.f28926x;
    }

    public long j() {
        return (this.f28922t - this.f28921s) + this.f28910f;
    }

    public void a() {
        this.f28924v = SystemClock.elapsedRealtime();
    }

    public void b(int i7) {
        this.f28913i = i7;
    }

    public void d(long j) {
        this.H = SystemClock.elapsedRealtime();
    }

    public void e(String str) {
        this.f28906b = str;
    }

    public String f() {
        return com.mbridge.msdk.foundation.same.d.a(this.f28917o);
    }

    public void a(List<InetAddress> list) {
        this.f28925w = SystemClock.elapsedRealtime();
        this.f28892I = list;
    }

    public void b(long j) {
        this.f28888D = SystemClock.elapsedRealtime();
    }

    public void b(String str) {
        this.f28917o = str;
    }

    public void a(InetSocketAddress inetSocketAddress, Proxy proxy) {
        this.f28927y = SystemClock.elapsedRealtime();
        this.f28893J = inetSocketAddress;
        this.f28894K = proxy;
        this.f28898O = true;
    }

    public void c(long j) {
        this.f28920r = j;
    }

    public void a(com.mbridge.msdk.thrid.okhttp.o oVar) {
        this.f28895L = oVar;
    }

    public void a(com.mbridge.msdk.thrid.okhttp.u uVar, IOException iOException) {
        this.f28928z = SystemClock.elapsedRealtime();
        this.f28896M = uVar;
        this.f28897N = iOException;
    }

    public void h(long j) {
        this.f28919q = j;
    }

    public void a(com.mbridge.msdk.thrid.okhttp.g gVar) {
        this.f28915m = !this.f28898O;
        if (!this.f28915m || gVar == null) {
            return;
        }
        try {
            this.f28896M = gVar.a();
            com.mbridge.msdk.thrid.okhttp.a0 a0VarC = gVar.c();
            if (a0VarC != null) {
                this.f28893J = a0VarC.d();
                this.f28894K = a0VarC.b();
            }
            this.f28895L = gVar.b();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("NetworkMonitor", "connectionAcquired ", e2);
            }
        }
    }

    public void a(com.mbridge.msdk.thrid.okhttp.w wVar) {
        this.f28886B = SystemClock.elapsedRealtime();
    }

    public void a(com.mbridge.msdk.thrid.okhttp.y yVar) {
        this.f28890F = SystemClock.elapsedRealtime();
        if (yVar != null) {
            try {
                com.mbridge.msdk.thrid.okhttp.p pVarM = yVar.m();
                if (pVarM != null) {
                    String strB = pVarM.b(CommonGatewayClient.HEADER_CONTENT_TYPE);
                    if (TextUtils.isEmpty(strB)) {
                        strB = "";
                    }
                    b(strB);
                }
            } catch (Exception e2) {
                b("unknown");
                if (MBridgeConstans.DEBUG) {
                    p0.b("NetworkMonitor", "responseHeadersEnd ", e2);
                }
            }
        }
    }

    public void a(IOException iOException) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f28922t = jElapsedRealtime;
        this.f28923u = iOException;
        a(iOException, jElapsedRealtime);
    }

    private void a(IOException iOException, long j) {
        if (iOException != null) {
            if (this.f28924v == 0) {
                this.f28924v = j;
            }
            if (this.f28925w == 0) {
                this.f28925w = j;
            }
            if (this.f28927y == 0) {
                this.f28927y = j;
            }
            if (this.f28928z == 0) {
                this.f28928z = j;
            }
            if (this.f28885A == 0) {
                this.f28885A = j;
            }
            if (this.f28886B == 0) {
                this.f28886B = j;
            }
            if (this.f28887C == 0) {
                this.f28887C = j;
            }
            if (this.f28888D == 0) {
                this.f28888D = j;
            }
            if (this.f28889E == 0) {
                this.f28889E = j;
            }
            if (this.f28890F == 0) {
                this.f28890F = j;
            }
            if (this.f28891G == 0) {
                this.f28891G = j;
            }
            if (this.H == 0) {
                this.H = j;
            }
        }
    }

    private static String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str2)) {
            str2 = "IOException";
        }
        sb2.append(String.format(str, str2));
        sb2.append(TextUtils.isEmpty(str3) ? "" : str3.replaceAll("[\\n\\r]", " "));
        return sb2.toString();
    }

    public void a(long j) {
        this.f28909e = UUID.randomUUID().toString();
        this.f28910f = j;
        this.f28916n.addAndGet(1);
        T();
        this.f28900Q = true;
        Q();
    }

    public void a(Exception exc) {
        this.f28899P = exc;
    }

    public void a(int i7) {
        this.f28911g = i7;
        if (this.f28900Q) {
            this.f28900Q = false;
            P();
        }
    }

    private static com.mbridge.msdk.tracker.e a(JSONObject jSONObject, String str) {
        com.mbridge.msdk.tracker.e eVar = new com.mbridge.msdk.tracker.e(str);
        eVar.a(0);
        eVar.b(0);
        eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
        eVar.a(jSONObject);
        return eVar;
    }
}
