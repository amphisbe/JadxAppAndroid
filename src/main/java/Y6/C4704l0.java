package y6;

/* JADX INFO: renamed from: y6.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4704l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4706m0 f39681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4710o0 f39682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4708n0 f39683c;

    public C4704l0(C4706m0 c4706m0, C4710o0 c4710o0, C4708n0 c4708n0) {
        this.f39681a = c4706m0;
        this.f39682b = c4710o0;
        this.f39683c = c4708n0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4704l0)) {
            return false;
        }
        C4704l0 c4704l0 = (C4704l0) obj;
        return this.f39681a.equals(c4704l0.f39681a) && this.f39682b.equals(c4704l0.f39682b) && this.f39683c.equals(c4704l0.f39683c);
    }

    public final int hashCode() {
        return ((((this.f39681a.hashCode() ^ 1000003) * 1000003) ^ this.f39682b.hashCode()) * 1000003) ^ this.f39683c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f39681a + ", osData=" + this.f39682b + ", deviceData=" + this.f39683c + "}";
    }
}
