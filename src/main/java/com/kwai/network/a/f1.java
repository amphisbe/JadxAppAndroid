package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 extends AbstractC3138e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile f1[] f22046d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f22047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h2 f22049c;

    public f1() {
        a();
    }

    public static f1[] b() {
        if (f22046d == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f22046d == null) {
                        f22046d = new f1[0];
                    }
                } finally {
                }
            }
        }
        return f22046d;
    }

    public f1 a() {
        this.f22047a = null;
        this.f22048b = 0;
        this.f22049c = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ != 0) {
                if (iJ == 10) {
                    if (this.f22047a == null) {
                        this.f22047a = new u0();
                    }
                    c3134a.a(this.f22047a);
                } else if (iJ == 16) {
                    int iG = c3134a.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f22048b = iG;
                            break;
                    }
                } else if (iJ == 26) {
                    if (this.f22049c == null) {
                        this.f22049c = new h2();
                    }
                    c3134a.a(this.f22049c);
                } else if (!c3134a.f(iJ)) {
                }
            }
        }
        return this;
    }
}
