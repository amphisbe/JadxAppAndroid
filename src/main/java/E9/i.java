package E9;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2401f;

    static {
        new i(k.f2403a, 1, 1, 1);
    }

    public i(a aVar, int i7, int i9, int i10) {
        super(i7, i9, aVar);
        this.f2401f = i10;
    }

    @Override // E9.j
    public final g b(int i7) {
        if (i7 >= this.f2400d) {
            return g.f2394f;
        }
        return new g(this.f2391a, (i7 * this.f2393c) + this.f2392b, this.f2393c, 1, this.f2401f);
    }
}
