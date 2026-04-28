package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v1[] f23359a;

    public u1() {
        a();
    }

    public u1 a() {
        this.f23359a = v1.b();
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
                c3134a.g();
            } else if (iJ == 18) {
                int iA = C3140g.a(c3134a, 18);
                v1[] v1VarArr = this.f23359a;
                int length = v1VarArr == null ? 0 : v1VarArr.length;
                int i7 = iA + length;
                v1[] v1VarArr2 = new v1[i7];
                if (length != 0) {
                    System.arraycopy(v1VarArr, 0, v1VarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    v1 v1Var = new v1();
                    v1VarArr2[length] = v1Var;
                    c3134a.a(v1Var);
                    c3134a.j();
                    length++;
                }
                v1 v1Var2 = new v1();
                v1VarArr2[length] = v1Var2;
                c3134a.a(v1Var2);
                this.f23359a = v1VarArr2;
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
