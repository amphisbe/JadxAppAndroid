package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j0[] f23162c;

    public r1() {
        a();
    }

    public r1 a() {
        this.f23160a = 0;
        this.f23161b = 0L;
        this.f23162c = j0.b();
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
                this.f23160a = c3134a.g();
            } else if (iJ == 16) {
                this.f23161b = c3134a.h();
            } else if (iJ == 26) {
                int iA = C3140g.a(c3134a, 26);
                j0[] j0VarArr = this.f23162c;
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
                this.f23162c = j0VarArr2;
            } else if (iJ == 34) {
                c3134a.i();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
