package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f34979a;

    public n(l lVar) {
        this.f34979a = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        Object obj2 = x.f35003a;
        ((n) yVar).getClass();
        return obj2.equals(obj2) && this.f34979a.equals(((n) yVar).f34979a);
    }

    public final int hashCode() {
        return ((x.f35003a.hashCode() ^ 1000003) * 1000003) ^ this.f34979a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + x.f35003a + ", androidClientInfo=" + this.f34979a + "}";
    }
}
