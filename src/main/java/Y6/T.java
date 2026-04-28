package y6;

/* JADX INFO: loaded from: classes3.dex */
public final class T extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39538d;

    public T(long j, long j9, String str, String str2) {
        this.f39535a = j;
        this.f39536b = j9;
        this.f39537c = str;
        this.f39538d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (this.f39535a == ((T) x0Var).f39535a) {
            T t10 = (T) x0Var;
            if (this.f39536b == t10.f39536b && this.f39537c.equals(t10.f39537c)) {
                String str = t10.f39538d;
                String str2 = this.f39538d;
                if (str2 == null) {
                    if (str == null) {
                        return true;
                    }
                } else if (str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f39535a;
        long j9 = this.f39536b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j9 >>> 32) ^ j9))) * 1000003) ^ this.f39537c.hashCode()) * 1000003;
        String str = this.f39538d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f39535a);
        sb2.append(", size=");
        sb2.append(this.f39536b);
        sb2.append(", name=");
        sb2.append(this.f39537c);
        sb2.append(", uuid=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39538d, "}");
    }
}
