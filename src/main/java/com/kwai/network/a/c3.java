package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class c3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j2 f21856a;

    public c3() {
        a();
    }

    public c3 a() {
        this.f21856a = null;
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
                if (this.f21856a == null) {
                    this.f21856a = new j2();
                }
                c3134a.a(this.f21856a);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
