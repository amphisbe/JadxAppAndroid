package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class x2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a3 f23664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a3 f23665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a3 f23666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a3 f23667d;

    public x2() {
        a();
    }

    public x2 a() {
        this.f23664a = null;
        this.f23665b = null;
        this.f23666c = null;
        this.f23667d = null;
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
                if (this.f23664a == null) {
                    this.f23664a = new a3();
                }
                a3Var = this.f23664a;
            } else if (iJ == 18) {
                if (this.f23665b == null) {
                    this.f23665b = new a3();
                }
                a3Var = this.f23665b;
            } else if (iJ == 26) {
                if (this.f23666c == null) {
                    this.f23666c = new a3();
                }
                a3Var = this.f23666c;
            } else if (iJ == 34) {
                if (this.f23667d == null) {
                    this.f23667d = new a3();
                }
                a3Var = this.f23667d;
            } else if (!c3134a.f(iJ)) {
                break;
            }
            c3134a.a(a3Var);
        }
        return this;
    }
}
