package l5;

/* JADX INFO: renamed from: l5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3844a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f34140b;

    public C3844a(Object obj, c cVar) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f34139a = obj;
        this.f34140b = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3844a)) {
            return false;
        }
        C3844a c3844a = (C3844a) obj;
        c3844a.getClass();
        return this.f34139a.equals(c3844a.f34139a) && this.f34140b.equals(c3844a.f34140b);
    }

    public final int hashCode() {
        return (this.f34140b.hashCode() ^ (((1000003 * 1000003) ^ this.f34139a.hashCode()) * 1000003)) * (-721379959);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f34139a + ", priority=" + this.f34140b + ", productData=null, eventContext=null}";
    }
}
