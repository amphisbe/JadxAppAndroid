package y6;

/* JADX INFO: renamed from: y6.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4682a0 extends D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39573d;

    public C4682a0(int i7, int i9, String str, boolean z3) {
        this.f39570a = str;
        this.f39571b = i7;
        this.f39572c = i9;
        this.f39573d = z3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D0)) {
            return false;
        }
        D0 d02 = (D0) obj;
        if (this.f39570a.equals(((C4682a0) d02).f39570a)) {
            C4682a0 c4682a0 = (C4682a0) d02;
            if (this.f39571b == c4682a0.f39571b && this.f39572c == c4682a0.f39572c && this.f39573d == c4682a0.f39573d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f39570a.hashCode() ^ 1000003) * 1000003) ^ this.f39571b) * 1000003) ^ this.f39572c) * 1000003) ^ (this.f39573d ? 1231 : 1237);
    }

    public final String toString() {
        return "ProcessDetails{processName=" + this.f39570a + ", pid=" + this.f39571b + ", importance=" + this.f39572c + ", defaultProcess=" + this.f39573d + "}";
    }
}
