package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class t2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23288f;

    public t2() {
        a();
    }

    public t2 a() {
        this.f23283a = "";
        this.f23284b = "";
        this.f23285c = 0;
        this.f23286d = "";
        this.f23287e = "";
        this.f23288f = "";
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ != 0) {
                if (iJ == 10) {
                    this.f23283a = c3134a.i();
                } else if (iJ == 18) {
                    this.f23284b = c3134a.i();
                } else if (iJ == 24) {
                    int iG = c3134a.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f23285c = iG;
                            break;
                    }
                } else if (iJ == 34) {
                    this.f23286d = c3134a.i();
                } else if (iJ == 42) {
                    this.f23287e = c3134a.i();
                } else if (iJ == 50) {
                    this.f23288f = c3134a.i();
                } else if (!c3134a.f(iJ)) {
                }
            }
        }
        return this;
    }
}
