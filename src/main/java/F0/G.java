package F0;

import L0.C0549v;
import android.os.Handler;
import android.util.Pair;
import y0.C4639a;
import y0.C4640b;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0.V f2637a = new y0.V();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0.W f2638b = new y0.W();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G0.w f2639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f2640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f2644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public D f2645i;
    public D j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f2646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2647m;

    public G(G0.w wVar, Handler handler) {
        this.f2639c = wVar;
        this.f2640d = handler;
    }

    public static C0549v m(y0.X x3, Object obj, long j, long j9, y0.V v10) {
        x3.g(obj, v10);
        C4640b c4640b = v10.f39007g;
        long j10 = v10.f39004d;
        int i7 = c4640b.f39047a - 1;
        while (i7 >= 0 && j != Long.MIN_VALUE) {
            long j11 = c4640b.a(i7).f39035a;
            if (j11 != Long.MIN_VALUE) {
                if (j >= j11) {
                    break;
                }
                i7--;
            } else {
                if (j10 != -9223372036854775807L && j >= j10) {
                    break;
                }
                i7--;
            }
        }
        if (i7 < 0) {
            i7 = -1;
        } else {
            C4639a c4639aA = c4640b.a(i7);
            int i9 = c4639aA.f39036b;
            if (i9 != -1) {
                for (int i10 = 0; i10 < i9; i10++) {
                    int i11 = c4639aA.f39038d[i10];
                    if (i11 == 0 || i11 == 1) {
                        break;
                    }
                }
                i7 = -1;
            }
        }
        if (i7 == -1) {
            return new C0549v(obj, j9, v10.b(j));
        }
        return new C0549v(obj, i7, v10.c(i7), j9, -1);
    }

    public final D a() {
        D d9 = this.f2644h;
        if (d9 == null) {
            return null;
        }
        if (d9 == this.f2645i) {
            this.f2645i = d9.f2620l;
        }
        d9.f();
        int i7 = this.k - 1;
        this.k = i7;
        if (i7 == 0) {
            this.j = null;
            D d10 = this.f2644h;
            this.f2646l = d10.f2612b;
            this.f2647m = d10.f2616f.f2624a.f38971d;
        }
        this.f2644h = this.f2644h.f2620l;
        j();
        return this.f2644h;
    }

    public final void b() {
        if (this.k == 0) {
            return;
        }
        D d9 = this.f2644h;
        A0.b.h(d9);
        this.f2646l = d9.f2612b;
        this.f2647m = d9.f2616f.f2624a.f38971d;
        while (d9 != null) {
            d9.f();
            d9 = d9.f2620l;
        }
        this.f2644h = null;
        this.j = null;
        this.f2645i = null;
        this.k = 0;
        j();
    }

    public final E c(y0.X x3, D d9, long j) {
        Object obj;
        long j9;
        long j10;
        E e2 = d9.f2616f;
        long j11 = (d9.f2623o + e2.f2628e) - j;
        y0.V v10 = this.f2637a;
        boolean z3 = e2.f2630g;
        C0549v c0549v = e2.f2624a;
        if (z3) {
            long j12 = 0;
            int iD = x3.d(x3.b(c0549v.f38968a), this.f2637a, this.f2638b, this.f2642f, this.f2643g);
            if (iD == -1) {
                return null;
            }
            int i7 = x3.f(iD, v10, true).f39003c;
            Object obj2 = v10.f39002b;
            if (x3.m(i7, this.f2638b, 0L).f39022n == iD) {
                Pair pairJ = x3.j(this.f2638b, this.f2637a, i7, -9223372036854775807L, Math.max(0L, j11));
                if (pairJ == null) {
                    return null;
                }
                obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                D d10 = d9.f2620l;
                if (d10 == null || !d10.f2612b.equals(obj2)) {
                    j9 = this.f2641e;
                    this.f2641e = 1 + j9;
                } else {
                    j9 = d10.f2616f.f2624a.f38971d;
                }
                j10 = jLongValue;
                j12 = -9223372036854775807L;
            } else {
                j9 = c0549v.f38971d;
                j10 = 0;
            }
            return d(x3, m(x3, obj2, j10, j9, this.f2637a), j12, j10);
        }
        x3.g(c0549v.f38968a, v10);
        boolean zA = c0549v.a();
        Object obj3 = c0549v.f38968a;
        if (!zA) {
            int i9 = c0549v.f38972e;
            int iC = v10.c(i9);
            if (iC != v10.f39007g.a(i9).f39036b) {
                return e(x3, c0549v.f38968a, c0549v.f38972e, iC, e2.f2628e, c0549v.f38971d);
            }
            x3.g(obj3, v10);
            long j13 = v10.f39007g.a(i9).f39035a;
            return f(x3, c0549v.f38968a, j13 == Long.MIN_VALUE ? v10.f39004d : j13 + v10.f39007g.a(i9).f39040f, e2.f2628e, c0549v.f38971d);
        }
        C4640b c4640b = v10.f39007g;
        int i10 = c0549v.f38969b;
        int i11 = c4640b.a(i10).f39036b;
        if (i11 == -1) {
            return null;
        }
        int iA = v10.f39007g.a(i10).a(c0549v.f38970c);
        if (iA < i11) {
            return e(x3, c0549v.f38968a, i10, iA, e2.f2626c, c0549v.f38971d);
        }
        long jLongValue2 = e2.f2626c;
        if (jLongValue2 == -9223372036854775807L) {
            obj = obj3;
            Pair pairJ2 = x3.j(this.f2638b, v10, v10.f39003c, -9223372036854775807L, Math.max(0L, j11));
            if (pairJ2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairJ2.second).longValue();
        } else {
            obj = obj3;
        }
        x3.g(obj, v10);
        C4640b c4640b2 = v10.f39007g;
        int i12 = c0549v.f38969b;
        long j14 = c4640b2.a(i12).f39035a;
        return f(x3, c0549v.f38968a, Math.max(j14 == Long.MIN_VALUE ? v10.f39004d : v10.f39007g.a(i12).f39040f + j14, jLongValue2), e2.f2626c, c0549v.f38971d);
    }

    public final E d(y0.X x3, C0549v c0549v, long j, long j9) {
        x3.g(c0549v.f38968a, this.f2637a);
        if (!c0549v.a()) {
            return f(x3, c0549v.f38968a, j9, j, c0549v.f38971d);
        }
        return e(x3, c0549v.f38968a, c0549v.f38969b, c0549v.f38970c, j, c0549v.f38971d);
    }

    public final E e(y0.X x3, Object obj, int i7, int i9, long j, long j9) {
        C0549v c0549v = new C0549v(obj, i7, i9, j9, -1);
        y0.V v10 = this.f2637a;
        long jA = x3.g(obj, v10).a(i7, i9);
        long j10 = i9 == v10.c(i7) ? v10.f39007g.f39048b : 0L;
        return new E(c0549v, (jA == -9223372036854775807L || j10 < jA) ? j10 : Math.max(0L, jA - 1), j, -9223372036854775807L, jA, v10.d(i7), false, false, false);
    }

    public final E f(y0.X x3, Object obj, long j, long j9, long j10) {
        long jMax = j;
        y0.V v10 = this.f2637a;
        x3.g(obj, v10);
        int iB = v10.b(jMax);
        C0549v c0549v = new C0549v(obj, j10, iB);
        boolean z3 = !c0549v.a() && iB == -1;
        boolean zI = i(x3, c0549v);
        boolean zH = h(x3, c0549v, z3);
        boolean z7 = iB != -1 && v10.d(iB);
        long j11 = iB != -1 ? v10.f39007g.a(iB).f39035a : -9223372036854775807L;
        long j12 = (j11 == -9223372036854775807L || j11 == Long.MIN_VALUE) ? v10.f39004d : j11;
        if (j12 != -9223372036854775807L && jMax >= j12) {
            jMax = Math.max(0L, j12 - 1);
        }
        return new E(c0549v, jMax, j9, j11, j12, z7, z3, zI, zH);
    }

    public final E g(y0.X x3, E e2) {
        C0549v c0549v = e2.f2624a;
        boolean zA = c0549v.a();
        int i7 = c0549v.f38972e;
        boolean z3 = !zA && i7 == -1;
        boolean zI = i(x3, c0549v);
        boolean zH = h(x3, c0549v, z3);
        Object obj = c0549v.f38968a;
        y0.V v10 = this.f2637a;
        x3.g(obj, v10);
        long j = (c0549v.a() || i7 == -1) ? -9223372036854775807L : v10.f39007g.a(i7).f39035a;
        boolean zA2 = c0549v.a();
        int i9 = c0549v.f38969b;
        return new E(c0549v, e2.f2625b, e2.f2626c, j, zA2 ? v10.a(i9, c0549v.f38970c) : (j == -9223372036854775807L || j == Long.MIN_VALUE) ? v10.f39004d : j, c0549v.a() ? v10.d(i9) : i7 != -1 && v10.d(i7), z3, zI, zH);
    }

    public final boolean h(y0.X x3, C0549v c0549v, boolean z3) {
        int iB = x3.b(c0549v.f38968a);
        if (x3.m(x3.f(iB, this.f2637a, false).f39003c, this.f2638b, 0L).f39018h) {
            return false;
        }
        return x3.d(iB, this.f2637a, this.f2638b, this.f2642f, this.f2643g) == -1 && z3;
    }

    public final boolean i(y0.X x3, C0549v c0549v) {
        if (!(!c0549v.a() && c0549v.f38972e == -1)) {
            return false;
        }
        Object obj = c0549v.f38968a;
        return x3.m(x3.g(obj, this.f2637a).f39003c, this.f2638b, 0L).f39023o == x3.b(obj);
    }

    public final void j() {
        if (this.f2639c != null) {
            h6.I i7 = h6.M.f32673b;
            h6.H h9 = new h6.H();
            for (D d9 = this.f2644h; d9 != null; d9 = d9.f2620l) {
                h9.a(d9.f2616f.f2624a);
            }
            D d10 = this.f2645i;
            this.f2640d.post(new F(0, this, h9, d10 == null ? null : d10.f2616f.f2624a));
        }
    }

    public final boolean k(D d9) {
        boolean z3 = false;
        A0.b.g(d9 != null);
        if (d9.equals(this.j)) {
            return false;
        }
        this.j = d9;
        while (true) {
            d9 = d9.f2620l;
            if (d9 == null) {
                break;
            }
            if (d9 == this.f2645i) {
                this.f2645i = this.f2644h;
                z3 = true;
            }
            d9.f();
            this.k--;
        }
        D d10 = this.j;
        if (d10.f2620l != null) {
            d10.b();
            d10.f2620l = null;
            d10.c();
        }
        j();
        return z3;
    }

    public final C0549v l(y0.X x3, Object obj, long j) {
        long j9;
        int iB;
        y0.V v10 = this.f2637a;
        int i7 = x3.g(obj, v10).f39003c;
        Object obj2 = this.f2646l;
        if (obj2 == null || (iB = x3.b(obj2)) == -1 || x3.f(iB, v10, false).f39003c != i7) {
            D d9 = this.f2644h;
            while (true) {
                if (d9 == null) {
                    D d10 = this.f2644h;
                    while (true) {
                        if (d10 != null) {
                            int iB2 = x3.b(d10.f2612b);
                            if (iB2 != -1 && x3.f(iB2, v10, false).f39003c == i7) {
                                j9 = d10.f2616f.f2624a.f38971d;
                                break;
                            }
                            d10 = d10.f2620l;
                        } else {
                            j9 = this.f2641e;
                            this.f2641e = 1 + j9;
                            if (this.f2644h == null) {
                                this.f2646l = obj;
                                this.f2647m = j9;
                            }
                        }
                    }
                } else {
                    if (d9.f2612b.equals(obj)) {
                        j9 = d9.f2616f.f2624a.f38971d;
                        break;
                    }
                    d9 = d9.f2620l;
                }
            }
        } else {
            j9 = this.f2647m;
        }
        return m(x3, obj, j, j9, this.f2637a);
    }

    public final boolean n(y0.X x3) {
        D d9;
        D d10 = this.f2644h;
        if (d10 == null) {
            return true;
        }
        int iB = x3.b(d10.f2612b);
        while (true) {
            iB = x3.d(iB, this.f2637a, this.f2638b, this.f2642f, this.f2643g);
            while (true) {
                d9 = d10.f2620l;
                if (d9 == null || d10.f2616f.f2630g) {
                    break;
                }
                d10 = d9;
            }
            if (iB == -1 || d9 == null || x3.b(d9.f2612b) != iB) {
                break;
            }
            d10 = d9;
        }
        boolean zK = k(d10);
        d10.f2616f = g(x3, d10.f2616f);
        return !zK;
    }

    public final boolean o(y0.X x3, long j, long j9) {
        E eG;
        D d9 = this.f2644h;
        D d10 = null;
        while (d9 != null) {
            E e2 = d9.f2616f;
            if (d10 == null) {
                eG = g(x3, e2);
            } else {
                E eC = c(x3, d10, j);
                if (eC == null) {
                    return !k(d10);
                }
                if (e2.f2625b != eC.f2625b || !e2.f2624a.equals(eC.f2624a)) {
                    return !k(d10);
                }
                eG = eC;
            }
            d9.f2616f = eG.a(e2.f2626c);
            long j10 = e2.f2628e;
            if (j10 != -9223372036854775807L) {
                long j11 = eG.f2628e;
                if (j10 != j11) {
                    d9.h();
                    return (k(d9) || (d9 == this.f2645i && !d9.f2616f.f2629f && ((j9 > Long.MIN_VALUE ? 1 : (j9 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j9 > ((j11 > (-9223372036854775807L) ? 1 : (j11 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : d9.f2623o + j11) ? 1 : (j9 == ((j11 > (-9223372036854775807L) ? 1 : (j11 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : d9.f2623o + j11) ? 0 : -1)) >= 0))) ? false : true;
                }
            }
            d10 = d9;
            d9 = d9.f2620l;
        }
        return true;
    }
}
