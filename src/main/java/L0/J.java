package L0;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5042b;

    public J(int i7, boolean z3) {
        this.f5041a = i7;
        this.f5042b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || J.class != obj.getClass()) {
            return false;
        }
        J j = (J) obj;
        return this.f5041a == j.f5041a && this.f5042b == j.f5042b;
    }

    public final int hashCode() {
        return (this.f5041a * 31) + (this.f5042b ? 1 : 0);
    }
}
