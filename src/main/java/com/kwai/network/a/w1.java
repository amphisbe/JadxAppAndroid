package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class w1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n1[] f23547c;

    public w1() {
        a();
    }

    public w1 a() {
        this.f23545a = 0;
        this.f23546b = 0L;
        this.f23547c = n1.b();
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
                this.f23545a = c3134a.g();
            } else if (iJ == 16) {
                this.f23546b = c3134a.h();
            } else if (iJ == 26) {
                int iA = C3140g.a(c3134a, 26);
                n1[] n1VarArr = this.f23547c;
                int length = n1VarArr == null ? 0 : n1VarArr.length;
                int i7 = iA + length;
                n1[] n1VarArr2 = new n1[i7];
                if (length != 0) {
                    System.arraycopy(n1VarArr, 0, n1VarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    n1 n1Var = new n1();
                    n1VarArr2[length] = n1Var;
                    c3134a.a(n1Var);
                    c3134a.j();
                    length++;
                }
                n1 n1Var2 = new n1();
                n1VarArr2[length] = n1Var2;
                c3134a.a(n1Var2);
                this.f23547c = n1VarArr2;
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
