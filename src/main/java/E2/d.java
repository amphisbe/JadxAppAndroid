package E2;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f2097c;

    public d(e eVar) {
        this.f2095a = eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2096b == dVar.f2096b && this.f2097c == dVar.f2097c;
    }

    public final int hashCode() {
        int i7 = this.f2096b * 31;
        Class cls = this.f2097c;
        return i7 + (cls != null ? cls.hashCode() : 0);
    }

    @Override // E2.h
    public final void offer() {
        this.f2095a.B0(this);
    }

    public final String toString() {
        return "Key{size=" + this.f2096b + "array=" + this.f2097c + '}';
    }
}
