package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h2 f21709a;

    public a2() {
        a();
    }

    public a2 a() {
        this.f21709a = null;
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
                if (this.f21709a == null) {
                    this.f21709a = new h2();
                }
                c3134a.a(this.f21709a);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
