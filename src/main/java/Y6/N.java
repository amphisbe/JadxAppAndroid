package y6;

/* JADX INFO: loaded from: classes3.dex */
public final class N extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f39505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f39508i;

    public N(int i7, String str, int i9, long j, long j9, boolean z3, int i10, String str2, String str3) {
        this.f39500a = i7;
        this.f39501b = str;
        this.f39502c = i9;
        this.f39503d = j;
        this.f39504e = j9;
        this.f39505f = z3;
        this.f39506g = i10;
        this.f39507h = str2;
        this.f39508i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (this.f39500a == ((N) w0Var).f39500a) {
            N n10 = (N) w0Var;
            if (this.f39501b.equals(n10.f39501b) && this.f39502c == n10.f39502c && this.f39503d == n10.f39503d && this.f39504e == n10.f39504e && this.f39505f == n10.f39505f && this.f39506g == n10.f39506g && this.f39507h.equals(n10.f39507h) && this.f39508i.equals(n10.f39508i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f39500a ^ 1000003) * 1000003) ^ this.f39501b.hashCode()) * 1000003) ^ this.f39502c) * 1000003;
        long j = this.f39503d;
        int i7 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j9 = this.f39504e;
        return ((((((((i7 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ (this.f39505f ? 1231 : 1237)) * 1000003) ^ this.f39506g) * 1000003) ^ this.f39507h.hashCode()) * 1000003) ^ this.f39508i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f39500a);
        sb2.append(", model=");
        sb2.append(this.f39501b);
        sb2.append(", cores=");
        sb2.append(this.f39502c);
        sb2.append(", ram=");
        sb2.append(this.f39503d);
        sb2.append(", diskSpace=");
        sb2.append(this.f39504e);
        sb2.append(", simulator=");
        sb2.append(this.f39505f);
        sb2.append(", state=");
        sb2.append(this.f39506g);
        sb2.append(", manufacturer=");
        sb2.append(this.f39507h);
        sb2.append(", modelClass=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39508i, "}");
    }
}
