package ob;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ob.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4164t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35657b = AtomicIntegerFieldUpdater.newUpdater(C4164t.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f35658a;

    public C4164t(boolean z3, Throwable th) {
        this.f35658a = th;
        this._handled$volatile = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f35658a + ']';
    }
}
