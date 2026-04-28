package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 extends AbstractC3138e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile m1[] f22674e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k1 f22676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l1 f22678d;

    public m1() {
        a();
    }

    public static m1[] b() {
        if (f22674e == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f22674e == null) {
                        f22674e = new m1[0];
                    }
                } finally {
                }
            }
        }
        return f22674e;
    }

    public m1 a() {
        this.f22675a = 0;
        this.f22676b = null;
        this.f22677c = "";
        this.f22678d = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        AbstractC3138e abstractC3138e;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ != 8) {
                if (iJ == 18) {
                    if (this.f22676b == null) {
                        this.f22676b = new k1();
                    }
                    abstractC3138e = this.f22676b;
                } else if (iJ == 26) {
                    this.f22677c = c3134a.i();
                } else if (iJ == 34) {
                    if (this.f22678d == null) {
                        this.f22678d = new l1();
                    }
                    abstractC3138e = this.f22678d;
                } else if (!c3134a.f(iJ)) {
                    break;
                }
                c3134a.a(abstractC3138e);
            } else {
                this.f22675a = c3134a.g();
            }
        }
        return this;
    }
}
