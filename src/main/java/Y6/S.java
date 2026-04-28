package y6;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class S extends C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f39530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f39531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f39532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f39533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f39534e;

    public S(List list, U u10, q0 q0Var, V v10, List list2) {
        this.f39530a = list;
        this.f39531b = u10;
        this.f39532c = q0Var;
        this.f39533d = v10;
        this.f39534e = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c02 = (C0) obj;
        List list = this.f39530a;
        if (list != null ? list.equals(((S) c02).f39530a) : ((S) c02).f39530a == null) {
            U u10 = this.f39531b;
            if (u10 != null ? u10.equals(((S) c02).f39531b) : ((S) c02).f39531b == null) {
                q0 q0Var = this.f39532c;
                if (q0Var != null ? q0Var.equals(((S) c02).f39532c) : ((S) c02).f39532c == null) {
                    S s3 = (S) c02;
                    if (this.f39533d.equals(s3.f39533d) && this.f39534e.equals(s3.f39534e)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        List list = this.f39530a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        U u10 = this.f39531b;
        int iHashCode2 = (iHashCode ^ (u10 == null ? 0 : u10.hashCode())) * 1000003;
        q0 q0Var = this.f39532c;
        return (((((q0Var != null ? q0Var.hashCode() : 0) ^ iHashCode2) * 1000003) ^ this.f39533d.hashCode()) * 1000003) ^ this.f39534e.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f39530a + ", exception=" + this.f39531b + ", appExitInfo=" + this.f39532c + ", signal=" + this.f39533d + ", binaries=" + this.f39534e + "}";
    }
}
