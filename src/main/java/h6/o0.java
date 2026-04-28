package h6;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 extends W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Q f32742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient p0 f32743e;

    public o0(Q q10, p0 p0Var) {
        this.f32742d = q10;
        this.f32743e = p0Var;
    }

    @Override // h6.W, h6.F
    public final M b() {
        return this.f32743e;
    }

    @Override // h6.F
    public final int c(int i7, Object[] objArr) {
        return this.f32743e.c(i7, objArr);
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f32742d.get(obj) != null;
    }

    @Override // h6.F
    public final boolean j() {
        return true;
    }

    @Override // h6.F
    /* JADX INFO: renamed from: k */
    public final B0 iterator() {
        return this.f32743e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((q0) this.f32742d).f32752f;
    }
}
