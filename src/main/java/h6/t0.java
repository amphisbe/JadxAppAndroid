package h6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 extends k0 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f32764a = new t0();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f32764a;
    }

    @Override // h6.k0
    public final k0 a() {
        return j0.f32722a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
