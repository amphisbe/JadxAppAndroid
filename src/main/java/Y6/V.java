package y6;

/* JADX INFO: loaded from: classes3.dex */
public final class V extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f39546c;

    public V(String str, String str2, long j) {
        this.f39544a = str;
        this.f39545b = str2;
        this.f39546c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (this.f39544a.equals(((V) z0Var).f39544a)) {
            V v10 = (V) z0Var;
            if (this.f39545b.equals(v10.f39545b) && this.f39546c == v10.f39546c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f39544a.hashCode() ^ 1000003) * 1000003) ^ this.f39545b.hashCode()) * 1000003;
        long j = this.f39546c;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f39544a);
        sb2.append(", code=");
        sb2.append(this.f39545b);
        sb2.append(", address=");
        return Z1.a.g(this.f39546c, "}", sb2);
    }
}
