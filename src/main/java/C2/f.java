package c2;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f11963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j6.c f11964b;

    public f(k kVar, j6.c cVar) {
        this.f11963a = kVar;
        this.f11964b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11963a.f11972a != this) {
            return;
        }
        if (i.f11970f.h(this.f11963a, this, i.e(this.f11964b))) {
            i.b(this.f11963a);
        }
    }
}
