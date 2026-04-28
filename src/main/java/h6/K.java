package h6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class K implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f32669a;

    public K(Object[] objArr) {
        this.f32669a = objArr;
    }

    public Object readResolve() {
        return M.o(this.f32669a);
    }
}
