package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g2 f22406b;

    public j1() {
        a();
    }

    public j1 a() {
        this.f22405a = 0;
        this.f22406b = null;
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
                c3134a.g();
            } else if (iJ == 16) {
                this.f22405a = c3134a.g();
            } else if (iJ == 26) {
                if (this.f22406b == null) {
                    this.f22406b = new g2();
                }
                c3134a.a(this.f22406b);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
