package y0;

import h6.l0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements InterfaceC4644f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f39109b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h6.M f39110a;

    static {
        h6.I i7 = h6.M.f32673b;
        f39109b = new g0(l0.f32726e);
    }

    public g0(List list) {
        this.f39110a = h6.M.n(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        return this.f39110a.equals(((g0) obj).f39110a);
    }

    public final int hashCode() {
        return this.f39110a.hashCode();
    }
}
