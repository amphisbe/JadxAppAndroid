package K9;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends Yb.l {
    public static ArrayList d0(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C0524h(elements, true));
    }

    public static int e0(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.size() - 1;
    }

    public static List f0(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length > 0 ? Yb.d.I(elements) : w.f4882a;
    }

    public static List g0(Object obj) {
        return obj != null ? Yb.l.X(obj) : w.f4882a;
    }

    public static ArrayList h0(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C0524h(elements, true));
    }

    public static final List i0(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : Yb.l.X(list.get(0)) : w.f4882a;
    }

    public static void j0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
