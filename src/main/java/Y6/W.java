package y6;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class W extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f39549c;

    public W(String str, int i7, List list) {
        this.f39547a = str;
        this.f39548b = i7;
        this.f39549c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B0)) {
            return false;
        }
        B0 b02 = (B0) obj;
        if (this.f39547a.equals(((W) b02).f39547a)) {
            W w9 = (W) b02;
            if (this.f39548b == w9.f39548b && this.f39549c.equals(w9.f39549c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f39547a.hashCode() ^ 1000003) * 1000003) ^ this.f39548b) * 1000003) ^ this.f39549c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f39547a + ", importance=" + this.f39548b + ", frames=" + this.f39549c + "}";
    }
}
