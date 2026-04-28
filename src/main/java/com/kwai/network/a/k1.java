package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y2 f22474a;

    public k1() {
        a();
    }

    public k1 a() {
        this.f22474a = null;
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
                if (this.f22474a == null) {
                    this.f22474a = new y2();
                }
                c3134a.a(this.f22474a);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
