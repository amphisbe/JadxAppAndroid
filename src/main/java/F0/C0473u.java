package F0;

import L0.AbstractC0529a;
import L0.C0539k;
import L0.C0549v;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.SparseBooleanArray;
import h6.l0;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import ka.C3829x;
import m.AbstractC3879d;
import y0.AbstractC4638A;
import y0.AbstractC4645g;
import y0.AbstractC4653o;
import y0.C4651m;
import y0.C4663z;
import y0.Z;
import y0.g0;

/* JADX INFO: renamed from: F0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0473u extends B.L {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f2845A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f2846B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N0.l f2847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0.L f2848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N0.j f2849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0.w f2850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0466m f2851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B f2852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0.n f2853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArraySet f2854i;
    public final y0.V j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0539k f2856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final G0.w f2857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Looper f2858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final O0.e f2859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final B8.c f2860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2862s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2863t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2864u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public L0.V f2865v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public y0.L f2866w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public y0.C f2867x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public y0.C f2868y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public M f2869z;

    static {
        AbstractC4638A.a("media3.exoplayer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0473u(AbstractC0458e[] abstractC0458eArr, N0.j jVar, C0539k c0539k, C0462i c0462i, O0.e eVar, G0.w wVar, boolean z3, S s3, C0461h c0461h, long j, B8.c cVar, Looper looper, V v10, y0.L l9) {
        super(9);
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = A0.A.f11e;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(36, hexString), str), "Init ", hexString, " [AndroidXMedia/1.0.0-alpha] [", str);
        sbB.append("]");
        Log.i("ExoPlayerImpl", sbB.toString());
        A0.b.g(abstractC0458eArr.length > 0);
        jVar.getClass();
        this.f2849d = jVar;
        this.f2856m = c0539k;
        this.f2859p = eVar;
        this.f2857n = wVar;
        this.f2855l = z3;
        this.f2858o = looper;
        this.f2860q = cVar;
        this.f2853h = new A0.n(looper, cVar, new r(v10, 1));
        this.f2854i = new CopyOnWriteArraySet();
        this.k = new ArrayList();
        this.f2865v = new L0.V();
        N0.l lVar = new N0.l(new Q[abstractC0458eArr.length], new N0.b[abstractC0458eArr.length], g0.f39109b, (N0.l) null);
        this.f2847b = lVar;
        this.j = new y0.V();
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30};
        int i7 = 0;
        for (int i9 = 12; i7 < i9; i9 = 12) {
            int i10 = iArr[i7];
            A0.b.g(!false);
            sparseBooleanArray.append(i10, true);
            i7++;
        }
        A0.b.g(!false);
        sparseBooleanArray.append(29, true);
        C4651m c4651m = l9.f38985a;
        for (int i11 = 0; i11 < c4651m.f39132a.size(); i11++) {
            int iA = c4651m.a(i11);
            A0.b.g(!false);
            sparseBooleanArray.append(iA, true);
        }
        A0.b.g(!false);
        y0.L l10 = new y0.L(new C4651m(sparseBooleanArray));
        this.f2848c = l10;
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        int i12 = 0;
        while (true) {
            C4651m c4651m2 = l10.f38985a;
            if (i12 >= c4651m2.f39132a.size()) {
                break;
            }
            int iA2 = c4651m2.a(i12);
            A0.b.g(!false);
            sparseBooleanArray2.append(iA2, true);
            i12++;
        }
        A0.b.g(!false);
        sparseBooleanArray2.append(4, true);
        A0.b.g(!false);
        sparseBooleanArray2.append(10, true);
        A0.b.g(!false);
        this.f2866w = new y0.L(new C4651m(sparseBooleanArray2));
        y0.C c5 = y0.C.f38937G;
        this.f2867x = c5;
        this.f2868y = c5;
        this.f2845A = -1;
        this.f2850e = cVar.h(looper, null);
        C0466m c0466m = new C0466m(this, 2);
        this.f2851f = c0466m;
        this.f2869z = M.h(lVar);
        if (wVar != null) {
            wVar.setPlayer(v10, looper);
            A0.n nVar = this.f2853h;
            if (!nVar.f50g) {
                nVar.f47d.add(new A0.m(wVar));
            }
            Handler handler = new Handler(looper);
            eVar.getClass();
            V6.c cVar2 = eVar.f6018b;
            cVar2.getClass();
            CopyOnWriteArrayList<O0.b> copyOnWriteArrayList = (CopyOnWriteArrayList) cVar2.f7952b;
            for (O0.b bVar : copyOnWriteArrayList) {
                if (bVar.f5999b == wVar) {
                    bVar.f6000c = true;
                    copyOnWriteArrayList.remove(bVar);
                }
            }
            copyOnWriteArrayList.add(new O0.b(wVar, handler));
        }
        this.f2852g = new B(abstractC0458eArr, jVar, lVar, c0462i, eVar, wVar, s3, c0461h, j, looper, cVar, c0466m);
    }

    public static long G0(M m3) {
        y0.W w9 = new y0.W();
        y0.V v10 = new y0.V();
        m3.f2667a.g(m3.f2668b.f38968a, v10);
        long j = m3.f2669c;
        if (j != -9223372036854775807L) {
            return v10.f39005e + j;
        }
        return m3.f2667a.m(v10.f39003c, w9, 0L).f39020l;
    }

    public static boolean H0(M m3) {
        return m3.f2671e == 3 && m3.f2676l && m3.f2677m == 0;
    }

    public final y0.C D0() {
        y0.X x3 = this.f2869z.f2667a;
        C4663z c4663z = x3.o() ? null : x3.m(h0(), (y0.W) this.f369a, 0L).f39013c;
        if (c4663z == null) {
            return this.f2868y;
        }
        y0.B bA = this.f2868y.a();
        y0.C c5 = c4663z.f39225d;
        if (c5 != null) {
            CharSequence charSequence = c5.f38944a;
            if (charSequence != null) {
                bA.f38913a = charSequence;
            }
            CharSequence charSequence2 = c5.f38945b;
            if (charSequence2 != null) {
                bA.f38914b = charSequence2;
            }
            CharSequence charSequence3 = c5.f38946c;
            if (charSequence3 != null) {
                bA.f38915c = charSequence3;
            }
            CharSequence charSequence4 = c5.f38947d;
            if (charSequence4 != null) {
                bA.f38916d = charSequence4;
            }
            CharSequence charSequence5 = c5.f38948e;
            if (charSequence5 != null) {
                bA.f38917e = charSequence5;
            }
            CharSequence charSequence6 = c5.f38949f;
            if (charSequence6 != null) {
                bA.f38918f = charSequence6;
            }
            CharSequence charSequence7 = c5.f38950g;
            if (charSequence7 != null) {
                bA.f38919g = charSequence7;
            }
            Uri uri = c5.f38951h;
            if (uri != null) {
                bA.f38920h = uri;
            }
            y0.Q q10 = c5.f38952i;
            if (q10 != null) {
                bA.f38921i = q10;
            }
            y0.Q q11 = c5.j;
            if (q11 != null) {
                bA.j = q11;
            }
            byte[] bArr = c5.k;
            if (bArr != null) {
                bA.k = (byte[]) bArr.clone();
                bA.f38922l = c5.f38953l;
            }
            Uri uri2 = c5.f38954m;
            if (uri2 != null) {
                bA.f38923m = uri2;
            }
            Integer num = c5.f38955n;
            if (num != null) {
                bA.f38924n = num;
            }
            Integer num2 = c5.f38956o;
            if (num2 != null) {
                bA.f38925o = num2;
            }
            Integer num3 = c5.f38957p;
            if (num3 != null) {
                bA.f38926p = num3;
            }
            Boolean bool = c5.f38958q;
            if (bool != null) {
                bA.f38927q = bool;
            }
            Integer num4 = c5.f38959r;
            if (num4 != null) {
                bA.f38928r = num4;
            }
            Integer num5 = c5.f38960s;
            if (num5 != null) {
                bA.f38928r = num5;
            }
            Integer num6 = c5.f38961t;
            if (num6 != null) {
                bA.f38929s = num6;
            }
            Integer num7 = c5.f38962u;
            if (num7 != null) {
                bA.f38930t = num7;
            }
            Integer num8 = c5.f38963v;
            if (num8 != null) {
                bA.f38931u = num8;
            }
            Integer num9 = c5.f38964w;
            if (num9 != null) {
                bA.f38932v = num9;
            }
            Integer num10 = c5.f38965x;
            if (num10 != null) {
                bA.f38933w = num10;
            }
            CharSequence charSequence8 = c5.f38966y;
            if (charSequence8 != null) {
                bA.f38934x = charSequence8;
            }
            CharSequence charSequence9 = c5.f38967z;
            if (charSequence9 != null) {
                bA.f38935y = charSequence9;
            }
            CharSequence charSequence10 = c5.f38938A;
            if (charSequence10 != null) {
                bA.f38936z = charSequence10;
            }
            Integer num11 = c5.f38939B;
            if (num11 != null) {
                bA.f38908A = num11;
            }
            Integer num12 = c5.f38940C;
            if (num12 != null) {
                bA.f38909B = num12;
            }
            CharSequence charSequence11 = c5.f38941D;
            if (charSequence11 != null) {
                bA.f38910C = charSequence11;
            }
            CharSequence charSequence12 = c5.f38942E;
            if (charSequence12 != null) {
                bA.f38911D = charSequence12;
            }
            Bundle bundle = c5.f38943F;
            if (bundle != null) {
                bA.f38912E = bundle;
            }
        }
        return new y0.C(bA);
    }

    public final long E0(M m3) {
        if (m3.f2667a.o()) {
            long j = this.f2846B;
            UUID uuid = AbstractC4645g.f39107a;
            return A0.A.v(j);
        }
        if (m3.f2668b.a()) {
            return m3.f2683s;
        }
        y0.X x3 = m3.f2667a;
        C0549v c0549v = m3.f2668b;
        long j9 = m3.f2683s;
        Object obj = c0549v.f38968a;
        y0.V v10 = this.j;
        x3.g(obj, v10);
        return j9 + v10.f39005e;
    }

    public final Pair F0(y0.X x3, int i7, long j) {
        if (x3.o()) {
            this.f2845A = i7;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f2846B = j;
            return null;
        }
        if (i7 == -1 || i7 >= x3.n()) {
            i7 = x3.a(false);
            j = AbstractC4645g.c(x3.m(i7, (y0.W) this.f369a, 0L).f39020l);
        }
        int i9 = i7;
        UUID uuid = AbstractC4645g.f39107a;
        return x3.i((y0.W) this.f369a, this.j, i9, A0.A.v(j));
    }

    public final M I0(M m3, y0.X x3, Pair pair) {
        List list;
        A0.b.e(x3.o() || pair != null);
        y0.X x7 = m3.f2667a;
        M mG = m3.g(x3);
        if (x3.o()) {
            C0549v c0549v = M.f2666t;
            long j = this.f2846B;
            UUID uuid = AbstractC4645g.f39107a;
            long jV = A0.A.v(j);
            Z z3 = Z.f39030d;
            N0.l lVar = this.f2847b;
            h6.I i7 = h6.M.f32673b;
            M mA = mG.b(c0549v, jV, jV, jV, 0L, z3, lVar, l0.f32726e).a(c0549v);
            mA.f2681q = mA.f2683s;
            return mA;
        }
        Object obj = mG.f2668b.f38968a;
        int i9 = A0.A.f7a;
        boolean zEquals = obj.equals(pair.first);
        C0549v c0549v2 = !zEquals ? new C0549v(pair.first) : mG.f2668b;
        long jLongValue = ((Long) pair.second).longValue();
        long contentPosition = getContentPosition();
        UUID uuid2 = AbstractC4645g.f39107a;
        long jV2 = A0.A.v(contentPosition);
        if (!x7.o()) {
            jV2 -= x7.g(obj, this.j).f39005e;
        }
        if (!zEquals || jLongValue < jV2) {
            A0.b.g(!c0549v2.a());
            Z z7 = !zEquals ? Z.f39030d : mG.f2674h;
            N0.l lVar2 = !zEquals ? this.f2847b : mG.f2675i;
            if (zEquals) {
                list = mG.j;
            } else {
                h6.I i10 = h6.M.f32673b;
                list = l0.f32726e;
            }
            M mA2 = mG.b(c0549v2, jLongValue, jLongValue, jLongValue, 0L, z7, lVar2, list).a(c0549v2);
            mA2.f2681q = jLongValue;
            return mA2;
        }
        if (jLongValue == jV2) {
            int iB = x3.b(mG.k.f38968a);
            if (iB == -1 || x3.f(iB, this.j, false).f39003c != x3.g(c0549v2.f38968a, this.j).f39003c) {
                x3.g(c0549v2.f38968a, this.j);
                long jA = c0549v2.a() ? this.j.a(c0549v2.f38969b, c0549v2.f38970c) : this.j.f39004d;
                mG = mG.b(c0549v2, mG.f2683s, mG.f2683s, mG.f2670d, jA - mG.f2683s, mG.f2674h, mG.f2675i, mG.j).a(c0549v2);
                mG.f2681q = jA;
            }
        } else {
            A0.b.g(!c0549v2.a());
            long jMax = Math.max(0L, mG.f2682r - (jLongValue - jV2));
            long j9 = mG.f2681q;
            if (mG.k.equals(mG.f2668b)) {
                j9 = jLongValue + jMax;
            }
            mG = mG.b(c0549v2, jLongValue, jLongValue, jLongValue, jMax, mG.f2674h, mG.f2675i, mG.j);
            mG.f2681q = j9;
        }
        return mG;
    }

    public final void J0() {
        M m3 = this.f2869z;
        if (m3.f2671e != 1) {
            return;
        }
        M mE = m3.e(null);
        M mF = mE.f(mE.f2667a.o() ? 4 : 2);
        this.f2861r++;
        A0.w wVar = this.f2852g.f2594h;
        wVar.getClass();
        A0.v vVarB = A0.w.b();
        vVarB.f71a = wVar.f73a.obtainMessage(0);
        vVarB.b();
        L0(mF, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public final void K0(List list) {
        if (!this.f2869z.f2667a.o()) {
            M m3 = this.f2869z;
            int i7 = m3.f2667a.g(m3.f2668b.f38968a, this.j).f39003c;
        }
        getCurrentPosition();
        this.f2861r++;
        ArrayList arrayList = this.k;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i9 = size - 1; i9 >= 0; i9--) {
                arrayList.remove(i9);
            }
            L0.V v10 = this.f2865v;
            int[] iArr = v10.f5134b;
            int[] iArr2 = new int[iArr.length - size];
            int i10 = 0;
            for (int i11 = 0; i11 < iArr.length; i11++) {
                int i12 = iArr[i11];
                if (i12 < 0 || i12 >= size) {
                    int i13 = i11 - i10;
                    if (i12 >= 0) {
                        i12 -= size;
                    }
                    iArr2[i13] = i12;
                } else {
                    i10++;
                }
            }
            this.f2865v = new L0.V(iArr2, new Random(v10.f5133a.nextLong()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i14 = 0; i14 < list.size(); i14++) {
            K k = new K((AbstractC0529a) list.get(i14), this.f2855l);
            arrayList2.add(k);
            arrayList.add(i14, new C0472t(k.f2653b, k.f2652a.f5209n));
        }
        L0.V vA = this.f2865v.a(arrayList2.size());
        this.f2865v = vA;
        P p7 = new P(arrayList, vA);
        boolean zO = p7.o();
        int i15 = p7.f2695d;
        if (!zO && -1 >= i15) {
            throw new C3829x();
        }
        int iA = p7.a(false);
        M mI0 = I0(this.f2869z, p7, F0(p7, iA, -9223372036854775807L));
        int i16 = mI0.f2671e;
        if (iA != -1 && i16 != 1) {
            i16 = (p7.o() || iA >= i15) ? 4 : 2;
        }
        M mF = mI0.f(i16);
        this.f2852g.f2594h.a(17, new C0476x(arrayList2, this.f2865v, iA, A0.A.v(-9223372036854775807L))).b();
        L0(mF, 0, 1, false, (this.f2869z.f2668b.f38968a.equals(mF.f2668b.f38968a) || this.f2869z.f2667a.o()) ? false : true, 4, E0(mF), -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L0(final F0.M r39, final int r40, final int r41, boolean r42, boolean r43, int r44, long r45, int r47) {
        /*
            Method dump skipped, instruction units count: 1271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.C0473u.L0(F0.M, int, int, boolean, boolean, int, long, int):void");
    }

    @Override // y0.P
    public final long getContentPosition() {
        if (!isPlayingAd()) {
            return getCurrentPosition();
        }
        M m3 = this.f2869z;
        y0.X x3 = m3.f2667a;
        Object obj = m3.f2668b.f38968a;
        y0.V v10 = this.j;
        x3.g(obj, v10);
        M m7 = this.f2869z;
        return m7.f2669c == -9223372036854775807L ? AbstractC4645g.c(m7.f2667a.m(h0(), (y0.W) this.f369a, 0L).f39020l) : AbstractC4645g.c(v10.f39005e) + AbstractC4645g.c(this.f2869z.f2669c);
    }

    @Override // y0.P
    public final int getCurrentAdGroupIndex() {
        if (isPlayingAd()) {
            return this.f2869z.f2668b.f38969b;
        }
        return -1;
    }

    @Override // y0.P
    public final int getCurrentAdIndexInAdGroup() {
        if (isPlayingAd()) {
            return this.f2869z.f2668b.f38970c;
        }
        return -1;
    }

    @Override // y0.P
    public final int getCurrentPeriodIndex() {
        if (this.f2869z.f2667a.o()) {
            return 0;
        }
        M m3 = this.f2869z;
        return m3.f2667a.b(m3.f2668b.f38968a);
    }

    @Override // y0.P
    public final long getCurrentPosition() {
        return AbstractC4645g.c(E0(this.f2869z));
    }

    @Override // y0.P
    public final y0.X getCurrentTimeline() {
        return this.f2869z.f2667a;
    }

    @Override // y0.P
    public final void getRepeatMode() {
    }

    @Override // y0.P
    public final void getShuffleModeEnabled() {
    }

    @Override // y0.P
    public final int h0() {
        int i7;
        if (this.f2869z.f2667a.o()) {
            i7 = this.f2845A;
        } else {
            M m3 = this.f2869z;
            i7 = m3.f2667a.g(m3.f2668b.f38968a, this.j).f39003c;
        }
        if (i7 == -1) {
            return 0;
        }
        return i7;
    }

    @Override // y0.P
    public final boolean isPlayingAd() {
        return this.f2869z.f2668b.a();
    }

    @Override // y0.P
    public final long k() {
        return AbstractC4645g.c(this.f2869z.f2682r);
    }
}
