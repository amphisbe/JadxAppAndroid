package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class T extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39000c;

    public T() {
        this.f38999b = false;
        this.f39000c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T)) {
            return false;
        }
        T t10 = (T) obj;
        return this.f39000c == t10.f39000c && this.f38999b == t10.f38999b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f38999b), Boolean.valueOf(this.f39000c)});
    }

    public T(boolean z3) {
        this.f38999b = true;
        this.f39000c = z3;
    }
}
