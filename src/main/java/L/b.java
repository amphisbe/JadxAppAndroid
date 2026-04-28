package L;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5000b;

    public b(Object obj, Object obj2) {
        this.f4999a = obj;
        this.f5000b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f4999a, this.f4999a) && Objects.equals(bVar.f5000b, this.f5000b);
    }

    public final int hashCode() {
        Object obj = this.f4999a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f5000b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.f4999a + " " + this.f5000b + "}";
    }
}
