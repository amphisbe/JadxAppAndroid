package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t0[] f23444b;

    public v0() {
        a();
    }

    public v0 a() {
        this.f23443a = 0;
        this.f23444b = t0.b();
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
                this.f23443a = c3134a.g();
            } else if (iJ == 18) {
                int iA = C3140g.a(c3134a, 18);
                t0[] t0VarArr = this.f23444b;
                int length = t0VarArr == null ? 0 : t0VarArr.length;
                int i7 = iA + length;
                t0[] t0VarArr2 = new t0[i7];
                if (length != 0) {
                    System.arraycopy(t0VarArr, 0, t0VarArr2, 0, length);
                }
                while (length < i7 - 1) {
                    t0 t0Var = new t0();
                    t0VarArr2[length] = t0Var;
                    c3134a.a(t0Var);
                    c3134a.j();
                    length++;
                }
                t0 t0Var2 = new t0();
                t0VarArr2[length] = t0Var2;
                c3134a.a(t0Var2);
                this.f23444b = t0VarArr2;
            } else if (iJ == 26) {
                c3134a.i();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
