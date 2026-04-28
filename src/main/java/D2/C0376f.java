package D2;

import java.security.MessageDigest;

/* JADX INFO: renamed from: D2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0376f implements B2.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B2.e f1277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B2.e f1278c;

    public C0376f(B2.e eVar, B2.e eVar2) {
        this.f1277b = eVar;
        this.f1278c = eVar2;
    }

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        this.f1277b.b(messageDigest);
        this.f1278c.b(messageDigest);
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof C0376f)) {
            return false;
        }
        C0376f c0376f = (C0376f) obj;
        return this.f1277b.equals(c0376f.f1277b) && this.f1278c.equals(c0376f.f1278c);
    }

    @Override // B2.e
    public final int hashCode() {
        return this.f1278c.hashCode() + (this.f1277b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f1277b + ", signature=" + this.f1278c + '}';
    }
}
