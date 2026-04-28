package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22673a;

    public m0() {
        a();
    }

    public m0 a() {
        this.f22673a = "";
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
                this.f22673a = c3134a.i();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
