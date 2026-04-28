package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f35001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f35002b;

    public v(H h9, G g10) {
        this.f35001a = h9;
        this.f35002b = g10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i7 = (I) obj;
        H h9 = this.f35001a;
        if (h9 != null ? h9.equals(((v) i7).f35001a) : ((v) i7).f35001a == null) {
            G g10 = this.f35002b;
            if (g10 == null) {
                if (((v) i7).f35002b == null) {
                    return true;
                }
            } else if (g10.equals(((v) i7).f35002b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        H h9 = this.f35001a;
        int iHashCode = ((h9 == null ? 0 : h9.hashCode()) ^ 1000003) * 1000003;
        G g10 = this.f35002b;
        return (g10 != null ? g10.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f35001a + ", mobileSubtype=" + this.f35002b + "}";
    }
}
