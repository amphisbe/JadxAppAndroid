package v;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import m.AbstractC3879d;
import t.AbstractC4428f;
import t.C4429g;
import w.m;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f37916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f37918f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4429g f37921i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f37913a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37919g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37920h = Integer.MIN_VALUE;

    public c(d dVar, int i7) {
        this.f37916d = dVar;
        this.f37917e = i7;
    }

    public final void a(c cVar, int i7) {
        b(cVar, i7, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i7, int i9, boolean z3) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z3 && !i(cVar)) {
            return false;
        }
        this.f37918f = cVar;
        if (cVar.f37913a == null) {
            cVar.f37913a = new HashSet();
        }
        HashSet hashSet = this.f37918f.f37913a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f37919g = i7;
        this.f37920h = i9;
        return true;
    }

    public final void c(int i7, ArrayList arrayList, m mVar) {
        HashSet hashSet = this.f37913a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                w.g.b(((c) it.next()).f37916d, i7, arrayList, mVar);
            }
        }
    }

    public final int d() {
        if (this.f37915c) {
            return this.f37914b;
        }
        return 0;
    }

    public final int e() {
        c cVar;
        if (this.f37916d.f37960g0 == 8) {
            return 0;
        }
        int i7 = this.f37920h;
        return (i7 == Integer.MIN_VALUE || (cVar = this.f37918f) == null || cVar.f37916d.f37960g0 != 8) ? this.f37919g : i7;
    }

    public final c f() {
        int i7 = this.f37917e;
        int iD = AbstractC4428f.d(i7);
        d dVar = this.f37916d;
        switch (iD) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.f37931K;
            case 2:
                return dVar.f37932L;
            case 3:
                return dVar.f37929I;
            case 4:
                return dVar.f37930J;
            default:
                throw new AssertionError(AbstractC3879d.x(i7));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f37913a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f37918f != null;
    }

    public final boolean i(c cVar) {
        if (cVar == null) {
            return false;
        }
        int i7 = this.f37917e;
        d dVar = cVar.f37916d;
        int i9 = cVar.f37917e;
        if (i9 == i7) {
            return i7 != 6 || (dVar.f37926E && this.f37916d.f37926E);
        }
        switch (AbstractC4428f.d(i7)) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z3 = i9 == 2 || i9 == 4;
                if (dVar instanceof h) {
                    return z3 || i9 == 8;
                }
                return z3;
            case 2:
            case 4:
                boolean z7 = i9 == 3 || i9 == 5;
                if (dVar instanceof h) {
                    return z7 || i9 == 9;
                }
                return z7;
            case 5:
                return (i9 == 2 || i9 == 4) ? false : true;
            case 6:
                return (i9 == 6 || i9 == 8 || i9 == 9) ? false : true;
            default:
                throw new AssertionError(AbstractC3879d.x(i7));
        }
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f37918f;
        if (cVar != null && (hashSet = cVar.f37913a) != null) {
            hashSet.remove(this);
            if (this.f37918f.f37913a.size() == 0) {
                this.f37918f.f37913a = null;
            }
        }
        this.f37913a = null;
        this.f37918f = null;
        this.f37919g = 0;
        this.f37920h = Integer.MIN_VALUE;
        this.f37915c = false;
        this.f37914b = 0;
    }

    public final void k() {
        C4429g c4429g = this.f37921i;
        if (c4429g == null) {
            this.f37921i = new C4429g(1);
        } else {
            c4429g.c();
        }
    }

    public final void l(int i7) {
        this.f37914b = i7;
        this.f37915c = true;
    }

    public final String toString() {
        return this.f37916d.f37962h0 + ":" + AbstractC3879d.x(this.f37917e);
    }
}
