package y6;

/* JADX INFO: renamed from: y6.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4692f0 extends I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4694g0 f39622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39625d;

    public C4692f0(C4694g0 c4694g0, String str, String str2, long j) {
        this.f39622a = c4694g0;
        this.f39623b = str;
        this.f39624c = str2;
        this.f39625d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        C4692f0 c4692f0 = (C4692f0) ((I0) obj);
        if (this.f39622a.equals(c4692f0.f39622a)) {
            if (this.f39623b.equals(c4692f0.f39623b) && this.f39624c.equals(c4692f0.f39624c) && this.f39625d == c4692f0.f39625d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f39622a.hashCode() ^ 1000003) * 1000003) ^ this.f39623b.hashCode()) * 1000003) ^ this.f39624c.hashCode()) * 1000003;
        long j = this.f39625d;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f39622a);
        sb2.append(", parameterKey=");
        sb2.append(this.f39623b);
        sb2.append(", parameterValue=");
        sb2.append(this.f39624c);
        sb2.append(", templateVersion=");
        return Z1.a.g(this.f39625d, "}", sb2);
    }
}
