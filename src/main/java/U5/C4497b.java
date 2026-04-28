package u5;

import java.util.Set;

/* JADX INFO: renamed from: u5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4497b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f37821c;

    public C4497b(long j, long j9, Set set) {
        this.f37819a = j;
        this.f37820b = j9;
        this.f37821c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4497b)) {
            return false;
        }
        C4497b c4497b = (C4497b) obj;
        return this.f37819a == c4497b.f37819a && this.f37820b == c4497b.f37820b && this.f37821c.equals(c4497b.f37821c);
    }

    public final int hashCode() {
        long j = this.f37819a;
        int i7 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j9 = this.f37820b;
        return ((i7 ^ ((int) ((j9 >>> 32) ^ j9))) * 1000003) ^ this.f37821c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f37819a + ", maxAllowedDelay=" + this.f37820b + ", flags=" + this.f37821c + "}";
    }
}
