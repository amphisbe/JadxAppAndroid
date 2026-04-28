package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 extends AbstractC3138e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile v1[] f23445i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e2 f23446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q1 f23447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w1 f23448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e1 f23449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o1 f23450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h1 f23451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j1 f23452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n0 f23453h;

    public v1() {
        a();
    }

    public static v1[] b() {
        if (f23445i == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f23445i == null) {
                        f23445i = new v1[0];
                    }
                } finally {
                }
            }
        }
        return f23445i;
    }

    public v1 a() {
        this.f23446a = null;
        this.f23447b = null;
        this.f23448c = null;
        this.f23449d = null;
        this.f23450e = null;
        this.f23451f = null;
        this.f23452g = null;
        this.f23453h = null;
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
                if (this.f23446a == null) {
                    this.f23446a = new e2();
                }
                abstractC3138e = this.f23446a;
            } else if (iJ == 18) {
                if (this.f23447b == null) {
                    this.f23447b = new q1();
                }
                abstractC3138e = this.f23447b;
            } else if (iJ == 26) {
                if (this.f23448c == null) {
                    this.f23448c = new w1();
                }
                abstractC3138e = this.f23448c;
            } else if (iJ == 34) {
                if (this.f23449d == null) {
                    this.f23449d = new e1();
                }
                abstractC3138e = this.f23449d;
            } else if (iJ == 42) {
                if (this.f23450e == null) {
                    this.f23450e = new o1();
                }
                abstractC3138e = this.f23450e;
            } else if (iJ == 50) {
                if (this.f23451f == null) {
                    this.f23451f = new h1();
                }
                abstractC3138e = this.f23451f;
            } else if (iJ == 58) {
                if (this.f23452g == null) {
                    this.f23452g = new j1();
                }
                abstractC3138e = this.f23452g;
            } else if (iJ == 66) {
                if (this.f23453h == null) {
                    this.f23453h = new n0();
                }
                abstractC3138e = this.f23453h;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(abstractC3138e);
        }
        return this;
    }
}
