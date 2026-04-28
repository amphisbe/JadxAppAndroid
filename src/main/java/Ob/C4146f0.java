package ob;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ob.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4146f0 extends l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35622f = AtomicIntegerFieldUpdater.newUpdater(C4146f0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4156k0 f35623e;

    public C4146f0(C4156k0 c4156k0) {
        this.f35623e = c4156k0;
    }

    @Override // ob.l0
    public final boolean i() {
        return true;
    }

    @Override // ob.l0
    public final void j(Throwable th) {
        if (f35622f.compareAndSet(this, 0, 1)) {
            this.f35623e.invoke(th);
        }
    }
}
