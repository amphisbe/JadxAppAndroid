package T2;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f f7488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f7489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7490e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7491f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7492g;

    public g(Object obj, d dVar) {
        this.f7487b = obj;
        this.f7486a = dVar;
    }

    @Override // T2.d, T2.c
    public final boolean a() {
        boolean z3;
        synchronized (this.f7487b) {
            try {
                z3 = this.f7489d.a() || this.f7488c.a();
            } finally {
            }
        }
        return z3;
    }

    @Override // T2.d
    public final void b(c cVar) {
        synchronized (this.f7487b) {
            try {
                if (cVar.equals(this.f7489d)) {
                    this.f7491f = 4;
                    return;
                }
                this.f7490e = 4;
                d dVar = this.f7486a;
                if (dVar != null) {
                    dVar.b(this);
                }
                if (!AbstractC4549a.a(this.f7491f)) {
                    this.f7489d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T2.d
    public final void c(c cVar) {
        synchronized (this.f7487b) {
            try {
                if (!cVar.equals(this.f7488c)) {
                    this.f7491f = 5;
                    return;
                }
                this.f7490e = 5;
                d dVar = this.f7486a;
                if (dVar != null) {
                    dVar.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T2.c
    public final void clear() {
        synchronized (this.f7487b) {
            this.f7492g = false;
            this.f7490e = 3;
            this.f7491f = 3;
            this.f7489d.clear();
            this.f7488c.clear();
        }
    }

    @Override // T2.c
    public final boolean d() {
        boolean z3;
        synchronized (this.f7487b) {
            z3 = this.f7490e == 3;
        }
        return z3;
    }

    @Override // T2.d
    public final boolean e(c cVar) {
        boolean z3;
        synchronized (this.f7487b) {
            try {
                d dVar = this.f7486a;
                z3 = (dVar == null || dVar.e(this)) && cVar.equals(this.f7488c) && !a();
            } finally {
            }
        }
        return z3;
    }

    @Override // T2.c
    public final boolean f(c cVar) {
        if (!(cVar instanceof g)) {
            return false;
        }
        g gVar = (g) cVar;
        if (this.f7488c == null) {
            if (gVar.f7488c != null) {
                return false;
            }
        } else if (!this.f7488c.f(gVar.f7488c)) {
            return false;
        }
        if (this.f7489d == null) {
            if (gVar.f7489d != null) {
                return false;
            }
        } else if (!this.f7489d.f(gVar.f7489d)) {
            return false;
        }
        return true;
    }

    @Override // T2.c
    public final boolean g() {
        boolean z3;
        synchronized (this.f7487b) {
            z3 = this.f7490e == 4;
        }
        return z3;
    }

    @Override // T2.d
    public final d getRoot() {
        d root;
        synchronized (this.f7487b) {
            try {
                d dVar = this.f7486a;
                root = dVar != null ? dVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // T2.d
    public final boolean h(c cVar) {
        boolean z3;
        synchronized (this.f7487b) {
            try {
                d dVar = this.f7486a;
                z3 = (dVar == null || dVar.h(this)) && cVar.equals(this.f7488c) && this.f7490e != 2;
            } finally {
            }
        }
        return z3;
    }

    @Override // T2.d
    public final boolean i(c cVar) {
        boolean z3;
        synchronized (this.f7487b) {
            try {
                d dVar = this.f7486a;
                z3 = (dVar == null || dVar.i(this)) && (cVar.equals(this.f7488c) || this.f7490e != 4);
            } finally {
            }
        }
        return z3;
    }

    @Override // T2.c
    public final boolean isRunning() {
        boolean z3;
        synchronized (this.f7487b) {
            z3 = true;
            if (this.f7490e != 1) {
                z3 = false;
            }
        }
        return z3;
    }

    @Override // T2.c
    public final void j() {
        synchronized (this.f7487b) {
            try {
                this.f7492g = true;
                try {
                    if (this.f7490e != 4 && this.f7491f != 1) {
                        this.f7491f = 1;
                        this.f7489d.j();
                    }
                    if (this.f7492g && this.f7490e != 1) {
                        this.f7490e = 1;
                        this.f7488c.j();
                    }
                    this.f7492g = false;
                } catch (Throwable th) {
                    this.f7492g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // T2.c
    public final void pause() {
        synchronized (this.f7487b) {
            try {
                if (!AbstractC4549a.a(this.f7491f)) {
                    this.f7491f = 2;
                    this.f7489d.pause();
                }
                if (!AbstractC4549a.a(this.f7490e)) {
                    this.f7490e = 2;
                    this.f7488c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
