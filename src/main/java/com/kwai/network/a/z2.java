package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class z2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f23863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23864b;

    public z2() {
        a();
    }

    public z2 a() {
        this.f23863a = 0.0f;
        this.f23864b = 0.0f;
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
                this.f23863a = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 21) {
                this.f23864b = Float.intBitsToFloat(c3134a.e());
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
