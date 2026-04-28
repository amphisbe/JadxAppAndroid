package y6;

/* JADX INFO: loaded from: classes3.dex */
public final class P extends K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q f39519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4686c0 f39520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4688d0 f39521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4696h0 f39522f;

    public P(long j, String str, Q q10, C4686c0 c4686c0, C4688d0 c4688d0, C4696h0 c4696h0) {
        this.f39517a = j;
        this.f39518b = str;
        this.f39519c = q10;
        this.f39520d = c4686c0;
        this.f39521e = c4688d0;
        this.f39522f = c4696h0;
    }

    public final O a() {
        O o9 = new O();
        o9.f39509a = this.f39517a;
        o9.f39510b = this.f39518b;
        o9.f39511c = this.f39519c;
        o9.f39512d = this.f39520d;
        o9.f39513e = this.f39521e;
        o9.f39514f = this.f39522f;
        o9.f39515g = (byte) 1;
        return o9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        P p7 = (P) ((K0) obj);
        if (this.f39517a == p7.f39517a) {
            if (this.f39518b.equals(p7.f39518b) && this.f39519c.equals(p7.f39519c) && this.f39520d.equals(p7.f39520d)) {
                C4688d0 c4688d0 = p7.f39521e;
                C4688d0 c4688d02 = this.f39521e;
                if (c4688d02 != null ? c4688d02.equals(c4688d0) : c4688d0 == null) {
                    C4696h0 c4696h0 = p7.f39522f;
                    C4696h0 c4696h02 = this.f39522f;
                    if (c4696h02 == null) {
                        if (c4696h0 == null) {
                            return true;
                        }
                    } else if (c4696h02.equals(c4696h0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f39517a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f39518b.hashCode()) * 1000003) ^ this.f39519c.hashCode()) * 1000003) ^ this.f39520d.hashCode()) * 1000003;
        C4688d0 c4688d0 = this.f39521e;
        int iHashCode2 = (iHashCode ^ (c4688d0 == null ? 0 : c4688d0.hashCode())) * 1000003;
        C4696h0 c4696h0 = this.f39522f;
        return iHashCode2 ^ (c4696h0 != null ? c4696h0.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f39517a + ", type=" + this.f39518b + ", app=" + this.f39519c + ", device=" + this.f39520d + ", log=" + this.f39521e + ", rollouts=" + this.f39522f + "}";
    }
}
