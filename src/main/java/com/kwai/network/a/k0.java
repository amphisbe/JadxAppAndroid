package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f22471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p2 f22472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p2 f22473f;

    public k0() {
        a();
    }

    public k0 a() {
        this.f22468a = 0;
        this.f22469b = 0L;
        this.f22470c = 0;
        this.f22471d = C3140g.f22107b;
        this.f22472e = null;
        this.f22473f = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        p2 p2Var;
        while (true) {
            int iJ = c3134a.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = c3134a.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f22468a = iG;
                            break;
                    }
                } else if (iJ == 16) {
                    this.f22469b = c3134a.h();
                } else if (iJ == 24) {
                    this.f22470c = c3134a.g();
                } else if (iJ == 34) {
                    int iG2 = c3134a.g();
                    int iB = c3134a.b(iG2);
                    int i7 = iG2 / 4;
                    float[] fArr = this.f22471d;
                    int length = fArr == null ? 0 : fArr.length;
                    int i9 = i7 + length;
                    float[] fArr2 = new float[i9];
                    if (length != 0) {
                        System.arraycopy(fArr, 0, fArr2, 0, length);
                    }
                    while (length < i9) {
                        fArr2[length] = Float.intBitsToFloat(c3134a.e());
                        length++;
                    }
                    this.f22471d = fArr2;
                    c3134a.f21705g = iB;
                    c3134a.k();
                } else if (iJ != 37) {
                    if (iJ == 42) {
                        if (this.f22472e == null) {
                            this.f22472e = new p2();
                        }
                        p2Var = this.f22472e;
                    } else if (iJ == 50) {
                        if (this.f22473f == null) {
                            this.f22473f = new p2();
                        }
                        p2Var = this.f22473f;
                    } else if (!c3134a.f(iJ)) {
                    }
                    c3134a.a(p2Var);
                } else {
                    int iA = C3140g.a(c3134a, 37);
                    float[] fArr3 = this.f22471d;
                    int length2 = fArr3 == null ? 0 : fArr3.length;
                    int i10 = iA + length2;
                    float[] fArr4 = new float[i10];
                    if (length2 != 0) {
                        System.arraycopy(fArr3, 0, fArr4, 0, length2);
                    }
                    while (length2 < i10 - 1) {
                        fArr4[length2] = Float.intBitsToFloat(c3134a.e());
                        c3134a.j();
                        length2++;
                    }
                    fArr4[length2] = Float.intBitsToFloat(c3134a.e());
                    this.f22471d = fArr4;
                }
            }
        }
        return this;
    }
}
