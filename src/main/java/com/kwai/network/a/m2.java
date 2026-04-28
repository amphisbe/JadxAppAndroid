package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f22680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22682d;

    public m2() {
        a();
    }

    public m2 a() {
        this.f22679a = 0.0f;
        this.f22680b = 0.0f;
        this.f22681c = 0.0f;
        this.f22682d = 0.0f;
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
                this.f22679a = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 21) {
                this.f22680b = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 29) {
                this.f22681c = Float.intBitsToFloat(c3134a.e());
            } else if (iJ == 37) {
                this.f22682d = Float.intBitsToFloat(c3134a.e());
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
