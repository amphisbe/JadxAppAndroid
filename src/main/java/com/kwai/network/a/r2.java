package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class r2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f23165c;

    public r2() {
        a();
    }

    public r2 a() {
        this.f23163a = 0;
        this.f23164b = 0;
        this.f23165c = C3140g.f22108c;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = c3134a.g();
                    if (iG == 0 || iG == 1) {
                        this.f23163a = iG;
                    }
                } else if (iJ == 16) {
                    int iG2 = c3134a.g();
                    switch (iG2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            this.f23164b = iG2;
                            break;
                    }
                } else if (iJ == 26) {
                    int iA = C3140g.a(c3134a, 26);
                    String[] strArr = this.f23165c;
                    int length = strArr == null ? 0 : strArr.length;
                    int i7 = iA + length;
                    String[] strArr2 = new String[i7];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i7 - 1) {
                        strArr2[length] = c3134a.i();
                        c3134a.j();
                        length++;
                    }
                    strArr2[length] = c3134a.i();
                    this.f23165c = strArr2;
                } else if (!c3134a.f(iJ)) {
                }
            }
        }
        return this;
    }
}
