package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class o2 extends AbstractC3138e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile o2[] f22887d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f22889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22890c;

    public o2() {
        a();
    }

    public static o2[] b() {
        if (f22887d == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f22887d == null) {
                        f22887d = new o2[0];
                    }
                } finally {
                }
            }
        }
        return f22887d;
    }

    public o2 a() {
        this.f22888a = 0;
        this.f22889b = 0.0f;
        this.f22890c = 0;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = c3134a.g();
                    if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                        this.f22888a = iG;
                    }
                } else if (iJ == 21) {
                    this.f22889b = Float.intBitsToFloat(c3134a.e());
                } else if (iJ == 24) {
                    int iG2 = c3134a.g();
                    switch (iG2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f22890c = iG2;
                            break;
                    }
                } else if (!c3134a.f(iJ)) {
                }
            }
        }
        return this;
    }
}
