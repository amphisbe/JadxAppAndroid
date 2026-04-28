package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends AbstractC3138e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile u0[] f23356c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23358b;

    public u0() {
        a();
    }

    public static u0[] b() {
        if (f23356c == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f23356c == null) {
                        f23356c = new u0[0];
                    }
                } finally {
                }
            }
        }
        return f23356c;
    }

    public u0 a() {
        this.f23357a = "";
        this.f23358b = "";
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                this.f23357a = c3134a.i();
            } else if (iJ == 18) {
                this.f23358b = c3134a.i();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
