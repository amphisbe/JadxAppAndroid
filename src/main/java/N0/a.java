package N0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5848b;

    public a(long j, long j9) {
        this.f5847a = j;
        this.f5848b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5847a == aVar.f5847a && this.f5848b == aVar.f5848b;
    }

    public final int hashCode() {
        return (((int) this.f5847a) * 31) + ((int) this.f5848b);
    }
}
