package ob;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends tb.x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35582e = AtomicIntegerFieldUpdater.newUpdater(J.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // tb.x, ob.p0
    public final void q(Object obj) {
        r(obj);
    }

    @Override // tb.x, ob.p0
    public final void r(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f35582e;
            int i7 = atomicIntegerFieldUpdater.get(this);
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC4469g.i(fc.a.t(this.f37689d), AbstractC4133C.y(obj));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
