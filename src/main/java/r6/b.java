package R6;

import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7056c;

    public b(String str, long j, int i7) {
        this.f7054a = str;
        this.f7055b = j;
        this.f7056c = i7;
    }

    public static B8.d a() {
        B8.d dVar = new B8.d((byte) 0, 5);
        dVar.f577c = 0L;
        return dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f7054a;
        if (str != null ? str.equals(bVar.f7054a) : bVar.f7054a == null) {
            if (this.f7055b == bVar.f7055b) {
                int i7 = bVar.f7056c;
                int i9 = this.f7056c;
                if (i9 == 0) {
                    if (i7 == 0) {
                        return true;
                    }
                } else if (AbstractC4428f.a(i9, i7)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f7054a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f7055b;
        int i7 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        int i9 = this.f7056c;
        return (i9 != 0 ? AbstractC4428f.d(i9) : 0) ^ i7;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TokenResult{token=");
        sb2.append(this.f7054a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f7055b);
        sb2.append(", responseCode=");
        int i7 = this.f7056c;
        sb2.append(i7 != 1 ? i7 != 2 ? i7 != 3 ? "null" : "AUTH_ERROR" : "BAD_CONFIG" : "OK");
        sb2.append("}");
        return sb2.toString();
    }
}
