package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.p;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q f28682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f28683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final p f28684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final x f28685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map<Class<?>, Object> f28686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile c f28687f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q f28688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f28689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p.a f28690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        x f28691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Map<Class<?>, Object> f28692e;

        public a() {
            this.f28692e = Collections.emptyMap();
            this.f28689b = "GET";
            this.f28690c = new p.a();
        }

        public a a(q qVar) {
            if (qVar == null) {
                throw new NullPointerException("url == null");
            }
            this.f28688a = qVar;
            return this;
        }

        public a b(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            return a(q.b(str));
        }

        public a c() {
            return a("GET", (x) null);
        }

        public a d() {
            return a("HEAD", (x) null);
        }

        public a c(x xVar) {
            return a("POST", xVar);
        }

        public a d(x xVar) {
            return a("PUT", xVar);
        }

        public a a(String str, String str2) {
            this.f28690c.a(str, str2);
            return this;
        }

        public a a(String str) {
            this.f28690c.b(str);
            return this;
        }

        public a(w wVar) {
            this.f28692e = Collections.emptyMap();
            this.f28688a = wVar.f28682a;
            this.f28689b = wVar.f28683b;
            this.f28691d = wVar.f28685d;
            this.f28692e = wVar.f28686e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(wVar.f28686e);
            this.f28690c = wVar.f28684c.a();
        }

        public a a(p pVar) {
            this.f28690c = pVar.a();
            return this;
        }

        public a a(c cVar) {
            String string = cVar.toString();
            return string.isEmpty() ? a("Cache-Control") : b("Cache-Control", string);
        }

        public a b(String str, String str2) {
            this.f28690c.c(str, str2);
            return this;
        }

        public a b() {
            return a(com.mbridge.msdk.thrid.okhttp.internal.c.f28232d);
        }

        public a a(x xVar) {
            return a("DELETE", xVar);
        }

        public a b(x xVar) {
            return a("PATCH", xVar);
        }

        public a a(String str, x xVar) {
            if (str != null) {
                if (str.length() != 0) {
                    if (xVar != null && !com.mbridge.msdk.thrid.okhttp.internal.http.f.a(str)) {
                        throw new IllegalArgumentException(AbstractC4549a.g("method ", str, " must not have a request body."));
                    }
                    if (xVar == null && com.mbridge.msdk.thrid.okhttp.internal.http.f.d(str)) {
                        throw new IllegalArgumentException(AbstractC4549a.g("method ", str, " must have a request body."));
                    }
                    this.f28689b = str;
                    this.f28691d = xVar;
                    return this;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }

        public w a() {
            if (this.f28688a != null) {
                return new w(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    public w(a aVar) {
        this.f28682a = aVar.f28688a;
        this.f28683b = aVar.f28689b;
        this.f28684c = aVar.f28690c.a();
        this.f28685d = aVar.f28691d;
        this.f28686e = com.mbridge.msdk.thrid.okhttp.internal.c.a(aVar.f28692e);
    }

    public String a(String str) {
        return this.f28684c.b(str);
    }

    public c b() {
        c cVar = this.f28687f;
        if (cVar != null) {
            return cVar;
        }
        c cVarA = c.a(this.f28684c);
        this.f28687f = cVarA;
        return cVarA;
    }

    public p c() {
        return this.f28684c;
    }

    public boolean d() {
        return this.f28682a.h();
    }

    public String e() {
        return this.f28683b;
    }

    public a f() {
        return new a(this);
    }

    public q g() {
        return this.f28682a;
    }

    public String toString() {
        return "Request{method=" + this.f28683b + ", url=" + this.f28682a + ", tags=" + this.f28686e + '}';
    }

    public x a() {
        return this.f28685d;
    }
}
