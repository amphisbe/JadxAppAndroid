package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 extends AbstractC3138e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile t0[] f23277d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f1[] f23279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j0[] f23280c;

    public t0() {
        a();
    }

    public static t0[] b() {
        if (f23277d == null) {
            synchronized (C3135b.f21758b) {
                try {
                    if (f23277d == null) {
                        f23277d = new t0[0];
                    }
                } finally {
                }
            }
        }
        return f23277d;
    }

    public t0 a() {
        this.f23278a = 0;
        this.f23279b = f1.b();
        this.f23280c = j0.b();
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
                int iG = c3134a.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                    this.f23278a = iG;
                }
            } else if (iJ == 18) {
                int iA = C3140g.a(c3134a, 18);
                f1[] f1VarArr = this.f23279b;
                int length = f1VarArr == null ? 0 : f1VarArr.length;
                int i7 = iA + length;
                f1[] f1VarArr2 = new f1[i7];
                if (length != 0) {
                    System.arraycopy(f1VarArr, 0, f1VarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    f1 f1Var = new f1();
                    f1VarArr2[length] = f1Var;
                    c3134a.a(f1Var);
                    c3134a.j();
                    length++;
                }
                f1 f1Var2 = new f1();
                f1VarArr2[length] = f1Var2;
                c3134a.a(f1Var2);
                this.f23279b = f1VarArr2;
            } else if (iJ == 26) {
                int iA2 = C3140g.a(c3134a, 26);
                j0[] j0VarArr = this.f23280c;
                int length2 = j0VarArr == null ? 0 : j0VarArr.length;
                int i9 = iA2 + length2;
                j0[] j0VarArr2 = new j0[i9];
                if (length2 != 0) {
                    System.arraycopy(j0VarArr, 0, j0VarArr2, 0, length2);
                }
                while (length2 < i9 - 1) {
                    j0 j0Var = new j0();
                    j0VarArr2[length2] = j0Var;
                    c3134a.a(j0Var);
                    c3134a.j();
                    length2++;
                }
                j0 j0Var2 = new j0();
                j0VarArr2[length2] = j0Var2;
                c3134a.a(j0Var2);
                this.f23280c = j0VarArr2;
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
