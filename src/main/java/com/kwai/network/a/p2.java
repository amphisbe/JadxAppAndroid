package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class p2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22975a;

    public p2() {
        a();
    }

    public p2 a() {
        this.f22975a = 0.0f;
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
                this.f22975a = Float.intBitsToFloat(c3134a.e());
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
