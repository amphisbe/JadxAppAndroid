package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class s2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a3 f23228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a3 f23229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a3 f23230c;

    public s2() {
        a();
    }

    public s2 a() {
        this.f23228a = null;
        this.f23229b = null;
        this.f23230c = null;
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
                if (this.f23228a == null) {
                    this.f23228a = new a3();
                }
                a3Var = this.f23228a;
            } else if (iJ == 18) {
                if (this.f23229b == null) {
                    this.f23229b = new a3();
                }
                a3Var = this.f23229b;
            } else if (iJ == 26) {
                if (this.f23230c == null) {
                    this.f23230c = new a3();
                }
                a3Var = this.f23230c;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(a3Var);
        }
        return this;
    }
}
