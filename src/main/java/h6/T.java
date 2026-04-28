package h6;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class T extends AbstractC3621s implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient q0 f32684d;

    public T(q0 q0Var, int i7) {
        this.f32684d = q0Var;
    }

    @Override // h6.r
    public final Map a() {
        return this.f32684d;
    }

    @Override // h6.r
    public final boolean b(Object obj) {
        return obj != null && super.b(obj);
    }

    @Override // h6.r
    public final Map c() {
        throw new AssertionError("should never be called");
    }
}
