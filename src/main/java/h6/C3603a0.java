package h6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: h6.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3603a0 implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f32693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f32694b;

    public C3603a0(Comparator comparator, Object[] objArr) {
        this.f32693a = comparator;
        this.f32694b = objArr;
    }

    public Object readResolve() {
        AbstractC3622t.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        Comparator comparator = this.f32693a;
        comparator.getClass();
        Object[] objArr = this.f32694b;
        int length = objArr.length;
        AbstractC3622t.b(length, objArr);
        if (4 < length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, E.d(4, length));
        }
        System.arraycopy(objArr, 0, objArrCopyOf, 0, length);
        s0 s0VarP = AbstractC3605b0.p(comparator, length, objArrCopyOf);
        s0VarP.f32763f.size();
        return s0VarP;
    }
}
