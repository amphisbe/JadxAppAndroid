package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f34980a;

    public o(r rVar) {
        z zVar = z.f35005a;
        this.f34980a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        if (this.f34980a.equals(((o) a3).f34980a)) {
            Object obj2 = z.f35005a;
            ((o) a3).getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f34980a.hashCode() ^ 1000003) * 1000003) ^ z.f35005a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f34980a + ", productIdOrigin=" + z.f35005a + "}";
    }
}
