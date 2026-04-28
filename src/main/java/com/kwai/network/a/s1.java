package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u2 f23227a;

    public s1() {
        a();
    }

    public s1 a() {
        this.f23227a = null;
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
                c3134a.i();
            } else if (iJ == 16) {
                c3134a.g();
            } else if (iJ == 26) {
                if (this.f23227a == null) {
                    this.f23227a = new u2();
                }
                c3134a.a(this.f23227a);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
