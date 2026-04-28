package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39194c;

    public r() {
        this.f39193b = false;
        this.f39194c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f39194c == rVar.f39194c && this.f39193b == rVar.f39193b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f39193b), Boolean.valueOf(this.f39194c)});
    }

    public r(boolean z3) {
        this.f39193b = true;
        this.f39194c = z3;
    }
}
