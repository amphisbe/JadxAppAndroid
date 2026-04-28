package Pb;

import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class X implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f6528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f6529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f6532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f6533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0 f6534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X f6535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final X f6536i;
    public final X j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f6537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Tb.e f6538m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0600h f6539n;

    public X(Q request, O protocol, String message, int i7, B b8, D headers, b0 b0Var, X x3, X x7, X x10, long j, long j9, Tb.e eVar) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f6528a = request;
        this.f6529b = protocol;
        this.f6530c = message;
        this.f6531d = i7;
        this.f6532e = b8;
        this.f6533f = headers;
        this.f6534g = b0Var;
        this.f6535h = x3;
        this.f6536i = x7;
        this.j = x10;
        this.k = j;
        this.f6537l = j9;
        this.f6538m = eVar;
    }

    public static String f(X x3, String name) {
        x3.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        String strB = x3.f6533f.b(name);
        if (strB == null) {
            return null;
        }
        return strB;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b0 b0Var = this.f6534g;
        if (b0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        b0Var.close();
    }

    public final C0600h d() {
        C0600h c0600h = this.f6539n;
        if (c0600h != null) {
            return c0600h;
        }
        C0600h c0600h2 = C0600h.f6588n;
        C0600h c0600hQ = C8.a.q(this.f6533f);
        this.f6539n = c0600hQ;
        return c0600hQ;
    }

    public final String e(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f(this, name);
    }

    public final boolean h() {
        int i7 = this.f6531d;
        return 200 <= i7 && i7 < 300;
    }

    public final W k() {
        Intrinsics.checkNotNullParameter(this, "response");
        W w9 = new W();
        w9.f6517a = this.f6528a;
        w9.f6518b = this.f6529b;
        w9.f6519c = this.f6531d;
        w9.f6520d = this.f6530c;
        w9.f6521e = this.f6532e;
        w9.f6522f = this.f6533f.h();
        w9.f6523g = this.f6534g;
        w9.f6524h = this.f6535h;
        w9.f6525i = this.f6536i;
        w9.j = this.j;
        w9.k = this.k;
        w9.f6526l = this.f6537l;
        w9.f6527m = this.f6538m;
        return w9;
    }

    public final String toString() {
        return "Response{protocol=" + this.f6529b + ", code=" + this.f6531d + ", message=" + this.f6530c + ", url=" + this.f6528a.f6504a + '}';
    }
}
