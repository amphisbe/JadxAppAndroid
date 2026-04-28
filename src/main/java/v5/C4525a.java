package v5;

import m.AbstractC3879d;

/* JADX INFO: renamed from: v5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4525a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4525a f38184f = new C4525a(200, 10000, 81920, 10485760, 604800000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f38189e;

    public C4525a(int i7, int i9, int i10, long j, long j9) {
        this.f38185a = j;
        this.f38186b = i7;
        this.f38187c = i9;
        this.f38188d = j9;
        this.f38189e = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4525a)) {
            return false;
        }
        C4525a c4525a = (C4525a) obj;
        return this.f38185a == c4525a.f38185a && this.f38186b == c4525a.f38186b && this.f38187c == c4525a.f38187c && this.f38188d == c4525a.f38188d && this.f38189e == c4525a.f38189e;
    }

    public final int hashCode() {
        long j = this.f38185a;
        int i7 = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f38186b) * 1000003) ^ this.f38187c) * 1000003;
        long j9 = this.f38188d;
        return ((i7 ^ ((int) ((j9 >>> 32) ^ j9))) * 1000003) ^ this.f38189e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f38185a);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f38186b);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f38187c);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f38188d);
        sb2.append(", maxBlobByteSizePerRow=");
        return AbstractC3879d.p(sb2, this.f38189e, "}");
    }
}
