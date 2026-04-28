package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 extends AbstractC3138e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b1[] f21759c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i1 f21760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l0 f21761b;

    public b1() {
        a();
    }

    public static b1[] b() {
        if (f21759c == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f21759c == null) {
                        f21759c = new b1[0];
                    }
                } finally {
                }
            }
        }
        return f21759c;
    }

    public b1 a() {
        this.f21760a = null;
        this.f21761b = null;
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
                if (this.f21760a == null) {
                    this.f21760a = new i1();
                }
                abstractC3138e = this.f21760a;
            } else if (iJ == 18) {
                if (this.f21761b == null) {
                    this.f21761b = new l0();
                }
                abstractC3138e = this.f21761b;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(abstractC3138e);
        }
        return this;
    }
}
