package h6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends k0 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f32722a = new j0();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f32722a;
    }

    @Override // h6.k0
    public final k0 a() {
        return t0.f32764a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
