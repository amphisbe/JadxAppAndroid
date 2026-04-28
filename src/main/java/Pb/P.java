package Pb;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f6499a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f6502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedHashMap f6503e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6500b = "GET";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C f6501c = new C(0);

    public final void a(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f6501c.a(name, value);
    }

    public final Q b() {
        Map mapUnmodifiableMap;
        F f5 = this.f6499a;
        if (f5 == null) {
            throw new IllegalStateException("url == null");
        }
        String str = this.f6500b;
        D dE = this.f6501c.e();
        V v10 = this.f6502d;
        LinkedHashMap linkedHashMap = this.f6503e;
        byte[] bArr = Qb.c.f6778a;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            K9.F.x();
            mapUnmodifiableMap = K9.x.f4883a;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new Q(f5, str, dE, v10, mapUnmodifiableMap);
    }

    public final void c(C0600h cacheControl) {
        Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
        String string = cacheControl.toString();
        if (string.length() == 0) {
            h("Cache-Control");
        } else {
            d("Cache-Control", string);
        }
    }

    public final void d(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        C c5 = this.f6501c;
        c5.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        M4.l.c(name);
        M4.l.d(value, name);
        c5.h(name);
        c5.c(name, value);
    }

    public final void e(D headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f6501c = headers.h();
    }

    public final void f(String method, V v10) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (method.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (v10 == null) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (Intrinsics.areEqual(method, "POST") || Intrinsics.areEqual(method, "PUT") || Intrinsics.areEqual(method, "PATCH") || Intrinsics.areEqual(method, "PROPPATCH") || Intrinsics.areEqual(method, "REPORT")) {
                throw new IllegalArgumentException(AbstractC4549a.g("method ", method, " must have a request body.").toString());
            }
        } else if (!J4.i.v(method)) {
            throw new IllegalArgumentException(AbstractC4549a.g("method ", method, " must not have a request body.").toString());
        }
        this.f6500b = method;
        this.f6502d = v10;
    }

    public final void g(V body) {
        Intrinsics.checkNotNullParameter(body, "body");
        f("POST", body);
    }

    public final void h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f6501c.h(name);
    }

    public final void i(Class type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (obj == null) {
            this.f6503e.remove(type);
            return;
        }
        if (this.f6503e.isEmpty()) {
            this.f6503e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = this.f6503e;
        Object objCast = type.cast(obj);
        Intrinsics.checkNotNull(objCast);
        linkedHashMap.put(type, objCast);
    }

    public final void j(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (mb.u.g0(url, "ws:", true)) {
            StringBuilder sb2 = new StringBuilder("http:");
            String strSubstring = url.substring(3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb2.append(strSubstring);
            url = sb2.toString();
        } else if (mb.u.g0(url, "wss:", true)) {
            StringBuilder sb3 = new StringBuilder("https:");
            String strSubstring2 = url.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb3.append(strSubstring2);
            url = sb3.toString();
        }
        Intrinsics.checkNotNullParameter(url, "<this>");
        E e2 = new E();
        e2.d(url, null);
        F url2 = e2.a();
        Intrinsics.checkNotNullParameter(url2, "url");
        this.f6499a = url2;
    }
}
