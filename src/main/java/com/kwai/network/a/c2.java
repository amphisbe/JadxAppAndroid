package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21855b;

    public c2() {
        a();
    }

    public c2 a() {
        this.f21854a = 0;
        this.f21855b = 0;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = c3134a.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f21854a = iG;
                            break;
                    }
                } else if (iJ == 16) {
                    this.f21855b = c3134a.g();
                } else if (!c3134a.f(iJ)) {
                }
            }
        }
        return this;
    }
}
