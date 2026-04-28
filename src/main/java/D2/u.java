package D2;

/* JADX INFO: loaded from: classes.dex */
public final class u implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f1383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f1384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f1385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1387g;

    public u(B b8, boolean z3, boolean z7, t tVar, o oVar) {
        X2.g.c(b8, "Argument must not be null");
        this.f1383c = b8;
        this.f1381a = z3;
        this.f1382b = z7;
        this.f1385e = tVar;
        X2.g.c(oVar, "Argument must not be null");
        this.f1384d = oVar;
    }

    public final synchronized void a() {
        if (this.f1387g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f1386f++;
    }

    @Override // D2.B
    public final Class b() {
        return this.f1383c.b();
    }

    public final void c() {
        boolean z3;
        synchronized (this) {
            int i7 = this.f1386f;
            if (i7 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z3 = true;
            int i9 = i7 - 1;
            this.f1386f = i9;
            if (i9 != 0) {
                z3 = false;
            }
        }
        if (z3) {
            this.f1384d.e(this.f1385e, this);
        }
    }

    @Override // D2.B
    public final Object get() {
        return this.f1383c.get();
    }

    @Override // D2.B
    public final int getSize() {
        return this.f1383c.getSize();
    }

    @Override // D2.B
    public final synchronized void recycle() {
        if (this.f1386f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f1387g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f1387g = true;
        if (this.f1382b) {
            this.f1383c.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f1381a + ", listener=" + this.f1384d + ", key=" + this.f1385e + ", acquired=" + this.f1386f + ", isRecycled=" + this.f1387g + ", resource=" + this.f1383c + '}';
    }
}
