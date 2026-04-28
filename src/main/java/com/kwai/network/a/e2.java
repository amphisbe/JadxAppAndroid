package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21981e;

    public e2() {
        a();
    }

    public e2 a() {
        this.f21977a = 0;
        this.f21978b = 0L;
        this.f21979c = 0.0f;
        this.f21980d = 0.0f;
        this.f21981e = false;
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
                this.f21977a = c3134a.g();
            } else if (iJ == 16) {
                this.f21978b = c3134a.h();
            } else if (iJ == 29) {
                this.f21979c = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 37) {
                this.f21980d = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 40) {
                this.f21981e = c3134a.c();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
