package Pb;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f6504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f6506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f6507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f6508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0600h f6509f;

    public Q(F url, String method, D headers, V v10, Map tags) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f6504a = url;
        this.f6505b = method;
        this.f6506c = headers;
        this.f6507d = v10;
        this.f6508e = tags;
    }

    public final C0600h a() {
        C0600h c0600h = this.f6509f;
        if (c0600h != null) {
            return c0600h;
        }
        C0600h c0600h2 = C0600h.f6588n;
        C0600h c0600hQ = C8.a.q(this.f6506c);
        this.f6509f = c0600hQ;
        return c0600hQ;
    }

    public final String b(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f6506c.b(name);
    }

    public final P c() {
        Intrinsics.checkNotNullParameter(this, "request");
        P p7 = new P();
        p7.f6503e = new LinkedHashMap();
        p7.f6499a = this.f6504a;
        p7.f6500b = this.f6505b;
        p7.f6502d = this.f6507d;
        Map map = this.f6508e;
        p7.f6503e = map.isEmpty() ? new LinkedHashMap() : K9.F.K(map);
        p7.f6501c = this.f6506c.h();
        return p7;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f6505b);
        sb2.append(", url=");
        sb2.append(this.f6504a);
        D d9 = this.f6506c;
        if (d9.size() != 0) {
            sb2.append(", headers=[");
            int i7 = 0;
            for (Object obj : d9) {
                int i9 = i7 + 1;
                if (i7 < 0) {
                    K9.p.j0();
                    throw null;
                }
                J9.j jVar = (J9.j) obj;
                String str = (String) jVar.f4471a;
                String str2 = (String) jVar.f4472b;
                if (i7 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i7 = i9;
            }
            sb2.append(']');
        }
        Map map = this.f6508e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
