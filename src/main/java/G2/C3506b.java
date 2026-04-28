package g2;

/* JADX INFO: renamed from: g2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3506b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xb.i f32162b;

    public C3506b(int i7, int i9) {
        this.f32161a = i9;
        int i10 = xb.j.f38897a;
        this.f32162b = new xb.i(i7, 0);
    }

    @Override // g2.g
    public final h a(j2.m mVar, p2.l lVar) {
        return new d(mVar.f33403a, lVar, this.f32162b, this.f32161a);
    }

    public final boolean equals(Object obj) {
        return obj instanceof C3506b;
    }

    public final int hashCode() {
        return C3506b.class.hashCode();
    }
}
