package q2;

/* JADX INFO: renamed from: q2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4244a extends I4.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36167b;

    public C4244a(int i7) {
        this.f36167b = i7;
        if (i7 <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4244a) {
            if (this.f36167b == ((C4244a) obj).f36167b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36167b;
    }

    public final String toString() {
        return String.valueOf(this.f36167b);
    }
}
