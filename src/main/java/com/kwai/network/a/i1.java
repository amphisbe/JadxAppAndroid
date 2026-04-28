package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22327c;

    public i1() {
        a();
    }

    public i1 a() {
        this.f22325a = 0;
        this.f22326b = 0;
        this.f22327c = 0;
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
                this.f22325a = c3134a.g();
            } else if (iJ == 16) {
                this.f22326b = c3134a.g();
            } else if (iJ == 24) {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2) {
                    this.f22327c = iG;
                }
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
