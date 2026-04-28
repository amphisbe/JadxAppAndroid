package P6;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6354c;

    public a(String str, long j, long j9) {
        this.f6352a = str;
        this.f6353b = j;
        this.f6354c = j9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f6352a.equals(aVar.f6352a) && this.f6353b == aVar.f6353b && this.f6354c == aVar.f6354c;
    }

    public final int hashCode() {
        int iHashCode = (this.f6352a.hashCode() ^ 1000003) * 1000003;
        long j = this.f6353b;
        long j9 = this.f6354c;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f6352a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f6353b);
        sb2.append(", tokenCreationTimestamp=");
        return Z1.a.g(this.f6354c, "}", sb2);
    }
}
