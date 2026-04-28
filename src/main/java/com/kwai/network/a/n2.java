package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class n2 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o2[] f22783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22784b;

    public n2() {
        a();
    }

    public n2 a() {
        this.f22783a = o2.b();
        this.f22784b = 0;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                int iA = C3140g.a(c3134a, 10);
                o2[] o2VarArr = this.f22783a;
                int length = o2VarArr == null ? 0 : o2VarArr.length;
                int i7 = iA + length;
                o2[] o2VarArr2 = new o2[i7];
                if (length != 0) {
                    System.arraycopy(o2VarArr, 0, o2VarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    o2 o2Var = new o2();
                    o2VarArr2[length] = o2Var;
                    c3134a.a(o2Var);
                    c3134a.j();
                    length++;
                }
                o2 o2Var2 = new o2();
                o2VarArr2[length] = o2Var2;
                c3134a.a(o2Var2);
                this.f22783a = o2VarArr2;
            } else if (iJ == 16) {
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                    this.f22784b = iG;
                }
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
