package v5;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o5.i f38191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o5.h f38192c;

    public b(long j, o5.i iVar, o5.h hVar) {
        this.f38190a = j;
        this.f38191b = iVar;
        this.f38192c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f38190a == bVar.f38190a && this.f38191b.equals(bVar.f38191b) && this.f38192c.equals(bVar.f38192c);
    }

    public final int hashCode() {
        long j = this.f38190a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f38191b.hashCode()) * 1000003) ^ this.f38192c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f38190a + ", transportContext=" + this.f38191b + ", event=" + this.f38192c + "}";
    }
}
