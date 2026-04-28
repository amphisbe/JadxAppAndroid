package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22111b;

    public g1() {
        a();
    }

    public g1 a() {
        this.f22110a = 0;
        this.f22111b = 0;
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
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.f22110a = iG;
                }
            } else if (iJ == 16) {
                this.f22111b = c3134a.g();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
