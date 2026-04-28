package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n2 f23721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j0[] f23722d;

    public y0() {
        a();
    }

    public y0 a() {
        this.f23719a = 0;
        this.f23720b = 0;
        this.f23721c = null;
        this.f23722d = j0.b();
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
                this.f23719a = c3134a.g();
            } else if (iJ == 16) {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2) {
                    this.f23720b = iG;
                }
            } else if (iJ == 26) {
                if (this.f23721c == null) {
                    this.f23721c = new n2();
                }
                c3134a.a(this.f23721c);
            } else if (iJ == 34) {
                int iA = C3140g.a(c3134a, 34);
                j0[] j0VarArr = this.f23722d;
                int length = j0VarArr == null ? 0 : j0VarArr.length;
                int i7 = iA + length;
                j0[] j0VarArr2 = new j0[i7];
                if (length != 0) {
                    System.arraycopy(j0VarArr, 0, j0VarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    j0 j0Var = new j0();
                    j0VarArr2[length] = j0Var;
                    c3134a.a(j0Var);
                    c3134a.j();
                    length++;
                }
                j0 j0Var2 = new j0();
                j0VarArr2[length] = j0Var2;
                c3134a.a(j0Var2);
                this.f23722d = j0VarArr2;
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
