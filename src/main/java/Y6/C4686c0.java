package y6;

/* JADX INFO: renamed from: y6.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4686c0 extends F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f39593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f39598f;

    public C4686c0(Double d9, int i7, boolean z3, int i9, long j, long j9) {
        this.f39593a = d9;
        this.f39594b = i7;
        this.f39595c = z3;
        this.f39596d = i9;
        this.f39597e = j;
        this.f39598f = j9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f02 = (F0) obj;
        Double d9 = this.f39593a;
        if (d9 != null ? d9.equals(((C4686c0) f02).f39593a) : ((C4686c0) f02).f39593a == null) {
            if (this.f39594b == ((C4686c0) f02).f39594b) {
                C4686c0 c4686c0 = (C4686c0) f02;
                if (this.f39595c == c4686c0.f39595c && this.f39596d == c4686c0.f39596d && this.f39597e == c4686c0.f39597e && this.f39598f == c4686c0.f39598f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d9 = this.f39593a;
        int iHashCode = ((((((((d9 == null ? 0 : d9.hashCode()) ^ 1000003) * 1000003) ^ this.f39594b) * 1000003) ^ (this.f39595c ? 1231 : 1237)) * 1000003) ^ this.f39596d) * 1000003;
        long j = this.f39597e;
        long j9 = this.f39598f;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f39593a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f39594b);
        sb2.append(", proximityOn=");
        sb2.append(this.f39595c);
        sb2.append(", orientation=");
        sb2.append(this.f39596d);
        sb2.append(", ramUsed=");
        sb2.append(this.f39597e);
        sb2.append(", diskUsed=");
        return Z1.a.g(this.f39598f, "}", sb2);
    }
}
