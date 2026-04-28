package L0;

import android.os.Looper;
import android.util.SparseArray;
import java.io.EOFException;
import y0.C4650l;
import y0.C4654p;
import y0.C4655q;
import y0.InterfaceC4647i;

/* JADX INFO: loaded from: classes.dex */
public final class S implements R0.E {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C4655q f5106A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f5107B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f5108C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f5109a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I0.h f5112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I0.d f5113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f5114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K f5115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4655q f5116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public V6.c f5117i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5125s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5126t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5130x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f5110b = new P();
    public int j = 1000;
    public int[] k = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f5118l = new long[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long[] f5121o = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f5120n = new int[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f5119m = new int[1000];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public R0.D[] f5122p = new R0.D[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B8.d f5111c = new B8.d(new B4.b(10));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5127u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f5128v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f5129w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5132z = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5131y = true;

    public S(O0.c cVar, Looper looper, I0.h hVar, I0.d dVar) {
        this.f5114f = looper;
        this.f5112d = hVar;
        this.f5113e = dVar;
        this.f5109a = new O(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0003, B:8:0x0011, B:13:0x0022, B:15:0x003b, B:19:0x0056, B:81:0x010a, B:73:0x00f7, B:76:0x00ff, B:18:0x0054), top: B:90:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0109  */
    @Override // R0.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(y0.C4655q r6) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.S.a(y0.q):void");
    }

    @Override // R0.E
    public final int b(InterfaceC4647i interfaceC4647i, int i7, boolean z3) throws EOFException {
        O o9 = this.f5109a;
        int iB = o9.b(i7);
        F0.W w9 = o9.f5099f;
        O0.a aVar = (O0.a) w9.f2735d;
        int i9 = interfaceC4647i.read(aVar.f5996a, ((int) (o9.f5100g - w9.f2732a)) + aVar.f5997b, iB);
        if (i9 == -1) {
            if (z3) {
                return -1;
            }
            throw new EOFException();
        }
        long j = o9.f5100g + ((long) i9);
        o9.f5100g = j;
        F0.W w10 = o9.f5099f;
        if (j != w10.f2733b) {
            return i9;
        }
        o9.f5099f = (F0.W) w10.f2736e;
        return i9;
    }

    @Override // R0.E
    public final void c(int i7, A0.u uVar) {
        while (true) {
            O o9 = this.f5109a;
            if (i7 <= 0) {
                o9.getClass();
                return;
            }
            int iB = o9.b(i7);
            F0.W w9 = o9.f5099f;
            O0.a aVar = (O0.a) w9.f2735d;
            uVar.c(aVar.f5996a, ((int) (o9.f5100g - w9.f2732a)) + aVar.f5997b, iB);
            i7 -= iB;
            long j = o9.f5100g + ((long) iB);
            o9.f5100g = j;
            F0.W w10 = o9.f5099f;
            if (j == w10.f2733b) {
                o9.f5099f = (F0.W) w10.f2736e;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:23:0x0052, B:25:0x0056, B:29:0x006c, B:32:0x0073, B:36:0x007b, B:41:0x00b4, B:64:0x012f, B:66:0x0138, B:43:0x00cf, B:45:0x00d3, B:47:0x00db, B:49:0x00f5, B:53:0x00fe, B:54:0x0103, B:56:0x0109, B:60:0x0117, B:62:0x011c, B:63:0x012c, B:46:0x00d9), top: B:71:0x0052 }] */
    @Override // R0.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(long r10, int r12, int r13, int r14, R0.D r15) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.S.d(long, int, int, int, R0.D):void");
    }

    public final long e(int i7) {
        long j = this.f5128v;
        long jMax = Long.MIN_VALUE;
        if (i7 != 0) {
            int iH = h(i7 - 1);
            for (int i9 = 0; i9 < i7; i9++) {
                jMax = Math.max(jMax, this.f5121o[iH]);
                if ((this.f5120n[iH] & 1) != 0) {
                    break;
                }
                iH--;
                if (iH == -1) {
                    iH = this.j - 1;
                }
            }
        }
        this.f5128v = Math.max(j, jMax);
        this.f5123q -= i7;
        int i10 = this.f5124r + i7;
        this.f5124r = i10;
        int i11 = this.f5125s + i7;
        this.f5125s = i11;
        int i12 = this.j;
        if (i11 >= i12) {
            this.f5125s = i11 - i12;
        }
        int i13 = this.f5126t - i7;
        this.f5126t = i13;
        int i14 = 0;
        if (i13 < 0) {
            this.f5126t = 0;
        }
        while (true) {
            B8.d dVar = this.f5111c;
            SparseArray sparseArray = (SparseArray) dVar.f577c;
            if (i14 >= sparseArray.size() - 1) {
                break;
            }
            int i15 = i14 + 1;
            if (i10 < sparseArray.keyAt(i15)) {
                break;
            }
            ((B4.b) dVar.f578d).d(sparseArray.valueAt(i14));
            sparseArray.removeAt(i14);
            int i16 = dVar.f576b;
            if (i16 > 0) {
                dVar.f576b = i16 - 1;
            }
            i14 = i15;
        }
        if (this.f5123q != 0) {
            return this.f5118l[this.f5125s];
        }
        int i17 = this.f5125s;
        if (i17 == 0) {
            i17 = this.j;
        }
        int i18 = i17 - 1;
        return this.f5118l[i18] + ((long) this.f5119m[i18]);
    }

    public final void f() {
        long jE;
        O o9 = this.f5109a;
        synchronized (this) {
            int i7 = this.f5123q;
            jE = i7 == 0 ? -1L : e(i7);
        }
        o9.a(jE);
    }

    public final int g(int i7, int i9, long j, boolean z3) {
        int i10 = -1;
        for (int i11 = 0; i11 < i9; i11++) {
            long j9 = this.f5121o[i7];
            if (j9 > j) {
                break;
            }
            if (!z3 || (this.f5120n[i7] & 1) != 0) {
                i10 = i11;
                if (j9 == j) {
                    break;
                }
            }
            i7++;
            if (i7 == this.j) {
                i7 = 0;
            }
        }
        return i10;
    }

    public final int h(int i7) {
        int i9 = this.f5125s + i7;
        int i10 = this.j;
        return i9 < i10 ? i9 : i9 - i10;
    }

    public final synchronized boolean i(boolean z3) {
        C4655q c4655q;
        int i7 = this.f5126t;
        boolean z7 = false;
        if (i7 != this.f5123q) {
            if (((Q) this.f5111c.h(this.f5124r + i7)).f5104a != this.f5116h) {
                return true;
            }
            return j(h(this.f5126t));
        }
        if (z3 || this.f5130x || ((c4655q = this.f5106A) != null && c4655q != this.f5116h)) {
            z7 = true;
        }
        return z7;
    }

    public final boolean j(int i7) {
        V6.c cVar = this.f5117i;
        if (cVar == null || cVar.A() == 4) {
            return true;
        }
        if ((this.f5120n[i7] & 1073741824) == 0) {
            this.f5117i.getClass();
        }
        return false;
    }

    public final void k(C4655q c4655q, qc.c cVar) {
        C4655q c4655q2;
        C4655q c4655q3 = this.f5116h;
        boolean z3 = c4655q3 == null;
        C4650l c4650l = z3 ? null : c4655q3.f39181o;
        this.f5116h = c4655q;
        C4650l c4650l2 = c4655q.f39181o;
        I0.h hVar = this.f5112d;
        if (hVar != null) {
            int iA = hVar.a(c4655q);
            C4654p c4654pA = c4655q.a();
            c4654pA.f39137D = iA;
            c4655q2 = new C4655q(c4654pA);
        } else {
            c4655q2 = c4655q;
        }
        cVar.f36530c = c4655q2;
        cVar.f36529b = this.f5117i;
        if (hVar == null) {
            return;
        }
        if (z3 || !A0.A.a(c4650l, c4650l2)) {
            V6.c cVar2 = this.f5117i;
            Looper looper = this.f5114f;
            I0.d dVar = this.f5113e;
            V6.c cVarB = hVar.b(looper, dVar, c4655q);
            this.f5117i = cVarB;
            cVar.f36529b = cVarB;
            if (cVar2 != null) {
                cVar2.D(dVar);
            }
        }
    }

    public final void l(boolean z3) {
        B8.d dVar;
        SparseArray sparseArray;
        O o9 = this.f5109a;
        F0.W w9 = o9.f5097d;
        boolean z7 = w9.f2734c;
        int i7 = 0;
        O0.c cVar = o9.f5094a;
        int i9 = o9.f5095b;
        if (z7) {
            F0.W w10 = o9.f5099f;
            int i10 = (((int) (w10.f2732a - w9.f2732a)) / i9) + (w10.f2734c ? 1 : 0);
            O0.a[] aVarArr = new O0.a[i10];
            int i11 = 0;
            while (i11 < i10) {
                aVarArr[i11] = (O0.a) w9.f2735d;
                w9.f2735d = null;
                F0.W w11 = (F0.W) w9.f2736e;
                w9.f2736e = null;
                i11++;
                w9 = w11;
            }
            cVar.a(aVarArr);
        }
        F0.W w12 = new F0.W(0L, i9);
        o9.f5097d = w12;
        o9.f5098e = w12;
        o9.f5099f = w12;
        o9.f5100g = 0L;
        cVar.c();
        this.f5123q = 0;
        this.f5124r = 0;
        this.f5125s = 0;
        this.f5126t = 0;
        this.f5131y = true;
        this.f5127u = Long.MIN_VALUE;
        this.f5128v = Long.MIN_VALUE;
        this.f5129w = Long.MIN_VALUE;
        this.f5130x = false;
        while (true) {
            dVar = this.f5111c;
            sparseArray = (SparseArray) dVar.f577c;
            if (i7 >= sparseArray.size()) {
                break;
            }
            ((B4.b) dVar.f578d).d(sparseArray.valueAt(i7));
            i7++;
        }
        dVar.f576b = -1;
        sparseArray.clear();
        if (z3) {
            this.f5106A = null;
            this.f5132z = true;
        }
    }

    public final synchronized boolean m(long j, boolean z3) {
        synchronized (this) {
            this.f5126t = 0;
            O o9 = this.f5109a;
            o9.f5098e = o9.f5097d;
        }
        int iH = h(0);
        int i7 = this.f5126t;
        int i9 = this.f5123q;
        if ((i7 != i9) && j >= this.f5121o[iH] && (j <= this.f5129w || z3)) {
            int iG = g(iH, i9 - i7, j, true);
            if (iG == -1) {
                return false;
            }
            this.f5127u = j;
            this.f5126t += iG;
            return true;
        }
        return false;
    }
}
