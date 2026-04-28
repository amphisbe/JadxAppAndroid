package F0;

import L0.C0549v;
import L0.InterfaceC0547t;
import L0.InterfaceC0548u;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import h6.l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import w1.AbstractC4549a;
import y0.AbstractC4645g;
import y0.C4660w;
import y0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Handler.Callback, InterfaceC0547t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f2574A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f2575B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f2576C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f2579F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f2580G;
    public boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f2581I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public A f2582J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f2583K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f2584L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f2585M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0464k f2586N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0458e[] f2587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0458e[] f2589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N0.j f2590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N0.l f2591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0462i f2592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O0.e f2593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0.w f2594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HandlerThread f2595i;
    public final Looper j;
    public final y0.W k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y0.V f2596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f2597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0463j f2598n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f2599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final B8.c f2600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0466m f2601q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final G f2602r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final L f2603s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0461h f2604t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f2605u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public S f2606v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public M f2607w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public y f2608x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2609y;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f2577D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f2578E = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2610z = false;

    public B(AbstractC0458e[] abstractC0458eArr, N0.j jVar, N0.l lVar, C0462i c0462i, O0.e eVar, G0.w wVar, S s3, C0461h c0461h, long j, Looper looper, B8.c cVar, C0466m c0466m) {
        this.f2601q = c0466m;
        this.f2587a = abstractC0458eArr;
        this.f2590d = jVar;
        this.f2591e = lVar;
        this.f2592f = c0462i;
        this.f2593g = eVar;
        this.f2606v = s3;
        this.f2604t = c0461h;
        this.f2605u = j;
        this.f2600p = cVar;
        this.f2597m = c0462i.f2794g;
        M mH = M.h(lVar);
        this.f2607w = mH;
        this.f2608x = new y(mH);
        this.f2589c = new AbstractC0458e[abstractC0458eArr.length];
        for (int i7 = 0; i7 < abstractC0458eArr.length; i7++) {
            AbstractC0458e abstractC0458e = abstractC0458eArr[i7];
            abstractC0458e.f2763d = i7;
            this.f2589c[i7] = abstractC0458e;
        }
        this.f2598n = new C0463j(this, cVar);
        this.f2599o = new ArrayList();
        this.f2588b = Collections.newSetFromMap(new IdentityHashMap());
        this.k = new y0.W();
        this.f2596l = new y0.V();
        jVar.f369a = eVar;
        this.f2585M = true;
        Handler handler = new Handler(looper);
        this.f2602r = new G(wVar, handler);
        this.f2603s = new L(this, wVar, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f2595i = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.j = looper2;
        this.f2594h = cVar.h(looper2, this);
    }

    public static Pair E(y0.X x3, A a3, boolean z3, int i7, boolean z7, y0.W w9, y0.V v10) {
        Pair pairI;
        Object objF;
        y0.X x7 = a3.f2571a;
        if (x3.o()) {
            return null;
        }
        y0.X x10 = x7.o() ? x3 : x7;
        try {
            pairI = x10.i(w9, v10, a3.f2572b, a3.f2573c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (x3.equals(x10)) {
            return pairI;
        }
        if (x3.b(pairI.first) != -1) {
            return (x10.g(pairI.first, v10).f39006f && x10.m(v10.f39003c, w9, 0L).f39022n == x10.b(pairI.first)) ? x3.i(w9, v10, x3.g(pairI.first, v10).f39003c, a3.f2573c) : pairI;
        }
        if (z3 && (objF = F(w9, v10, i7, z7, pairI.first, x10, x3)) != null) {
            return x3.i(w9, v10, x3.g(objF, v10).f39003c, -9223372036854775807L);
        }
        return null;
    }

    public static Object F(y0.W w9, y0.V v10, int i7, boolean z3, Object obj, y0.X x3, y0.X x7) {
        int iB = x3.b(obj);
        int iH = x3.h();
        int iD = iB;
        int iB2 = -1;
        for (int i9 = 0; i9 < iH && iB2 == -1; i9++) {
            iD = x3.d(iD, v10, w9, i7, z3);
            if (iD == -1) {
                break;
            }
            iB2 = x7.b(x3.l(iD));
        }
        if (iB2 == -1) {
            return null;
        }
        return x7.l(iB2);
    }

    public static void M(AbstractC0458e abstractC0458e, long j) {
        abstractC0458e.j = true;
        if (abstractC0458e instanceof M0.d) {
            M0.d dVar = (M0.d) abstractC0458e;
            A0.b.g(dVar.j);
            dVar.f5611z = j;
        }
    }

    public static boolean q(AbstractC0458e abstractC0458e) {
        return abstractC0458e.f2764e != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf A[PHI: r5 r6 r8
  0x00bf: PHI (r5v4 L0.v) = (r5v3 L0.v), (r5v10 L0.v) binds: [B:35:0x0093, B:37:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r6v2 long) = (r6v1 long), (r6v7 long) binds: [B:35:0x0093, B:37:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r8v3 long) = (r8v2 long), (r8v6 long) binds: [B:35:0x0093, B:37:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(boolean r31, boolean r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.B.A(boolean, boolean, boolean, boolean):void");
    }

    public final void B() {
        D d9 = this.f2602r.f2644h;
        this.f2574A = d9 != null && d9.f2616f.f2631h && this.f2610z;
    }

    public final void C(long j) {
        D d9 = this.f2602r.f2644h;
        if (d9 != null) {
            j += d9.f2623o;
        }
        this.f2583K = j;
        this.f2598n.f2797a.b(j);
        for (AbstractC0458e abstractC0458e : this.f2587a) {
            if (q(abstractC0458e)) {
                long j9 = this.f2583K;
                abstractC0458e.j = false;
                abstractC0458e.f2768i = j9;
                abstractC0458e.j(j9, false);
            }
        }
        for (D d10 = r0.f2644h; d10 != null; d10 = d10.f2620l) {
            for (N0.b bVar : (N0.b[]) d10.f2622n.f5920c) {
            }
        }
    }

    public final void D(y0.X x3, y0.X x7) {
        if (x3.o() && x7.o()) {
            return;
        }
        ArrayList arrayList = this.f2599o;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            AbstractC4549a.o(arrayList.get(size));
            throw null;
        }
    }

    public final void G(long j, long j9) {
        A0.w wVar = this.f2594h;
        wVar.f73a.removeMessages(2);
        wVar.f73a.sendEmptyMessageAtTime(2, j + j9);
    }

    public final void H(boolean z3) throws C0464k {
        C0549v c0549v = this.f2602r.f2644h.f2616f.f2624a;
        long J7 = J(c0549v, this.f2607w.f2683s, true, false);
        if (J7 != this.f2607w.f2683s) {
            M m3 = this.f2607w;
            this.f2607w = o(c0549v, J7, m3.f2669c, m3.f2670d, z3, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [L0.u, java.lang.Object] */
    public final void I(A a3) throws Throwable {
        long j;
        long j9;
        boolean z3;
        C0549v c0549v;
        long j10;
        long j11;
        long j12;
        M m3;
        int i7;
        this.f2608x.a(1);
        Pair pairE = E(this.f2607w.f2667a, a3, true, this.f2577D, this.f2578E, this.k, this.f2596l);
        if (pairE == null) {
            Pair pairH = h(this.f2607w.f2667a);
            c0549v = (C0549v) pairH.first;
            long jLongValue = ((Long) pairH.second).longValue();
            z3 = !this.f2607w.f2667a.o();
            j = jLongValue;
            j9 = -9223372036854775807L;
        } else {
            Object obj = pairE.first;
            long jLongValue2 = ((Long) pairE.second).longValue();
            long j13 = a3.f2573c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            C0549v c0549vL = this.f2602r.l(this.f2607w.f2667a, obj, jLongValue2);
            if (c0549vL.a()) {
                this.f2607w.f2667a.g(c0549vL.f38968a, this.f2596l);
                j = this.f2596l.c(c0549vL.f38969b) == c0549vL.f38970c ? this.f2596l.f39007g.f39048b : 0L;
                j9 = j13;
                c0549v = c0549vL;
                z3 = true;
            } else {
                j = jLongValue2;
                j9 = j13;
                z3 = a3.f2573c == -9223372036854775807L;
                c0549v = c0549vL;
            }
        }
        try {
            if (this.f2607w.f2667a.o()) {
                this.f2582J = a3;
            } else {
                if (pairE != null) {
                    if (c0549v.equals(this.f2607w.f2668b)) {
                        D d9 = this.f2602r.f2644h;
                        long jD = (d9 == null || !d9.f2614d || j == 0) ? j : d9.f2611a.d(j, this.f2606v);
                        if (AbstractC4645g.c(jD) == AbstractC4645g.c(this.f2607w.f2683s) && ((i7 = (m3 = this.f2607w).f2671e) == 2 || i7 == 3)) {
                            long j14 = m3.f2683s;
                            this.f2607w = o(c0549v, j14, j9, j14, z3, 2);
                            return;
                        }
                        j11 = jD;
                    } else {
                        j11 = j;
                    }
                    boolean z7 = this.f2607w.f2671e == 4;
                    G g10 = this.f2602r;
                    long J7 = J(c0549v, j11, g10.f2644h != g10.f2645i, z7);
                    boolean z10 = (j != J7) | z3;
                    try {
                        M m7 = this.f2607w;
                        y0.X x3 = m7.f2667a;
                        d0(x3, c0549v, x3, m7.f2668b, j9);
                        z3 = z10;
                        j12 = J7;
                        this.f2607w = o(c0549v, j12, j9, j12, z3, 2);
                    } catch (Throwable th) {
                        th = th;
                        z3 = z10;
                        j10 = J7;
                        this.f2607w = o(c0549v, j10, j9, j10, z3, 2);
                        throw th;
                    }
                }
                if (this.f2607w.f2671e != 1) {
                    W(4);
                }
                A(false, true, false, true);
            }
            j12 = j;
            this.f2607w = o(c0549v, j12, j9, j12, z3, 2);
        } catch (Throwable th2) {
            th = th2;
            j10 = j;
        }
    }

    /* JADX WARN: Type inference failed for: r9v7, types: [L0.u, java.lang.Object] */
    public final long J(C0549v c0549v, long j, boolean z3, boolean z7) throws C0464k {
        b0();
        this.f2575B = false;
        if (z7 || this.f2607w.f2671e == 3) {
            W(2);
        }
        G g10 = this.f2602r;
        D d9 = g10.f2644h;
        D d10 = d9;
        while (d10 != null && !c0549v.equals(d10.f2616f.f2624a)) {
            d10 = d10.f2620l;
        }
        if (z3 || d9 != d10 || (d10 != null && d10.f2623o + j < 0)) {
            AbstractC0458e[] abstractC0458eArr = this.f2587a;
            for (AbstractC0458e abstractC0458e : abstractC0458eArr) {
                d(abstractC0458e);
            }
            if (d10 != null) {
                while (g10.f2644h != d10) {
                    g10.a();
                }
                g10.k(d10);
                d10.f2623o = 0L;
                f(new boolean[abstractC0458eArr.length]);
            }
        }
        if (d10 != null) {
            g10.k(d10);
            if (!d10.f2614d) {
                d10.f2616f = d10.f2616f.b(j);
            } else if (d10.f2615e) {
                ?? r92 = d10.f2611a;
                j = r92.seekToUs(j);
                r92.n(j - this.f2597m);
            }
            C(j);
            s();
        } else {
            g10.b();
            C(j);
        }
        k(false);
        this.f2594h.c(2);
        return j;
    }

    public final void K(O o9) {
        Looper looper = o9.f2689f;
        Looper looper2 = this.j;
        A0.w wVar = this.f2594h;
        if (looper != looper2) {
            wVar.a(15, o9).b();
            return;
        }
        synchronized (o9) {
        }
        try {
            o9.f2684a.handleMessage(o9.f2687d, o9.f2688e);
            o9.b(true);
            int i7 = this.f2607w.f2671e;
            if (i7 == 3 || i7 == 2) {
                wVar.c(2);
            }
        } catch (Throwable th) {
            o9.b(true);
            throw th;
        }
    }

    public final void L(O o9) {
        Looper looper = o9.f2689f;
        if (!looper.getThread().isAlive()) {
            Log.w("TAG", "Trying to send message on a dead thread.");
            o9.b(false);
        } else {
            A0.w wVarH = this.f2600p.h(looper, null);
            wVarH.f73a.post(new A0.p(5, this, o9));
        }
    }

    public final void N(boolean z3, AtomicBoolean atomicBoolean) {
        if (this.f2579F != z3) {
            this.f2579F = z3;
            if (!z3) {
                for (AbstractC0458e abstractC0458e : this.f2587a) {
                    if (!q(abstractC0458e) && this.f2588b.remove(abstractC0458e)) {
                        abstractC0458e.r();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void O(C0476x c0476x) throws Throwable {
        this.f2608x.a(1);
        int i7 = c0476x.f2875c;
        ArrayList arrayList = c0476x.f2873a;
        L0.V v10 = c0476x.f2874b;
        if (i7 != -1) {
            this.f2582J = new A(new P(arrayList, v10), c0476x.f2875c, c0476x.f2876d);
        }
        L l9 = this.f2603s;
        ArrayList arrayList2 = (ArrayList) l9.f2658b;
        l9.i(0, arrayList2.size());
        l(l9.b(arrayList2.size(), arrayList, v10), false);
    }

    public final void P(boolean z3) {
        if (z3 == this.H) {
            return;
        }
        this.H = z3;
        M m3 = this.f2607w;
        int i7 = m3.f2671e;
        if (z3 || i7 == 4 || i7 == 1) {
            this.f2607w = m3.c(z3);
        } else {
            this.f2594h.c(2);
        }
    }

    public final void Q(boolean z3) throws C0464k {
        this.f2610z = z3;
        B();
        if (this.f2574A) {
            G g10 = this.f2602r;
            if (g10.f2645i != g10.f2644h) {
                H(true);
                k(false);
            }
        }
    }

    public final void R(int i7, int i9, boolean z3, boolean z7) {
        this.f2608x.a(z7 ? 1 : 0);
        y yVar = this.f2608x;
        yVar.f2877a = true;
        yVar.f2882f = true;
        yVar.f2883g = i9;
        this.f2607w = this.f2607w.d(i7, z3);
        this.f2575B = false;
        for (D d9 = this.f2602r.f2644h; d9 != null; d9 = d9.f2620l) {
            for (N0.b bVar : (N0.b[]) d9.f2622n.f5920c) {
            }
        }
        if (!X()) {
            b0();
            f0();
            return;
        }
        int i10 = this.f2607w.f2671e;
        A0.w wVar = this.f2594h;
        if (i10 == 3) {
            Z();
            wVar.c(2);
        } else if (i10 == 2) {
            wVar.c(2);
        }
    }

    public final void S(y0.K k) {
        C0463j c0463j = this.f2598n;
        c0463j.a(k);
        y0.K playbackParameters = c0463j.getPlaybackParameters();
        n(playbackParameters, playbackParameters.f38982a, true, true);
    }

    public final void T(int i7) throws C0464k {
        this.f2577D = i7;
        y0.X x3 = this.f2607w.f2667a;
        G g10 = this.f2602r;
        g10.f2642f = i7;
        if (!g10.n(x3)) {
            H(true);
        }
        k(false);
    }

    public final void U(boolean z3) throws C0464k {
        this.f2578E = z3;
        y0.X x3 = this.f2607w.f2667a;
        G g10 = this.f2602r;
        g10.f2643g = z3;
        if (!g10.n(x3)) {
            H(true);
        }
        k(false);
    }

    public final void V(L0.V v10) throws Throwable {
        this.f2608x.a(1);
        L l9 = this.f2603s;
        int size = ((ArrayList) l9.f2658b).size();
        if (v10.f5134b.length != size) {
            v10 = new L0.V(new Random(v10.f5133a.nextLong())).a(size);
        }
        l9.j = v10;
        l(l9.d(), false);
    }

    public final void W(int i7) {
        M m3 = this.f2607w;
        if (m3.f2671e != i7) {
            this.f2607w = m3.f(i7);
        }
    }

    public final boolean X() {
        M m3 = this.f2607w;
        return m3.f2676l && m3.f2677m == 0;
    }

    public final boolean Y(y0.X x3, C0549v c0549v) {
        if (c0549v.a() || x3.o()) {
            return false;
        }
        int i7 = x3.g(c0549v.f38968a, this.f2596l).f39003c;
        y0.W w9 = this.k;
        x3.m(i7, w9, 0L);
        return w9.a() && w9.f39018h && w9.f39015e != -9223372036854775807L;
    }

    public final void Z() {
        this.f2575B = false;
        C0463j c0463j = this.f2598n;
        c0463j.f2802f = true;
        c0463j.f2797a.c();
        for (AbstractC0458e abstractC0458e : this.f2587a) {
            if (q(abstractC0458e)) {
                A0.b.g(abstractC0458e.f2764e == 1);
                abstractC0458e.f2764e = 2;
                abstractC0458e.l();
            }
        }
    }

    @Override // L0.InterfaceC0547t
    public final void a(L0.U u10) {
        this.f2594h.a(9, (InterfaceC0548u) u10).b();
    }

    public final void a0(boolean z3, boolean z7) {
        A(z3 || !this.f2579F, false, true, false);
        this.f2608x.a(z7 ? 1 : 0);
        this.f2592f.b(true);
        W(1);
    }

    public final void b(C0476x c0476x, int i7) throws Throwable {
        this.f2608x.a(1);
        L l9 = this.f2603s;
        if (i7 == -1) {
            i7 = ((ArrayList) l9.f2658b).size();
        }
        l(l9.b(i7, c0476x.f2873a, c0476x.f2874b), false);
    }

    public final void b0() {
        int i7;
        C0463j c0463j = this.f2598n;
        c0463j.f2802f = false;
        W w9 = c0463j.f2797a;
        if (w9.f2734c) {
            w9.b(w9.getPositionUs());
            w9.f2734c = false;
        }
        for (AbstractC0458e abstractC0458e : this.f2587a) {
            if (q(abstractC0458e) && (i7 = abstractC0458e.f2764e) == 2) {
                A0.b.g(i7 == 2);
                abstractC0458e.f2764e = 1;
                abstractC0458e.m();
            }
        }
    }

    @Override // L0.InterfaceC0547t
    public final void c(InterfaceC0548u interfaceC0548u) {
        this.f2594h.a(8, interfaceC0548u).b();
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [L0.U, java.lang.Object] */
    public final void c0() {
        D d9 = this.f2602r.j;
        boolean z3 = this.f2576C || (d9 != null && d9.f2611a.isLoading());
        M m3 = this.f2607w;
        if (z3 != m3.f2673g) {
            this.f2607w = new M(m3.f2667a, m3.f2668b, m3.f2669c, m3.f2670d, m3.f2671e, m3.f2672f, z3, m3.f2674h, m3.f2675i, m3.j, m3.k, m3.f2676l, m3.f2677m, m3.f2678n, m3.f2681q, m3.f2682r, m3.f2683s, m3.f2679o, m3.f2680p);
        }
    }

    public final void d(AbstractC0458e abstractC0458e) {
        if (q(abstractC0458e)) {
            C0463j c0463j = this.f2598n;
            if (abstractC0458e == c0463j.f2799c) {
                c0463j.f2800d = null;
                c0463j.f2799c = null;
                c0463j.f2801e = true;
            }
            int i7 = abstractC0458e.f2764e;
            if (i7 == 2) {
                A0.b.g(i7 == 2);
                abstractC0458e.f2764e = 1;
                abstractC0458e.m();
            }
            A0.b.g(abstractC0458e.f2764e == 1);
            abstractC0458e.f2761b.c();
            abstractC0458e.f2764e = 0;
            abstractC0458e.f2765f = null;
            abstractC0458e.f2766g = null;
            abstractC0458e.j = false;
            abstractC0458e.h();
            this.f2581I--;
        }
    }

    public final void d0(y0.X x3, C0549v c0549v, y0.X x7, C0549v c0549v2, long j) {
        if (x3.o() || !Y(x3, c0549v)) {
            C0463j c0463j = this.f2598n;
            float f5 = c0463j.getPlaybackParameters().f38982a;
            y0.K k = this.f2607w.f2678n;
            if (f5 != k.f38982a) {
                c0463j.a(k);
                return;
            }
            return;
        }
        Object obj = c0549v.f38968a;
        y0.V v10 = this.f2596l;
        int i7 = x3.g(obj, v10).f39003c;
        y0.W w9 = this.k;
        x3.m(i7, w9, 0L);
        C4660w c4660w = w9.j;
        int i9 = A0.A.f7a;
        C0461h c0461h = this.f2604t;
        c0461h.getClass();
        long j9 = c4660w.f39213a;
        UUID uuid = AbstractC4645g.f39107a;
        c0461h.f2778d = A0.A.v(j9);
        c0461h.f2781g = A0.A.v(c4660w.f39214b);
        c0461h.f2782h = A0.A.v(c4660w.f39215c);
        float f10 = c4660w.f39216d;
        if (f10 == -3.4028235E38f) {
            f10 = 0.97f;
        }
        c0461h.k = f10;
        float f11 = c4660w.f39217e;
        if (f11 == -3.4028235E38f) {
            f11 = 1.03f;
        }
        c0461h.j = f11;
        c0461h.a();
        if (j != -9223372036854775807L) {
            c0461h.f2779e = g(x3, obj, j);
            c0461h.a();
            return;
        }
        if (A0.A.a(!x7.o() ? x7.m(x7.g(c0549v2.f38968a, v10).f39003c, w9, 0L).f39011a : null, w9.f39011a)) {
            return;
        }
        c0461h.f2779e = -9223372036854775807L;
        c0461h.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Type inference failed for: r1v37, types: [L0.U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [L0.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v52, types: [L0.U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v24, types: [L0.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [L0.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v50, types: [L0.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v13, types: [L0.U, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() throws F0.C0464k {
        /*
            Method dump skipped, instruction units count: 1641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.B.e():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void e0(N0.l lVar) {
        N0.b[] bVarArr = (N0.b[]) lVar.f5920c;
        C0462i c0462i = this.f2592f;
        int iMax = c0462i.f2793f;
        if (iMax == -1) {
            int i7 = 0;
            int i9 = 0;
            while (true) {
                AbstractC0458e[] abstractC0458eArr = this.f2587a;
                int length = abstractC0458eArr.length;
                int i10 = com.mbridge.msdk.playercommon.exoplayer2.C.DEFAULT_VIDEO_BUFFER_SIZE;
                if (i7 < length) {
                    if (bVarArr[i7] != null) {
                        switch (abstractC0458eArr[i7].f2760a) {
                            case 0:
                                i10 = 144310272;
                                i9 += i10;
                                break;
                            case 1:
                                i9 += i10;
                                break;
                            case 2:
                                i10 = 131072000;
                                i9 += i10;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i10 = 131072;
                                i9 += i10;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i7++;
                } else {
                    iMax = Math.max(com.mbridge.msdk.playercommon.exoplayer2.C.DEFAULT_VIDEO_BUFFER_SIZE, i9);
                }
            }
        }
        c0462i.f2795h = iMax;
        c0462i.f2788a.b(iMax);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(boolean[] r24) throws F0.C0464k {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.B.f(boolean[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Type inference failed for: r1v25, types: [L0.u, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0() {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.B.f0():void");
    }

    public final long g(y0.X x3, Object obj, long j) {
        y0.V v10 = this.f2596l;
        int i7 = x3.g(obj, v10).f39003c;
        y0.W w9 = this.k;
        x3.m(i7, w9, 0L);
        if (w9.f39015e == -9223372036854775807L || !w9.a() || !w9.f39018h) {
            return -9223372036854775807L;
        }
        long j9 = w9.f39016f;
        int i9 = A0.A.f7a;
        long jCurrentTimeMillis = (j9 == -9223372036854775807L ? System.currentTimeMillis() : j9 + SystemClock.elapsedRealtime()) - w9.f39015e;
        UUID uuid = AbstractC4645g.f39107a;
        return A0.A.v(jCurrentTimeMillis) - (j + v10.f39005e);
    }

    public final synchronized void g0(C0474v c0474v, long j) {
        this.f2600p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z3 = false;
        while (!((Boolean) c0474v.get()).booleanValue() && j > 0) {
            try {
                this.f2600p.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z3 = true;
            }
            this.f2600p.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
    }

    public final Pair h(y0.X x3) {
        if (x3.o()) {
            return Pair.create(M.f2666t, 0L);
        }
        Pair pairI = x3.i(this.k, this.f2596l, x3.a(this.f2578E), -9223372036854775807L);
        C0549v c0549vL = this.f2602r.l(x3, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (c0549vL.a()) {
            Object obj = c0549vL.f38968a;
            y0.V v10 = this.f2596l;
            x3.g(obj, v10);
            jLongValue = c0549vL.f38970c == v10.c(c0549vL.f38969b) ? v10.f39007g.f39048b : 0L;
        }
        return Pair.create(c0549vL, Long.valueOf(jLongValue));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i7;
        D d9;
        try {
            switch (message.what) {
                case 0:
                    w();
                    break;
                case 1:
                    R(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    e();
                    break;
                case 3:
                    I((A) message.obj);
                    break;
                case 4:
                    S((y0.K) message.obj);
                    break;
                case 5:
                    this.f2606v = (S) message.obj;
                    break;
                case 6:
                    a0(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    m((InterfaceC0548u) message.obj);
                    break;
                case 9:
                    i((InterfaceC0548u) message.obj);
                    break;
                case 10:
                    z();
                    break;
                case 11:
                    T(message.arg1);
                    break;
                case 12:
                    U(message.arg1 != 0);
                    break;
                case 13:
                    N(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    O o9 = (O) message.obj;
                    o9.getClass();
                    K(o9);
                    break;
                case 15:
                    L((O) message.obj);
                    break;
                case 16:
                    y0.K k = (y0.K) message.obj;
                    n(k, k.f38982a, true, false);
                    break;
                case 17:
                    O((C0476x) message.obj);
                    break;
                case 18:
                    b((C0476x) message.obj, message.arg1);
                    break;
                case 19:
                    AbstractC4549a.o(message.obj);
                    v();
                    throw null;
                case 20:
                    y(message.arg1, message.arg2, (L0.V) message.obj);
                    break;
                case 21:
                    V((L0.V) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    Q(message.arg1 != 0);
                    break;
                case 24:
                    P(message.arg1 == 1);
                    break;
                case 25:
                    H(true);
                    break;
                default:
                    return false;
            }
        } catch (C0.k e2) {
            j(e2, e2.f677a);
        } catch (C0464k e10) {
            e = e10;
            if (e.f2803c == 1 && (d9 = this.f2602r.f2645i) != null) {
                e = e.a(d9.f2616f.f2624a);
            }
            if (e.f2809i && this.f2586N == null) {
                A0.b.s("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f2586N = e;
                A0.w wVar = this.f2594h;
                A0.v vVarA = wVar.a(25, e);
                wVar.getClass();
                Message message2 = vVarA.f71a;
                message2.getClass();
                wVar.f73a.sendMessageAtFrontOfQueue(message2);
                vVarA.a();
            } else {
                C0464k c0464k = this.f2586N;
                if (c0464k != null) {
                    c0464k.addSuppressed(e);
                    e = this.f2586N;
                }
                A0.b.j("ExoPlayerImplInternal", "Playback error", e);
                a0(true, false);
                this.f2607w = this.f2607w.e(e);
            }
        } catch (I0.b e11) {
            j(e11, e11.f3881a);
        } catch (RuntimeException e12) {
            C0464k c0464k2 = new C0464k(2, ((e12 instanceof IllegalStateException) || (e12 instanceof IllegalArgumentException)) ? 1004 : 1000, e12);
            A0.b.j("ExoPlayerImplInternal", "Playback error", c0464k2);
            a0(true, false);
            this.f2607w = this.f2607w.e(c0464k2);
        } catch (y0.H e13) {
            boolean z3 = e13.f38976a;
            int i9 = e13.f38977b;
            if (i9 == 1) {
                i7 = z3 ? 3001 : AuthApiStatusCodes.AUTH_API_SERVER_ERROR;
            } else {
                if (i9 == 4) {
                    i7 = z3 ? 3002 : AuthApiStatusCodes.AUTH_TOKEN_ERROR;
                }
                j(e13, i);
            }
            i = i7;
            j(e13, i);
        } catch (IOException e14) {
            j(e14, 2000);
        }
        t();
        return true;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [L0.U, java.lang.Object] */
    public final void i(InterfaceC0548u interfaceC0548u) {
        D d9 = this.f2602r.j;
        if (d9 == null || d9.f2611a != interfaceC0548u) {
            return;
        }
        long j = this.f2583K;
        if (d9 != null) {
            A0.b.g(d9.f2620l == null);
            if (d9.f2614d) {
                d9.f2611a.reevaluateBuffer(j - d9.f2623o);
            }
        }
        s();
    }

    public final void j(IOException iOException, int i7) {
        C0464k c0464k = new C0464k(0, i7, iOException);
        D d9 = this.f2602r.f2644h;
        if (d9 != null) {
            c0464k = c0464k.a(d9.f2616f.f2624a);
        }
        A0.b.j("ExoPlayerImplInternal", "Playback error", c0464k);
        a0(false, false);
        this.f2607w = this.f2607w.e(c0464k);
    }

    public final void k(boolean z3) {
        D d9 = this.f2602r.j;
        C0549v c0549v = d9 == null ? this.f2607w.f2668b : d9.f2616f.f2624a;
        boolean zEquals = this.f2607w.k.equals(c0549v);
        if (!zEquals) {
            this.f2607w = this.f2607w.a(c0549v);
        }
        M m3 = this.f2607w;
        m3.f2681q = d9 == null ? m3.f2683s : d9.d();
        M m7 = this.f2607w;
        long j = m7.f2681q;
        D d10 = this.f2602r.j;
        m7.f2682r = d10 != null ? Math.max(0L, j - (this.f2583K - d10.f2623o)) : 0L;
        if ((!zEquals || z3) && d9 != null && d9.f2614d) {
            e0(d9.f2622n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02d0 A[Catch: all -> 0x02d5, TryCatch #1 {all -> 0x02d5, blocks: (B:160:0x02ca, B:162:0x02d0, B:167:0x02dc, B:169:0x02e7, B:171:0x02ed, B:173:0x02f7, B:174:0x0304, B:175:0x0307, B:179:0x0312), top: B:241:0x0268 }] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [F0.A] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r37v0, types: [F0.B] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(y0.X r38, boolean r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.B.l(y0.X, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [L0.u, java.lang.Object] */
    public final void m(InterfaceC0548u interfaceC0548u) throws C0464k {
        G g10 = this.f2602r;
        D d9 = g10.j;
        if (d9 == null || d9.f2611a != interfaceC0548u) {
            return;
        }
        float f5 = this.f2598n.getPlaybackParameters().f38982a;
        y0.X x3 = this.f2607w.f2667a;
        d9.f2614d = true;
        d9.f2621m = d9.f2611a.getTrackGroups();
        N0.l lVarG = d9.g(f5, x3);
        E e2 = d9.f2616f;
        long j = e2.f2628e;
        long j9 = e2.f2625b;
        long jA = d9.a(lVarG, (j == -9223372036854775807L || j9 < j) ? j9 : Math.max(0L, j - 1), false, new boolean[d9.f2619i.length]);
        long j10 = d9.f2623o;
        E e10 = d9.f2616f;
        d9.f2623o = (e10.f2625b - jA) + j10;
        d9.f2616f = e10.b(jA);
        e0(d9.f2622n);
        if (d9 == g10.f2644h) {
            C(d9.f2616f.f2625b);
            f(new boolean[this.f2587a.length]);
            M m3 = this.f2607w;
            C0549v c0549v = m3.f2668b;
            long j11 = d9.f2616f.f2625b;
            this.f2607w = o(c0549v, j11, m3.f2669c, j11, false, 5);
        }
        s();
    }

    public final void n(y0.K k, float f5, boolean z3, boolean z7) {
        int i7;
        B b8 = this;
        if (z3) {
            if (z7) {
                b8.f2608x.a(1);
            }
            M m3 = b8.f2607w;
            b8 = this;
            b8.f2607w = new M(m3.f2667a, m3.f2668b, m3.f2669c, m3.f2670d, m3.f2671e, m3.f2672f, m3.f2673g, m3.f2674h, m3.f2675i, m3.j, m3.k, m3.f2676l, m3.f2677m, k, m3.f2681q, m3.f2682r, m3.f2683s, m3.f2679o, m3.f2680p);
        }
        float f10 = k.f38982a;
        D d9 = b8.f2602r.f2644h;
        while (true) {
            i7 = 0;
            if (d9 == null) {
                break;
            }
            N0.b[] bVarArr = (N0.b[]) d9.f2622n.f5920c;
            int length = bVarArr.length;
            while (i7 < length) {
                N0.b bVar = bVarArr[i7];
                i7++;
            }
            d9 = d9.f2620l;
        }
        AbstractC0458e[] abstractC0458eArr = b8.f2587a;
        int length2 = abstractC0458eArr.length;
        while (i7 < length2) {
            AbstractC0458e abstractC0458e = abstractC0458eArr[i7];
            if (abstractC0458e != null) {
                abstractC0458e.s(f5, k.f38982a);
            }
            i7++;
        }
    }

    public final M o(C0549v c0549v, long j, long j9, long j10, boolean z3, int i7) {
        Z z7;
        N0.l lVar;
        List list;
        l0 l0VarF;
        int i9;
        this.f2585M = (!this.f2585M && j == this.f2607w.f2683s && c0549v.equals(this.f2607w.f2668b)) ? false : true;
        B();
        M m3 = this.f2607w;
        Z z10 = m3.f2674h;
        N0.l lVar2 = m3.f2675i;
        List list2 = m3.j;
        if (this.f2603s.f2657a) {
            D d9 = this.f2602r.f2644h;
            Z z11 = d9 == null ? Z.f39030d : d9.f2621m;
            N0.l lVar3 = d9 == null ? this.f2591e : d9.f2622n;
            N0.b[] bVarArr = (N0.b[]) lVar3.f5920c;
            h6.H h9 = new h6.H();
            int length = bVarArr.length;
            int i10 = 0;
            boolean z12 = false;
            while (i10 < length) {
                N0.b bVar = bVarArr[i10];
                if (bVar == null) {
                    i9 = 1;
                } else {
                    y0.F f5 = bVar.f5852d[0].j;
                    if (f5 == null) {
                        h9.a(new y0.F(new y0.E[0]));
                        i9 = 1;
                    } else {
                        h9.a(f5);
                        i9 = 1;
                        z12 = true;
                    }
                }
                i10 += i9;
            }
            if (z12) {
                l0VarF = h9.f();
            } else {
                h6.I i11 = h6.M.f32673b;
                l0VarF = l0.f32726e;
            }
            if (d9 != null) {
                E e2 = d9.f2616f;
                if (e2.f2626c != j9) {
                    d9.f2616f = e2.a(j9);
                }
            }
            list = l0VarF;
            z7 = z11;
            lVar = lVar3;
        } else if (c0549v.equals(m3.f2668b)) {
            z7 = z10;
            lVar = lVar2;
            list = list2;
        } else {
            Z z13 = Z.f39030d;
            N0.l lVar4 = this.f2591e;
            h6.I i12 = h6.M.f32673b;
            z7 = z13;
            lVar = lVar4;
            list = l0.f32726e;
        }
        if (z3) {
            y yVar = this.f2608x;
            if (!yVar.f2880d || yVar.f2881e == 5) {
                yVar.f2877a = true;
                yVar.f2880d = true;
                yVar.f2881e = i7;
            } else {
                A0.b.e(i7 == 5);
            }
        }
        M m7 = this.f2607w;
        long j11 = m7.f2681q;
        D d10 = this.f2602r.j;
        return m7.b(c0549v, j, j9, j10, d10 == null ? 0L : Math.max(0L, j11 - (this.f2583K - d10.f2623o)), z7, lVar, list);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [L0.U, java.lang.Object] */
    public final boolean p() {
        D d9 = this.f2602r.j;
        if (d9 == null) {
            return false;
        }
        return (!d9.f2614d ? 0L : d9.f2611a.getNextLoadPositionUs()) != Long.MIN_VALUE;
    }

    public final boolean r() {
        D d9 = this.f2602r.f2644h;
        long j = d9.f2616f.f2628e;
        return d9.f2614d && (j == -9223372036854775807L || this.f2607w.f2683s < j || !X());
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [L0.U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [L0.U, java.lang.Object] */
    public final void s() {
        int i7;
        boolean z3;
        boolean zP = p();
        G g10 = this.f2602r;
        if (zP) {
            D d9 = g10.j;
            long nextLoadPositionUs = !d9.f2614d ? 0L : d9.f2611a.getNextLoadPositionUs();
            D d10 = this.f2602r.j;
            long jMax = d10 != null ? Math.max(0L, nextLoadPositionUs - (this.f2583K - d10.f2623o)) : 0L;
            float f5 = this.f2598n.getPlaybackParameters().f38982a;
            C0462i c0462i = this.f2592f;
            O0.c cVar = c0462i.f2788a;
            synchronized (cVar) {
                i7 = cVar.f6005e * cVar.f6002b;
            }
            boolean z7 = i7 >= c0462i.f2795h;
            long j = c0462i.f2790c;
            long jMin = c0462i.f2789b;
            if (f5 > 1.0f) {
                jMin = Math.min(A0.A.n(jMin, f5), j);
            }
            if (jMax < Math.max(jMin, 500000L)) {
                c0462i.f2796i = !z7;
                if (z7 && jMax < 500000) {
                    Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                }
            } else if (jMax >= j || z7) {
                c0462i.f2796i = false;
            }
            z3 = c0462i.f2796i;
        } else {
            z3 = false;
        }
        this.f2576C = z3;
        if (z3) {
            D d11 = g10.j;
            long j9 = this.f2583K;
            A0.b.g(d11.f2620l == null);
            d11.f2611a.continueLoading(j9 - d11.f2623o);
        }
        c0();
    }

    public final void t() {
        y yVar = this.f2608x;
        M m3 = this.f2607w;
        boolean z3 = yVar.f2877a | (yVar.f2878b != m3);
        yVar.f2877a = z3;
        yVar.f2878b = m3;
        if (z3) {
            C0473u c0473u = this.f2601q.f2826b;
            c0473u.f2850e.f73a.post(new A0.p(4, c0473u, yVar));
            this.f2608x = new y(this.f2607w);
        }
    }

    public final void u() throws Throwable {
        l(this.f2603s.d(), true);
    }

    public final void v() {
        this.f2608x.a(1);
        throw null;
    }

    public final void w() {
        this.f2608x.a(1);
        int i7 = 0;
        A(false, false, false, true);
        this.f2592f.b(false);
        W(this.f2607w.f2667a.o() ? 4 : 2);
        O0.e eVar = this.f2593g;
        eVar.getClass();
        L l9 = this.f2603s;
        A0.b.g(!l9.f2657a);
        l9.k = eVar;
        while (true) {
            ArrayList arrayList = (ArrayList) l9.f2658b;
            if (i7 >= arrayList.size()) {
                l9.f2657a = true;
                this.f2594h.c(2);
                return;
            } else {
                K k = (K) arrayList.get(i7);
                l9.g(k);
                ((HashSet) l9.f2665i).add(k);
                i7++;
            }
        }
    }

    public final void x() {
        A(true, false, true, false);
        this.f2592f.b(true);
        W(1);
        this.f2595i.quit();
        synchronized (this) {
            this.f2609y = true;
            notifyAll();
        }
    }

    public final void y(int i7, int i9, L0.V v10) throws Throwable {
        this.f2608x.a(1);
        L l9 = this.f2603s;
        l9.getClass();
        A0.b.e(i7 >= 0 && i7 <= i9 && i9 <= ((ArrayList) l9.f2658b).size());
        l9.j = v10;
        l9.i(i7, i9);
        l(l9.d(), false);
    }

    public final void z() throws C0464k {
        float f5 = this.f2598n.getPlaybackParameters().f38982a;
        G g10 = this.f2602r;
        D d9 = g10.f2644h;
        D d10 = g10.f2645i;
        boolean z3 = true;
        for (D d11 = d9; d11 != null && d11.f2614d; d11 = d11.f2620l) {
            N0.l lVarG = d11.g(f5, this.f2607w.f2667a);
            N0.l lVar = d11.f2622n;
            if (lVar != null) {
                int length = ((N0.b[]) lVar.f5920c).length;
                N0.b[] bVarArr = (N0.b[]) lVarG.f5920c;
                if (length == bVarArr.length) {
                    for (int i7 = 0; i7 < bVarArr.length; i7++) {
                        if (lVarG.a(lVar, i7)) {
                        }
                    }
                    if (d11 == d10) {
                        z3 = false;
                    }
                }
            }
            if (z3) {
                G g11 = this.f2602r;
                D d12 = g11.f2644h;
                boolean zK = g11.k(d12);
                boolean[] zArr = new boolean[this.f2587a.length];
                long jA = d12.a(lVarG, this.f2607w.f2683s, zK, zArr);
                M m3 = this.f2607w;
                boolean z7 = (m3.f2671e == 4 || jA == m3.f2683s) ? false : true;
                M m7 = this.f2607w;
                this.f2607w = o(m7.f2668b, jA, m7.f2669c, m7.f2670d, z7, 5);
                if (z7) {
                    C(jA);
                }
                boolean[] zArr2 = new boolean[this.f2587a.length];
                int i9 = 0;
                while (true) {
                    AbstractC0458e[] abstractC0458eArr = this.f2587a;
                    if (i9 >= abstractC0458eArr.length) {
                        break;
                    }
                    AbstractC0458e abstractC0458e = abstractC0458eArr[i9];
                    boolean zQ = q(abstractC0458e);
                    zArr2[i9] = zQ;
                    L0.T t10 = d12.f2613c[i9];
                    if (zQ) {
                        if (t10 != abstractC0458e.f2765f) {
                            d(abstractC0458e);
                        } else if (zArr[i9]) {
                            long j = this.f2583K;
                            abstractC0458e.j = false;
                            abstractC0458e.f2768i = j;
                            abstractC0458e.j(j, false);
                        }
                    }
                    i9++;
                }
                f(zArr2);
            } else {
                this.f2602r.k(d11);
                if (d11.f2614d) {
                    d11.a(lVarG, Math.max(d11.f2616f.f2625b, this.f2583K - d11.f2623o), false, new boolean[d11.f2619i.length]);
                }
            }
            k(true);
            if (this.f2607w.f2671e != 4) {
                s();
                f0();
                this.f2594h.c(2);
                return;
            }
            return;
        }
    }
}
