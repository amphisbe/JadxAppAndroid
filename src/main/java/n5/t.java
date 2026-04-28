package n5;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f34996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f34997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f34999f;

    public t(long j, long j9, n nVar, Integer num, String str, ArrayList arrayList) {
        J j10 = J.f34920a;
        this.f34994a = j;
        this.f34995b = j9;
        this.f34996c = nVar;
        this.f34997d = num;
        this.f34998e = str;
        this.f34999f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        t tVar = (t) ((F) obj);
        if (this.f34994a == tVar.f34994a) {
            if (this.f34995b == tVar.f34995b) {
                if (this.f34996c.equals(tVar.f34996c)) {
                    Integer num = tVar.f34997d;
                    Integer num2 = this.f34997d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = tVar.f34998e;
                        String str2 = this.f34998e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            if (this.f34999f.equals(tVar.f34999f)) {
                                Object obj2 = J.f34920a;
                                if (obj2.equals(obj2)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f34994a;
        long j9 = this.f34995b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j9 >>> 32) ^ j9))) * 1000003) ^ this.f34996c.hashCode()) * 1000003;
        Integer num = this.f34997d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f34998e;
        return ((((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f34999f.hashCode()) * 1000003) ^ J.f34920a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f34994a + ", requestUptimeMs=" + this.f34995b + ", clientInfo=" + this.f34996c + ", logSource=" + this.f34997d + ", logSourceName=" + this.f34998e + ", logEvents=" + this.f34999f + ", qosTier=" + J.f34920a + "}";
    }
}
