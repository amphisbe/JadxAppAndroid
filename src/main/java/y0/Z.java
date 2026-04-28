package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements InterfaceC4644f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z f39030d = new Z(new Y[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y[] f39032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39033c;

    public Z(Y... yArr) {
        this.f39032b = yArr;
        this.f39031a = yArr.length;
    }

    public final int a(Y y10) {
        for (int i7 = 0; i7 < this.f39031a; i7++) {
            if (this.f39032b[i7] == y10) {
                return i7;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Z.class != obj.getClass()) {
            return false;
        }
        Z z3 = (Z) obj;
        return this.f39031a == z3.f39031a && Arrays.equals(this.f39032b, z3.f39032b);
    }

    public final int hashCode() {
        if (this.f39033c == 0) {
            this.f39033c = Arrays.hashCode(this.f39032b);
        }
        return this.f39033c;
    }
}
