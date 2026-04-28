package tb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ob.v0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class y extends AbstractC4464b implements v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f37690d = AtomicIntegerFieldUpdater.newUpdater(y.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37691c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public y(long j, y yVar, int i7) {
        super(yVar);
        this.f37691c = j;
        this.cleanedAndPointers$volatile = i7 << 16;
    }

    @Override // tb.AbstractC4464b
    public final boolean d() {
        return f37690d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f37690d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i7, N9.i iVar);

    public final void i() {
        if (f37690d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        do {
            atomicIntegerFieldUpdater = f37690d;
            i7 = atomicIntegerFieldUpdater.get(this);
            if (i7 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, 65536 + i7));
        return true;
    }
}
