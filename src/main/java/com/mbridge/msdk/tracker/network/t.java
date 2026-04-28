package com.mbridge.msdk.tracker.network;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.b;
import com.mbridge.msdk.tracker.network.v;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t<T> implements Comparable<t<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f28935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile p f28937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f28938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f28939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f28940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f28941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f28942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f28943i;
    private final int j;
    private final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private v.a f28944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Integer f28945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u f28946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f28947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f28948p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f28949q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f28950r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f28951s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f28952t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.a f28953u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f28954v;

    public enum a {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public t(int i7, String str) {
        this(i7, str, 0);
    }

    private static int b(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    public final boolean A() {
        return this.f28951s;
    }

    public final boolean B() {
        return this.f28950r;
    }

    public abstract v<T> a(q qVar);

    public abstract void a(T t10);

    public void a(String str) {
    }

    public b0 c(b0 b0Var) {
        return b0Var;
    }

    public b.a d() {
        return this.f28953u;
    }

    public String e() {
        if (!TextUtils.isEmpty(this.f28936b)) {
            return this.f28936b;
        }
        if (this.f28935a == null) {
            this.f28935a = new com.mbridge.msdk.tracker.network.toolbox.e();
        }
        String strA = this.f28935a.a(this);
        this.f28936b = strA;
        return strA;
    }

    public Map<String, String> f() {
        return Collections.emptyMap();
    }

    public int g() {
        return this.f28940f;
    }

    public p h() {
        return this.f28937c;
    }

    public Map<String, String> i() {
        return null;
    }

    public String j() {
        return "UTF-8";
    }

    public int k() {
        return this.f28942h;
    }

    public a l() {
        return a.NORMAL;
    }

    public long m() {
        return this.f28954v;
    }

    public long n() {
        return SystemClock.elapsedRealtime() - this.f28938d;
    }

    public x o() {
        return this.f28952t;
    }

    public String p() {
        return this.f28943i;
    }

    public final int q() {
        x xVarO = o();
        if (xVarO == null) {
            return 30000;
        }
        return xVarO.b();
    }

    public final long r() {
        x xVarO = o();
        if (xVarO == null) {
            return 30000L;
        }
        long jA = xVarO.a();
        if (jA < 0) {
            return 30000L;
        }
        return jA;
    }

    public int s() {
        return this.j;
    }

    public String t() {
        return this.f28941g;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(s());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(v() ? "[X] " : "[ ] ");
        sb2.append(t());
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(l());
        sb2.append(" ");
        sb2.append(this.f28945m);
        return sb2.toString();
    }

    public boolean u() {
        boolean z3;
        synchronized (this.k) {
            z3 = this.f28949q;
        }
        return z3;
    }

    public boolean v() {
        boolean z3;
        synchronized (this.k) {
            z3 = this.f28948p;
        }
        return z3;
    }

    public void w() {
        synchronized (this.k) {
            this.f28949q = true;
        }
    }

    public void x() {
        synchronized (this.k) {
        }
    }

    public boolean y() {
        return true;
    }

    public final boolean z() {
        return this.f28947o;
    }

    public t(int i7, String str, int i9) {
        this(i7, str, i9, "un_known");
    }

    public boolean a() {
        return false;
    }

    public void c(String str) {
        u uVar = this.f28946n;
        if (uVar != null) {
            uVar.c(this);
        }
    }

    public String d(String str) {
        if (this.f28939e != null && !TextUtils.isEmpty(str)) {
            try {
                return this.f28939e.get(str);
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public t(int i7, String str, int i9, String str2) {
        this.k = new Object();
        this.f28947o = false;
        this.f28948p = false;
        this.f28949q = false;
        this.f28950r = false;
        this.f28951s = false;
        this.f28953u = null;
        this.f28954v = 0L;
        this.f28940f = i7;
        this.f28941g = str;
        this.f28942h = i9;
        this.f28943i = str2;
        a((x) new e());
        this.j = b(str);
        this.f28938d = SystemClock.elapsedRealtime();
    }

    public void a(v.a aVar) {
        this.f28944l = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t<?> a(x xVar) {
        this.f28952t = xVar;
        return this;
    }

    public String c() {
        return "application/x-www-form-urlencoded; charset=" + j();
    }

    public void a(int i7) {
        u uVar = this.f28946n;
        if (uVar != null) {
            uVar.a(this, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> b(int i7) {
        this.f28945m = Integer.valueOf(i7);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> c(boolean z3) {
        this.f28950r = z3;
        return this;
    }

    public byte[] b() {
        Map<String, String> mapI = i();
        if (mapI != null && mapI.size() > 0) {
            byte[] bArrA = a(mapI, j());
            this.f28954v = bArrA.length;
            return bArrA;
        }
        this.f28954v = 0L;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t<?> a(u uVar) {
        this.f28946n = uVar;
        return this;
    }

    private byte[] a(Map<String, String> map, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            int i7 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                i7++;
                if (entry.getKey() != null) {
                    sb2.append(URLEncoder.encode(entry.getKey(), str));
                    sb2.append('=');
                    sb2.append(URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), str));
                    if (i7 <= map.size() - 1) {
                        sb2.append('&');
                    }
                }
            }
            return sb2.toString().getBytes(str);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(Z1.a.l("Encoding not supported: ", str), e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> b(boolean z3) {
        this.f28951s = z3;
        return this;
    }

    public void b(b0 b0Var) {
        v.a aVar;
        synchronized (this.k) {
            aVar = this.f28944l;
        }
        if (aVar != null) {
            aVar.a(b0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> a(boolean z3) {
        this.f28947o = z3;
        return this;
    }

    public void a(v<?> vVar) {
        synchronized (this.k) {
        }
    }

    public void a(p pVar) {
        this.f28937c = pVar;
    }

    public void a(String str, String str2) {
        if (this.f28939e == null) {
            this.f28939e = new HashMap();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            this.f28939e.put(str, str2);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(t<T> tVar) {
        a aVarL = l();
        a aVarL2 = tVar.l();
        return aVarL == aVarL2 ? this.f28945m.intValue() - tVar.f28945m.intValue() : aVarL2.ordinal() - aVarL.ordinal();
    }
}
