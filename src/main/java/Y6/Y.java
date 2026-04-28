package y6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class Y extends A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39560e;

    public Y(long j, String str, String str2, long j9, int i7) {
        this.f39556a = j;
        this.f39557b = str;
        this.f39558c = str2;
        this.f39559d = j9;
        this.f39560e = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A0)) {
            return false;
        }
        A0 a02 = (A0) obj;
        if (this.f39556a == ((Y) a02).f39556a) {
            Y y10 = (Y) a02;
            if (this.f39557b.equals(y10.f39557b)) {
                String str = y10.f39558c;
                String str2 = this.f39558c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f39559d == y10.f39559d && this.f39560e == y10.f39560e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f39556a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f39557b.hashCode()) * 1000003;
        String str = this.f39558c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j9 = this.f39559d;
        return ((iHashCode2 ^ ((int) ((j9 >>> 32) ^ j9))) * 1000003) ^ this.f39560e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f39556a);
        sb2.append(", symbol=");
        sb2.append(this.f39557b);
        sb2.append(", file=");
        sb2.append(this.f39558c);
        sb2.append(", offset=");
        sb2.append(this.f39559d);
        sb2.append(", importance=");
        return AbstractC3879d.p(sb2, this.f39560e, "}");
    }
}
