package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z2 f22773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z2 f22774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z2 f22775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f22776f;

    public n0() {
        a();
    }

    public n0 a() {
        this.f22771a = 0;
        this.f22772b = 0;
        this.f22773c = null;
        this.f22774d = null;
        this.f22775e = null;
        this.f22776f = 0L;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        z2 z2Var;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.f22771a = c3134a.g();
            } else if (iJ != 16) {
                if (iJ == 26) {
                    if (this.f22773c == null) {
                        this.f22773c = new z2();
                    }
                    z2Var = this.f22773c;
                } else if (iJ == 34) {
                    if (this.f22774d == null) {
                        this.f22774d = new z2();
                    }
                    z2Var = this.f22774d;
                } else if (iJ == 42) {
                    if (this.f22775e == null) {
                        this.f22775e = new z2();
                    }
                    z2Var = this.f22775e;
                } else if (iJ == 48) {
                    this.f22776f = c3134a.h();
                } else if (!c3134a.f(iJ)) {
                    break;
                }
                c3134a.a(z2Var);
            } else {
                this.f22772b = c3134a.g();
            }
        }
        return this;
    }
}
