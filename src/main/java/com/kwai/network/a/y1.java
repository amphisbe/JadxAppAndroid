package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 extends AbstractC3138e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile y1[] f23723g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r1 f23724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d1 f23725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c1 f23726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v0 f23727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d2 f23728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y0 f23729f;

    public y1() {
        a();
    }

    public static y1[] b() {
        if (f23723g == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f23723g == null) {
                        f23723g = new y1[0];
                    }
                } finally {
                }
            }
        }
        return f23723g;
    }

    public y1 a() {
        this.f23724a = null;
        this.f23725b = null;
        this.f23726c = null;
        this.f23727d = null;
        this.f23728e = null;
        this.f23729f = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        AbstractC3138e abstractC3138e;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.f23724a == null) {
                    this.f23724a = new r1();
                }
                abstractC3138e = this.f23724a;
            } else if (iJ == 18) {
                if (this.f23725b == null) {
                    this.f23725b = new d1();
                }
                abstractC3138e = this.f23725b;
            } else if (iJ == 26) {
                if (this.f23726c == null) {
                    this.f23726c = new c1();
                }
                abstractC3138e = this.f23726c;
            } else if (iJ == 34) {
                if (this.f23727d == null) {
                    this.f23727d = new v0();
                }
                abstractC3138e = this.f23727d;
            } else if (iJ == 42) {
                if (this.f23728e == null) {
                    this.f23728e = new d2();
                }
                abstractC3138e = this.f23728e;
            } else if (iJ == 50) {
                if (this.f23729f == null) {
                    this.f23729f = new y0();
                }
                abstractC3138e = this.f23729f;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(abstractC3138e);
        }
        return this;
    }
}
