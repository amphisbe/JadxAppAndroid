package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23159b;

    public r0() {
        a();
    }

    public r0 a() {
        this.f23158a = 0;
        this.f23159b = false;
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
                this.f23158a = c3134a.g();
            } else if (iJ == 16) {
                this.f23159b = c3134a.c();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
