package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22886c;

    public o1() {
        a();
    }

    public o1 a() {
        this.f22884a = 0;
        this.f22885b = 0;
        this.f22886c = 0L;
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
                this.f22884a = c3134a.g();
            } else if (iJ == 16) {
                this.f22885b = c3134a.g();
            } else if (iJ == 24) {
                this.f22886c = c3134a.h();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
