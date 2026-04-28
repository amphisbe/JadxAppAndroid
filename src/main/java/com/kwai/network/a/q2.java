package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 extends AbstractC3138e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile q2[] f23058b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f3 f23059a;

    public q2() {
        a();
    }

    public static q2[] b() {
        if (f23058b == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f23058b == null) {
                        f23058b = new q2[0];
                    }
                } finally {
                }
            }
        }
        return f23058b;
    }

    public q2 a() {
        this.f23059a = null;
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
                if (this.f23059a == null) {
                    this.f23059a = new f3();
                }
                c3134a.a(this.f23059a);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
