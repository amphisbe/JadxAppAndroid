package T2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c f7455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f7456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7457e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7458f = 3;

    public b(Object obj, d dVar) {
        this.f7453a = obj;
        this.f7454b = dVar;
    }

    @Override // T2.d, T2.c
    public final boolean a() {
        boolean z3;
        synchronized (this.f7453a) {
            try {
                z3 = this.f7455c.a() || this.f7456d.a();
            } finally {
            }
        }
        return z3;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T2.d, java.lang.Object] */
    @Override // T2.d
    public final void b(c cVar) {
        synchronized (this.f7453a) {
            try {
                if (cVar.equals(this.f7455c)) {
                    this.f7457e = 4;
                } else if (cVar.equals(this.f7456d)) {
                    this.f7458f = 4;
                }
                ?? r42 = this.f7454b;
                if (r42 != 0) {
                    r42.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T2.d, java.lang.Object] */
    @Override // T2.d
    public final void c(c cVar) {
        synchronized (this.f7453a) {
            try {
                if (cVar.equals(this.f7456d)) {
                    this.f7458f = 5;
                    ?? r32 = this.f7454b;
                    if (r32 != 0) {
                        r32.c(this);
                    }
                    return;
                }
                this.f7457e = 5;
                if (this.f7458f != 1) {
                    this.f7458f = 1;
                    this.f7456d.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T2.c
    public final void clear() {
        synchronized (this.f7453a) {
            try {
                this.f7457e = 3;
                this.f7455c.clear();
                if (this.f7458f != 3) {
                    this.f7458f = 3;
                    this.f7456d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T2.c
    public final boolean d() {
        boolean z3;
        synchronized (this.f7453a) {
            try {
                z3 = this.f7457e == 3 && this.f7458f == 3;
            } finally {
            }
        }
        return z3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T2.d, java.lang.Object] */
    @Override // T2.d
    public final boolean e(c cVar) {
        boolean z3;
        synchronized (this.f7453a) {
            ?? r12 = this.f7454b;
            z3 = (r12 == 0 || r12.e(this)) && k(cVar);
        }
        return z3;
    }

    @Override // T2.c
    public final boolean f(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        return this.f7455c.f(bVar.f7455c) && this.f7456d.f(bVar.f7456d);
    }

    @Override // T2.c
    public final boolean g() {
        boolean z3;
        synchronized (this.f7453a) {
            try {
                z3 = this.f7457e == 4 || this.f7458f == 4;
            } finally {
            }
        }
        return z3;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T2.d, java.lang.Object] */
    @Override // T2.d
    public final d getRoot() {
        d root;
        synchronized (this.f7453a) {
            try {
                ?? r12 = this.f7454b;
                root = r12 != 0 ? r12.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T2.d, java.lang.Object] */
    @Override // T2.d
    public final boolean h(c cVar) {
        boolean z3;
        synchronized (this.f7453a) {
            ?? r12 = this.f7454b;
            z3 = (r12 == 0 || r12.h(this)) && k(cVar);
        }
        return z3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T2.d, java.lang.Object] */
    @Override // T2.d
    public final boolean i(c cVar) {
        boolean z3;
        synchronized (this.f7453a) {
            ?? r12 = this.f7454b;
            z3 = (r12 == 0 || r12.i(this)) && k(cVar);
        }
        return z3;
    }

    @Override // T2.c
    public final boolean isRunning() {
        boolean z3;
        synchronized (this.f7453a) {
            try {
                z3 = true;
                if (this.f7457e != 1 && this.f7458f != 1) {
                    z3 = false;
                }
            } finally {
            }
        }
        return z3;
    }

    @Override // T2.c
    public final void j() {
        synchronized (this.f7453a) {
            try {
                if (this.f7457e != 1) {
                    this.f7457e = 1;
                    this.f7455c.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k(c cVar) {
        return cVar.equals(this.f7455c) || (this.f7457e == 5 && cVar.equals(this.f7456d));
    }

    @Override // T2.c
    public final void pause() {
        synchronized (this.f7453a) {
            try {
                if (this.f7457e == 1) {
                    this.f7457e = 2;
                    this.f7455c.pause();
                }
                if (this.f7458f == 1) {
                    this.f7458f = 2;
                    this.f7456d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
