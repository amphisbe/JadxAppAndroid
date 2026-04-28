package Pb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q f6517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O f6518b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B f6521e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b0 f6523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X f6524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public X f6525i;
    public X j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Tb.e f6527m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6519c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C f6522f = new C(0);

    public static void b(X x3, String str) {
        if (x3 != null) {
            if (x3.f6534g != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (x3.f6535h != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (x3.f6536i != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (x3.j != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final X a() {
        int i7 = this.f6519c;
        if (i7 < 0) {
            throw new IllegalStateException(("code < 0: " + this.f6519c).toString());
        }
        Q q10 = this.f6517a;
        if (q10 == null) {
            throw new IllegalStateException("request == null");
        }
        O o9 = this.f6518b;
        if (o9 == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.f6520d;
        if (str != null) {
            return new X(q10, o9, str, i7, this.f6521e, this.f6522f.e(), this.f6523g, this.f6524h, this.f6525i, this.j, this.k, this.f6526l, this.f6527m);
        }
        throw new IllegalStateException("message == null");
    }

    public final void c(D headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f6522f = headers.h();
    }
}
