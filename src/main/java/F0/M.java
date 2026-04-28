package F0;

import L0.C0549v;
import h6.l0;
import java.util.List;
import y0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0549v f2666t = new C0549v(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0.X f2667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0549v f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0464k f2672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Z f2674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N0.l f2675i;
    public final List j;
    public final C0549v k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y0.K f2678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f2681q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f2682r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f2683s;

    public M(y0.X x3, C0549v c0549v, long j, long j9, int i7, C0464k c0464k, boolean z3, Z z7, N0.l lVar, List list, C0549v c0549v2, boolean z10, int i9, y0.K k, long j10, long j11, long j12, boolean z11, boolean z12) {
        this.f2667a = x3;
        this.f2668b = c0549v;
        this.f2669c = j;
        this.f2670d = j9;
        this.f2671e = i7;
        this.f2672f = c0464k;
        this.f2673g = z3;
        this.f2674h = z7;
        this.f2675i = lVar;
        this.j = list;
        this.k = c0549v2;
        this.f2676l = z10;
        this.f2677m = i9;
        this.f2678n = k;
        this.f2681q = j10;
        this.f2682r = j11;
        this.f2683s = j12;
        this.f2679o = z11;
        this.f2680p = z12;
    }

    public static M h(N0.l lVar) {
        y0.U u10 = y0.X.f39025a;
        C0549v c0549v = f2666t;
        Z z3 = Z.f39030d;
        h6.I i7 = h6.M.f32673b;
        return new M(u10, c0549v, -9223372036854775807L, 0L, 1, null, false, z3, lVar, l0.f32726e, c0549v, false, 0, y0.K.f38981d, 0L, 0L, 0L, false, false);
    }

    public final M a(C0549v c0549v) {
        return new M(this.f2667a, this.f2668b, this.f2669c, this.f2670d, this.f2671e, this.f2672f, this.f2673g, this.f2674h, this.f2675i, this.j, c0549v, this.f2676l, this.f2677m, this.f2678n, this.f2681q, this.f2682r, this.f2683s, this.f2679o, this.f2680p);
    }

    public final M b(C0549v c0549v, long j, long j9, long j10, long j11, Z z3, N0.l lVar, List list) {
        return new M(this.f2667a, c0549v, j9, j10, this.f2671e, this.f2672f, this.f2673g, z3, lVar, list, this.k, this.f2676l, this.f2677m, this.f2678n, this.f2681q, j11, j, this.f2679o, this.f2680p);
    }

    public final M c(boolean z3) {
        return new M(this.f2667a, this.f2668b, this.f2669c, this.f2670d, this.f2671e, this.f2672f, this.f2673g, this.f2674h, this.f2675i, this.j, this.k, this.f2676l, this.f2677m, this.f2678n, this.f2681q, this.f2682r, this.f2683s, z3, this.f2680p);
    }

    public final M d(int i7, boolean z3) {
        return new M(this.f2667a, this.f2668b, this.f2669c, this.f2670d, this.f2671e, this.f2672f, this.f2673g, this.f2674h, this.f2675i, this.j, this.k, z3, i7, this.f2678n, this.f2681q, this.f2682r, this.f2683s, this.f2679o, this.f2680p);
    }

    public final M e(C0464k c0464k) {
        return new M(this.f2667a, this.f2668b, this.f2669c, this.f2670d, this.f2671e, c0464k, this.f2673g, this.f2674h, this.f2675i, this.j, this.k, this.f2676l, this.f2677m, this.f2678n, this.f2681q, this.f2682r, this.f2683s, this.f2679o, this.f2680p);
    }

    public final M f(int i7) {
        return new M(this.f2667a, this.f2668b, this.f2669c, this.f2670d, i7, this.f2672f, this.f2673g, this.f2674h, this.f2675i, this.j, this.k, this.f2676l, this.f2677m, this.f2678n, this.f2681q, this.f2682r, this.f2683s, this.f2679o, this.f2680p);
    }

    public final M g(y0.X x3) {
        return new M(x3, this.f2668b, this.f2669c, this.f2670d, this.f2671e, this.f2672f, this.f2673g, this.f2674h, this.f2675i, this.j, this.k, this.f2676l, this.f2677m, this.f2678n, this.f2681q, this.f2682r, this.f2683s, this.f2679o, this.f2680p);
    }
}
