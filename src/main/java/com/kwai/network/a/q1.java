package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23057c;

    public q1() {
        a();
    }

    public q1 a() {
        this.f23055a = 0;
        this.f23056b = 0L;
        this.f23057c = 0;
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
                this.f23055a = c3134a.g();
            } else if (iJ == 16) {
                this.f23056b = c3134a.h();
            } else if (iJ == 24) {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2) {
                    this.f23057c = iG;
                }
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
