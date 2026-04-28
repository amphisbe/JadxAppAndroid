package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class h2 extends AbstractC3138e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile h2[] f22229c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i2 f22231b;

    public h2() {
        a();
    }

    public static h2[] b() {
        if (f22229c == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f22229c == null) {
                        f22229c = new h2[0];
                    }
                } finally {
                }
            }
        }
        return f22229c;
    }

    public h2 a() {
        this.f22230a = 0;
        this.f22231b = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.f22230a = c3134a.g();
            } else if (iJ == 18) {
                c3134a.i();
            } else if (iJ == 26) {
                if (this.f22231b == null) {
                    this.f22231b = new i2();
                }
                c3134a.a(this.f22231b);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
