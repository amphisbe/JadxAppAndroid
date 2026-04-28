package K9;

import aa.C0710f;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s extends r {
    public static final int r0(int i7, List list) {
        if (i7 >= 0 && i7 <= p.e0(list)) {
            return p.e0(list) - i7;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Element index ", " must be in range [");
        sbQ.append(new C0710f(0, p.e0(list), 1));
        sbQ.append("].");
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    public static final int s0(int i7, List list) {
        if (i7 >= 0 && i7 <= list.size()) {
            return list.size() - i7;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Position index ", " must be in range [");
        sbQ.append(new C0710f(0, list.size(), 1));
        sbQ.append("].");
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    public static void t0(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Collections.reverse(list);
    }
}
