package p6;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f36080b;

    public q(Class cls, Class cls2) {
        this.f36079a = cls;
        this.f36080b = cls2;
    }

    public static q a(Class cls) {
        return new q(p.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f36080b.equals(qVar.f36080b)) {
            return this.f36079a.equals(qVar.f36079a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36079a.hashCode() + (this.f36080b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f36080b;
        Class cls2 = this.f36079a;
        if (cls2 == p.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
