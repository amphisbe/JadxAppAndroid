package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class u2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23360a;

    public u2() {
        a();
    }

    public u2 a() {
        this.f23360a = 0;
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
                this.f23360a = c3134a.g();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
