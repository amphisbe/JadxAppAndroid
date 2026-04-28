package X2;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f8304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f8305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f8306c;

    public k(Class cls, Class cls2, Class cls3) {
        this.f8304a = cls;
        this.f8305b = cls2;
        this.f8306c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f8304a.equals(kVar.f8304a) && this.f8305b.equals(kVar.f8305b) && m.a(this.f8306c, kVar.f8306c);
    }

    public final int hashCode() {
        int iHashCode = (this.f8305b.hashCode() + (this.f8304a.hashCode() * 31)) * 31;
        Class cls = this.f8306c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f8304a + ", second=" + this.f8305b + '}';
    }
}
