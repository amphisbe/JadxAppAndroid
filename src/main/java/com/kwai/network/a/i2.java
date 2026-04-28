package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f22331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22332e;

    public i2() {
        a();
    }

    public i2 a() {
        this.f22328a = 0;
        this.f22329b = false;
        this.f22330c = 0L;
        this.f22331d = 0.0d;
        this.f22332e = "";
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
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.f22328a = iG;
                }
            } else if (iJ == 16) {
                this.f22329b = c3134a.c();
            } else if (iJ == 24) {
                this.f22330c = c3134a.h();
            } else if (iJ == 33) {
                this.f22331d = Double.longBitsToDouble(c3134a.f());
            } else if (iJ == 42) {
                this.f22332e = c3134a.i();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
