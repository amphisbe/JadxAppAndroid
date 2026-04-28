package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class i3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a3 f22333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a3 f22334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a3 f22335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a3 f22336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a3 f22337e;

    public i3() {
        a();
    }

    public i3 a() {
        this.f22333a = null;
        this.f22334b = null;
        this.f22335c = null;
        this.f22336d = null;
        this.f22337e = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        a3 a3Var;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.f22333a == null) {
                    this.f22333a = new a3();
                }
                a3Var = this.f22333a;
            } else if (iJ == 18) {
                if (this.f22334b == null) {
                    this.f22334b = new a3();
                }
                a3Var = this.f22334b;
            } else if (iJ == 26) {
                if (this.f22335c == null) {
                    this.f22335c = new a3();
                }
                a3Var = this.f22335c;
            } else if (iJ == 34) {
                if (this.f22336d == null) {
                    this.f22336d = new a3();
                }
                a3Var = this.f22336d;
            } else if (iJ == 42) {
                if (this.f22337e == null) {
                    this.f22337e = new a3();
                }
                a3Var = this.f22337e;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(a3Var);
        }
        return this;
    }
}
