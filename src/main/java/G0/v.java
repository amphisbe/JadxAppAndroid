package G0;

import L0.C0549v;
import h6.I;
import h6.M;
import h6.Q;
import h6.l0;
import h6.q0;
import y0.AbstractC4645g;
import y0.P;
import y0.V;
import y0.X;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f3209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M f3210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q0 f3211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0549v f3212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0549v f3213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0549v f3214f;

    public v(V v10) {
        this.f3209a = v10;
        I i7 = M.f32673b;
        this.f3210b = l0.f32726e;
        this.f3211c = q0.f32749g;
    }

    public static C0549v b(P p7, M m3, C0549v c0549v, V v10) {
        X currentTimeline = p7.getCurrentTimeline();
        int currentPeriodIndex = p7.getCurrentPeriodIndex();
        Object objL = currentTimeline.o() ? null : currentTimeline.l(currentPeriodIndex);
        int iB = (p7.isPlayingAd() || currentTimeline.o()) ? -1 : currentTimeline.f(currentPeriodIndex, v10, false).b(AbstractC4645g.b(p7.getCurrentPosition()) - v10.f39005e);
        for (int i7 = 0; i7 < m3.size(); i7++) {
            C0549v c0549v2 = (C0549v) m3.get(i7);
            if (c(c0549v2, objL, p7.isPlayingAd(), p7.getCurrentAdGroupIndex(), p7.getCurrentAdIndexInAdGroup(), iB)) {
                return c0549v2;
            }
        }
        if (m3.isEmpty() && c0549v != null) {
            if (c(c0549v, objL, p7.isPlayingAd(), p7.getCurrentAdGroupIndex(), p7.getCurrentAdIndexInAdGroup(), iB)) {
                return c0549v;
            }
        }
        return null;
    }

    public static boolean c(C0549v c0549v, Object obj, boolean z3, int i7, int i9, int i10) {
        if (!c0549v.f38968a.equals(obj)) {
            return false;
        }
        int i11 = c0549v.f38969b;
        return (z3 && i11 == i7 && c0549v.f38970c == i9) || (!z3 && i11 == -1 && c0549v.f38972e == i10);
    }

    public final void a(B8.d dVar, C0549v c0549v, X x3) {
        if (c0549v == null) {
            return;
        }
        if (x3.b(c0549v.f38968a) != -1) {
            dVar.k(c0549v, x3);
            return;
        }
        X x7 = (X) this.f3211c.get(c0549v);
        if (x7 != null) {
            dVar.k(c0549v, x7);
        }
    }

    public final void d(X x3) {
        B8.d dVarA = Q.a();
        if (this.f3210b.isEmpty()) {
            a(dVarA, this.f3213e, x3);
            if (!T8.a.i(this.f3214f, this.f3213e)) {
                a(dVarA, this.f3214f, x3);
            }
            if (!T8.a.i(this.f3212d, this.f3213e) && !T8.a.i(this.f3212d, this.f3214f)) {
                a(dVarA, this.f3212d, x3);
            }
        } else {
            for (int i7 = 0; i7 < this.f3210b.size(); i7++) {
                a(dVarA, (C0549v) this.f3210b.get(i7), x3);
            }
            if (!this.f3210b.contains(this.f3212d)) {
                a(dVarA, this.f3212d, x3);
            }
        }
        this.f3211c = dVarA.c();
    }
}
