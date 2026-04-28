package k6;

/* JADX INFO: renamed from: k6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3776a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33922c;

    public C3776a(long j, long j9, long j10) {
        this.f33920a = j;
        this.f33921b = j9;
        this.f33922c = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3776a)) {
            return false;
        }
        C3776a c3776a = (C3776a) obj;
        return this.f33920a == c3776a.f33920a && this.f33921b == c3776a.f33921b && this.f33922c == c3776a.f33922c;
    }

    public final int hashCode() {
        long j = this.f33920a;
        long j9 = this.f33921b;
        int i7 = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f33922c;
        return i7 ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f33920a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f33921b);
        sb2.append(", uptimeMillis=");
        return Z1.a.g(this.f33922c, "}", sb2);
    }
}
