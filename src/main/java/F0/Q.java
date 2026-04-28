package F0;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q f2701b = new Q(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2702a;

    public Q(boolean z3) {
        this.f2702a = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Q.class == obj.getClass() && this.f2702a == ((Q) obj).f2702a;
    }

    public final int hashCode() {
        return !this.f2702a ? 1 : 0;
    }
}
