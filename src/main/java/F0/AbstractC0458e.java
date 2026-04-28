package F0;

import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: F0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0458e implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2760a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q f2762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L0.T f2765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C4655q[] f2766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2767h;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qc.c f2761b = new qc.c((byte) 0, 11);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2768i = Long.MIN_VALUE;

    public AbstractC0458e(int i7) {
        this.f2760a = i7;
    }

    public final C0464k b(Exception exc, C4655q c4655q, boolean z3, int i7) {
        int iT;
        if (c4655q == null || this.k) {
            iT = 4;
        } else {
            this.k = true;
            try {
                iT = t(c4655q) & 7;
            } catch (C0464k unused) {
                iT = 4;
            } finally {
                this.k = false;
            }
        }
        return new C0464k(1, exc, i7, d(), this.f2763d, c4655q, c4655q == null ? 4 : iT, z3);
    }

    public C c() {
        return null;
    }

    public abstract String d();

    public final boolean e() {
        return this.f2768i == Long.MIN_VALUE;
    }

    public abstract boolean f();

    public abstract boolean g();

    public abstract void h();

    @Override // F0.N
    public void handleMessage(int i7, Object obj) {
    }

    public void i(boolean z3, boolean z7) {
    }

    public abstract void j(long j, boolean z3);

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }

    public abstract void n(C4655q[] c4655qArr, long j, long j9);

    public final int o(qc.c cVar, E0.f fVar, int i7) {
        L0.T t10 = this.f2765f;
        t10.getClass();
        int iF = t10.f(cVar, fVar, i7);
        if (iF == -4) {
            if (fVar.f(4)) {
                this.f2768i = Long.MIN_VALUE;
                return this.j ? -4 : -3;
            }
            long j = fVar.f2061f + this.f2767h;
            fVar.f2061f = j;
            this.f2768i = Math.max(this.f2768i, j);
        } else if (iF == -5) {
            C4655q c4655q = (C4655q) cVar.f36530c;
            c4655q.getClass();
            long j9 = c4655q.f39182p;
            if (j9 != Long.MAX_VALUE) {
                C4654p c4654pA = c4655q.a();
                c4654pA.f39150o = j9 + this.f2767h;
                cVar.f36530c = new C4655q(c4654pA);
            }
        }
        return iF;
    }

    public abstract void p(long j, long j9);

    public final void q(C4655q[] c4655qArr, L0.T t10, long j, long j9) {
        A0.b.g(!this.j);
        this.f2765f = t10;
        if (this.f2768i == Long.MIN_VALUE) {
            this.f2768i = j;
        }
        this.f2766g = c4655qArr;
        this.f2767h = j9;
        n(c4655qArr, j, j9);
    }

    public final void r() {
        A0.b.g(this.f2764e == 0);
        this.f2761b.c();
        k();
    }

    public void s(float f5, float f10) {
    }

    public abstract int t(C4655q c4655q);

    public int u() {
        return 0;
    }
}
