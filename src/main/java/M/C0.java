package M;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f5457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E.d[] f5458b;

    public C0() {
        this(new L0((L0) null));
    }

    public final void a() {
        E.d[] dVarArr = this.f5458b;
        if (dVarArr != null) {
            E.d dVarG = dVarArr[0];
            E.d dVarG2 = dVarArr[1];
            L0 l0 = this.f5457a;
            if (dVarG2 == null) {
                dVarG2 = l0.f5489a.g(2);
            }
            if (dVarG == null) {
                dVarG = l0.f5489a.g(1);
            }
            g(E.d.a(dVarG, dVarG2));
            E.d dVar = this.f5458b[4];
            if (dVar != null) {
                f(dVar);
            }
            E.d dVar2 = this.f5458b[5];
            if (dVar2 != null) {
                d(dVar2);
            }
            E.d dVar3 = this.f5458b[6];
            if (dVar3 != null) {
                h(dVar3);
            }
        }
    }

    public abstract L0 b();

    public void c(int i7, E.d dVar) {
        char c5;
        if (this.f5458b == null) {
            this.f5458b = new E.d[9];
        }
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i7 & i9) != 0) {
                E.d[] dVarArr = this.f5458b;
                if (i9 != 1) {
                    c5 = 2;
                    if (i9 == 2) {
                        c5 = 1;
                    } else if (i9 != 4) {
                        c5 = '\b';
                        if (i9 == 8) {
                            c5 = 3;
                        } else if (i9 == 16) {
                            c5 = 4;
                        } else if (i9 == 32) {
                            c5 = 5;
                        } else if (i9 == 64) {
                            c5 = 6;
                        } else if (i9 == 128) {
                            c5 = 7;
                        } else if (i9 != 256) {
                            throw new IllegalArgumentException(AbstractC3879d.k(i9, "type needs to be >= FIRST and <= LAST, type="));
                        }
                    }
                } else {
                    c5 = 0;
                }
                dVarArr[c5] = dVar;
            }
        }
    }

    public void d(E.d dVar) {
    }

    public abstract void e(E.d dVar);

    public void f(E.d dVar) {
    }

    public abstract void g(E.d dVar);

    public void h(E.d dVar) {
    }

    public C0(L0 l0) {
        this.f5457a = l0;
    }
}
