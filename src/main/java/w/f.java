package w;

/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38418m;

    public f(n nVar) {
        super(nVar);
        if (nVar instanceof j) {
            this.f38412e = 2;
        } else {
            this.f38412e = 3;
        }
    }

    @Override // w.e
    public final void d(int i7) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f38414g = i7;
        for (d dVar : this.k) {
            dVar.a(dVar);
        }
    }
}
