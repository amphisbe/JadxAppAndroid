package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k0 f21976b;

    public e1() {
        a();
    }

    public e1 a() {
        this.f21975a = 0;
        this.f21976b = null;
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
                this.f21975a = c3134a.g();
            } else if (iJ == 16) {
                c3134a.g();
            } else if (iJ == 26) {
                if (this.f21976b == null) {
                    this.f21976b = new k0();
                }
                c3134a.a(this.f21976b);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
