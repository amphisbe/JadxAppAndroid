package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 extends AbstractC3138e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile n1[] f22777f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22782e;

    public n1() {
        a();
    }

    public static n1[] b() {
        if (f22777f == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f22777f == null) {
                        f22777f = new n1[0];
                    }
                } finally {
                }
            }
        }
        return f22777f;
    }

    public n1 a() {
        this.f22778a = 0;
        this.f22779b = 0;
        this.f22780c = 0.0f;
        this.f22781d = 0;
        this.f22782e = 0;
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
                this.f22778a = c3134a.g();
            } else if (iJ == 16) {
                this.f22779b = c3134a.g();
            } else if (iJ == 29) {
                this.f22780c = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 32) {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.f22781d = iG;
                }
            } else if (iJ == 40) {
                int iG2 = c3134a.g();
                if (iG2 == 0 || iG2 == 1 || iG2 == 2 || iG2 == 3 || iG2 == 4) {
                    this.f22782e = iG2;
                }
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
