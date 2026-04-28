package F0;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class P extends y0.X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L0.V f2694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f2698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y0.X[] f2699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f2700i;
    public final HashMap j;

    public P(ArrayList arrayList, L0.V v10) {
        this.f2694c = v10;
        this.f2693b = v10.f5134b.length;
        int size = arrayList.size();
        this.f2697f = new int[size];
        this.f2698g = new int[size];
        this.f2699h = new y0.X[size];
        this.f2700i = new Object[size];
        this.j = new HashMap();
        Iterator it = arrayList.iterator();
        int iN = 0;
        int iH = 0;
        int i7 = 0;
        while (it.hasNext()) {
            H h9 = (H) it.next();
            this.f2699h[i7] = h9.b();
            this.f2698g[i7] = iN;
            this.f2697f[i7] = iH;
            iN += this.f2699h[i7].n();
            iH += this.f2699h[i7].h();
            this.f2700i[i7] = h9.a();
            this.j.put(this.f2700i[i7], Integer.valueOf(i7));
            i7++;
        }
        this.f2695d = iN;
        this.f2696e = iH;
    }

    @Override // y0.X
    public final int a(boolean z3) {
        if (this.f2693b == 0) {
            return -1;
        }
        int iP = 0;
        if (z3) {
            int[] iArr = this.f2694c.f5134b;
            iP = iArr.length > 0 ? iArr[0] : -1;
        }
        do {
            y0.X[] xArr = this.f2699h;
            if (!xArr[iP].o()) {
                return xArr[iP].a(z3) + this.f2698g[iP];
            }
            iP = p(iP, z3);
        } while (iP != -1);
        return -1;
    }

    @Override // y0.X
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == -1 || (iB = this.f2699h[iIntValue].b(obj3)) == -1) {
            return -1;
        }
        return this.f2697f[iIntValue] + iB;
    }

    @Override // y0.X
    public final int c(boolean z3) {
        int iQ;
        int i7 = this.f2693b;
        if (i7 == 0) {
            return -1;
        }
        if (z3) {
            int[] iArr = this.f2694c.f5134b;
            iQ = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
        } else {
            iQ = i7 - 1;
        }
        do {
            y0.X[] xArr = this.f2699h;
            if (!xArr[iQ].o()) {
                return xArr[iQ].c(z3) + this.f2698g[iQ];
            }
            iQ = q(iQ, z3);
        } while (iQ != -1);
        return -1;
    }

    @Override // y0.X
    public final int e(int i7, int i9, boolean z3) {
        int[] iArr = this.f2698g;
        int iC = A0.A.c(i7 + 1, iArr);
        int i10 = iArr[iC];
        y0.X[] xArr = this.f2699h;
        int iE = xArr[iC].e(i7 - i10, i9 == 2 ? 0 : i9, z3);
        if (iE != -1) {
            return i10 + iE;
        }
        int iP = p(iC, z3);
        while (iP != -1 && xArr[iP].o()) {
            iP = p(iP, z3);
        }
        if (iP != -1) {
            return xArr[iP].a(z3) + iArr[iP];
        }
        if (i9 == 2) {
            return a(z3);
        }
        return -1;
    }

    @Override // y0.X
    public final y0.V f(int i7, y0.V v10, boolean z3) {
        int[] iArr = this.f2697f;
        int iC = A0.A.c(i7 + 1, iArr);
        int i9 = this.f2698g[iC];
        this.f2699h[iC].f(i7 - iArr[iC], v10, z3);
        v10.f39003c += i9;
        if (z3) {
            Object obj = this.f2700i[iC];
            Object obj2 = v10.f39002b;
            obj2.getClass();
            v10.f39002b = Pair.create(obj, obj2);
        }
        return v10;
    }

    @Override // y0.X
    public final y0.V g(Object obj, y0.V v10) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i7 = this.f2698g[iIntValue];
        this.f2699h[iIntValue].g(obj3, v10);
        v10.f39003c += i7;
        v10.f39002b = obj;
        return v10;
    }

    @Override // y0.X
    public final int h() {
        return this.f2696e;
    }

    @Override // y0.X
    public final int k(int i7, int i9, boolean z3) {
        int[] iArr = this.f2698g;
        int iC = A0.A.c(i7 + 1, iArr);
        int i10 = iArr[iC];
        y0.X[] xArr = this.f2699h;
        int iK = xArr[iC].k(i7 - i10, i9 == 2 ? 0 : i9, z3);
        if (iK != -1) {
            return i10 + iK;
        }
        int iQ = q(iC, z3);
        while (iQ != -1 && xArr[iQ].o()) {
            iQ = q(iQ, z3);
        }
        if (iQ != -1) {
            return xArr[iQ].c(z3) + iArr[iQ];
        }
        if (i9 == 2) {
            return c(z3);
        }
        return -1;
    }

    @Override // y0.X
    public final Object l(int i7) {
        int[] iArr = this.f2697f;
        int iC = A0.A.c(i7 + 1, iArr);
        return Pair.create(this.f2700i[iC], this.f2699h[iC].l(i7 - iArr[iC]));
    }

    @Override // y0.X
    public final y0.W m(int i7, y0.W w9, long j) {
        int[] iArr = this.f2698g;
        int iC = A0.A.c(i7 + 1, iArr);
        int i9 = iArr[iC];
        int i10 = this.f2697f[iC];
        this.f2699h[iC].m(i7 - i9, w9, j);
        Object objCreate = this.f2700i[iC];
        if (!y0.W.f39008q.equals(w9.f39011a)) {
            objCreate = Pair.create(objCreate, w9.f39011a);
        }
        w9.f39011a = objCreate;
        w9.f39022n += i10;
        w9.f39023o += i10;
        return w9;
    }

    @Override // y0.X
    public final int n() {
        return this.f2695d;
    }

    public final int p(int i7, boolean z3) {
        if (!z3) {
            if (i7 < this.f2693b - 1) {
                return i7 + 1;
            }
            return -1;
        }
        L0.V v10 = this.f2694c;
        int i9 = v10.f5135c[i7] + 1;
        int[] iArr = v10.f5134b;
        if (i9 < iArr.length) {
            return iArr[i9];
        }
        return -1;
    }

    public final int q(int i7, boolean z3) {
        if (!z3) {
            if (i7 > 0) {
                return i7 - 1;
            }
            return -1;
        }
        L0.V v10 = this.f2694c;
        int i9 = v10.f5135c[i7] - 1;
        if (i9 >= 0) {
            return v10.f5134b[i9];
        }
        return -1;
    }
}
