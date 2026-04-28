package v;

import java.util.ArrayList;
import t.AbstractC4428f;
import t.C4424b;
import t.C4425c;
import t.C4429g;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f38060q0 = -1.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f38061r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f38062s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public c f38063t0 = this.f37930J;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f38064u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f38065v0;

    public h() {
        this.f37938R.clear();
        this.f37938R.add(this.f38063t0);
        int length = this.f37937Q.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f37937Q[i7] = this.f38063t0;
        }
    }

    @Override // v.d
    public final boolean A() {
        return this.f38065v0;
    }

    @Override // v.d
    public final boolean B() {
        return this.f38065v0;
    }

    @Override // v.d
    public final void Q(C4425c c4425c, boolean z3) {
        if (this.f37940T == null) {
            return;
        }
        c cVar = this.f38063t0;
        c4425c.getClass();
        int iN = C4425c.n(cVar);
        if (this.f38064u0 == 1) {
            this.f37945Y = iN;
            this.f37946Z = 0;
            L(this.f37940T.k());
            O(0);
            return;
        }
        this.f37945Y = 0;
        this.f37946Z = iN;
        O(this.f37940T.q());
        L(0);
    }

    public final void R(int i7) {
        this.f38063t0.l(i7);
        this.f38065v0 = true;
    }

    public final void S(int i7) {
        if (this.f38064u0 == i7) {
            return;
        }
        this.f38064u0 = i7;
        ArrayList arrayList = this.f37938R;
        arrayList.clear();
        if (this.f38064u0 == 1) {
            this.f38063t0 = this.f37929I;
        } else {
            this.f38063t0 = this.f37930J;
        }
        arrayList.add(this.f38063t0);
        c[] cVarArr = this.f37937Q;
        int length = cVarArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            cVarArr[i9] = this.f38063t0;
        }
    }

    @Override // v.d
    public final void b(C4425c c4425c, boolean z3) {
        e eVar = (e) this.f37940T;
        if (eVar == null) {
            return;
        }
        Object objI = eVar.i(2);
        Object objI2 = eVar.i(4);
        d dVar = this.f37940T;
        boolean z7 = dVar != null && dVar.f37975p0[0] == 2;
        if (this.f38064u0 == 0) {
            objI = eVar.i(3);
            objI2 = eVar.i(5);
            d dVar2 = this.f37940T;
            z7 = dVar2 != null && dVar2.f37975p0[1] == 2;
        }
        if (this.f38065v0) {
            c cVar = this.f38063t0;
            if (cVar.f37915c) {
                C4429g c4429gK = c4425c.k(cVar);
                c4425c.d(c4429gK, this.f38063t0.d());
                if (this.f38061r0 != -1) {
                    if (z7) {
                        c4425c.f(c4425c.k(objI2), c4429gK, 0, 5);
                    }
                } else if (this.f38062s0 != -1 && z7) {
                    C4429g c4429gK2 = c4425c.k(objI2);
                    c4425c.f(c4429gK, c4425c.k(objI), 0, 5);
                    c4425c.f(c4429gK2, c4429gK, 0, 5);
                }
                this.f38065v0 = false;
                return;
            }
        }
        if (this.f38061r0 != -1) {
            C4429g c4429gK3 = c4425c.k(this.f38063t0);
            c4425c.e(c4429gK3, c4425c.k(objI), this.f38061r0, 8);
            if (z7) {
                c4425c.f(c4425c.k(objI2), c4429gK3, 0, 5);
                return;
            }
            return;
        }
        if (this.f38062s0 != -1) {
            C4429g c4429gK4 = c4425c.k(this.f38063t0);
            C4429g c4429gK5 = c4425c.k(objI2);
            c4425c.e(c4429gK4, c4429gK5, -this.f38062s0, 8);
            if (z7) {
                c4425c.f(c4429gK4, c4425c.k(objI), 0, 5);
                c4425c.f(c4429gK5, c4429gK4, 0, 5);
                return;
            }
            return;
        }
        if (this.f38060q0 != -1.0f) {
            C4429g c4429gK6 = c4425c.k(this.f38063t0);
            C4429g c4429gK7 = c4425c.k(objI2);
            float f5 = this.f38060q0;
            C4424b c4424bL = c4425c.l();
            c4424bL.f37371d.g(c4429gK6, -1.0f);
            c4424bL.f37371d.g(c4429gK7, f5);
            c4425c.c(c4424bL);
        }
    }

    @Override // v.d
    public final boolean c() {
        return true;
    }

    @Override // v.d
    public final c i(int i7) {
        int iD = AbstractC4428f.d(i7);
        if (iD != 1) {
            if (iD != 2) {
                if (iD != 3) {
                    if (iD != 4) {
                        return null;
                    }
                }
            }
            if (this.f38064u0 == 0) {
                return this.f38063t0;
            }
            return null;
        }
        if (this.f38064u0 == 1) {
            return this.f38063t0;
        }
        return null;
    }
}
