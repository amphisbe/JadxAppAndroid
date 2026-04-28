package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class d3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f21904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f21905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21907d;

    public d3() {
        a();
    }

    public d3 a() {
        this.f21904a = 0.0f;
        this.f21905b = 0.0f;
        this.f21906c = "";
        this.f21907d = 0.0f;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 13) {
                this.f21904a = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 21) {
                this.f21905b = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 26) {
                this.f21906c = c3134a.i();
            } else if (iJ == 37) {
                this.f21907d = Float.intBitsToFloat(c3134a.e());
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
