package h6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 extends W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f32796d;

    public z0(Object obj) {
        obj.getClass();
        this.f32796d = obj;
    }

    @Override // h6.W, h6.F
    public final M b() {
        return M.r(this.f32796d);
    }

    @Override // h6.F
    public final int c(int i7, Object[] objArr) {
        objArr[i7] = this.f32796d;
        return i7 + 1;
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f32796d.equals(obj);
    }

    @Override // h6.W, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f32796d.hashCode();
    }

    @Override // h6.F
    public final boolean j() {
        return false;
    }

    @Override // h6.F
    /* JADX INFO: renamed from: k */
    public final B0 iterator() {
        return new c0(this.f32796d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f32796d.toString();
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(2, string));
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
