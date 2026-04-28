package y0;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4651m f38986a;

    public N(C4651m c4651m) {
        this.f38986a = c4651m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof N) {
            return this.f38986a.equals(((N) obj).f38986a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38986a.hashCode();
    }
}
