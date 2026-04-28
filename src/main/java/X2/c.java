package X2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends r.e {
    public int k;

    @Override // r.k, java.util.Map
    public final void clear() {
        this.k = 0;
        super.clear();
    }

    @Override // r.k, java.util.Map
    public final int hashCode() {
        if (this.k == 0) {
            this.k = super.hashCode();
        }
        return this.k;
    }

    @Override // r.k
    public final void j(r.k kVar) {
        this.k = 0;
        super.j(kVar);
    }

    @Override // r.k
    public final Object k(int i7) {
        this.k = 0;
        return super.k(i7);
    }

    @Override // r.k
    public final Object l(int i7, Object obj) {
        this.k = 0;
        return super.l(i7, obj);
    }

    @Override // r.k, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.k = 0;
        return super.put(obj, obj2);
    }
}
