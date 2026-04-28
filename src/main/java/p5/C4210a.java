package p5;

import t.AbstractC4428f;

/* JADX INFO: renamed from: p5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4210a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36024b;

    public C4210a(int i7, long j) {
        if (i7 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f36023a = i7;
        this.f36024b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4210a)) {
            return false;
        }
        C4210a c4210a = (C4210a) obj;
        return AbstractC4428f.a(this.f36023a, c4210a.f36023a) && this.f36024b == c4210a.f36024b;
    }

    public final int hashCode() {
        int iD = (AbstractC4428f.d(this.f36023a) ^ 1000003) * 1000003;
        long j = this.f36024b;
        return iD ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        int i7 = this.f36023a;
        sb2.append(i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb2.append(", nextRequestWaitMillis=");
        return Z1.a.g(this.f36024b, "}", sb2);
    }
}
