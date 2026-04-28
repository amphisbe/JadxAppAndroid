package y0;

import h6.AbstractC3622t;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements InterfaceC4644f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4652n f39052c = new C4652n(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f39053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h6.M f39054b;

    public b0(Y y10) {
        this.f39053a = y10;
        AbstractC3622t.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i7 = 0;
        int i9 = 0;
        while (i7 < y10.f39027a) {
            Integer numValueOf = Integer.valueOf(i7);
            int i10 = i9 + 1;
            if (objArrCopyOf.length < i10) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, h6.E.d(objArrCopyOf.length, i10));
            }
            objArrCopyOf[i9] = numValueOf;
            i7++;
            i9 = i10;
        }
        this.f39054b = h6.M.l(i9, objArrCopyOf);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f39053a.equals(b0Var.f39053a) && this.f39054b.equals(b0Var.f39054b);
    }

    public final int hashCode() {
        return (this.f39054b.hashCode() * 31) + this.f39053a.hashCode();
    }

    public b0(Y y10, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= y10.f39027a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f39053a = y10;
        this.f39054b = h6.M.n(list);
    }
}
