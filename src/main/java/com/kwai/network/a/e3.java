package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class e3 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f21982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f21983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21985d;

    public e3() {
        a();
    }

    public e3 a() {
        this.f21982a = 0.0f;
        this.f21983b = "";
        this.f21984c = 0.0f;
        this.f21985d = 0.0f;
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
                this.f21982a = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 18) {
                this.f21983b = c3134a.i();
            } else if (iJ == 29) {
                this.f21984c = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 37) {
                this.f21985d = Float.intBitsToFloat(c3134a.e());
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
