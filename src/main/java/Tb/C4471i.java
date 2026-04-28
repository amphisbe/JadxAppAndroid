package tb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ob.AbstractC4167w;
import ob.C4155k;
import ob.E;
import ob.H;
import ob.O;

/* JADX INFO: renamed from: tb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4471i extends AbstractC4167w implements H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f37663g = AtomicIntegerFieldUpdater.newUpdater(C4471i.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f37664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC4167w f37665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4476n f37668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f37669f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public C4471i(AbstractC4167w abstractC4167w, int i7, String str) {
        H h9 = abstractC4167w instanceof H ? (H) abstractC4167w : null;
        this.f37664a = h9 == null ? E.f35572a : h9;
        this.f37665b = abstractC4167w;
        this.f37666c = i7;
        this.f37667d = str;
        this.f37668e = new C4476n();
        this.f37669f = new Object();
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        Runnable runnableL;
        this.f37668e.a(runnable);
        if (f37663g.get(this) >= this.f37666c || !m() || (runnableL = l()) == null) {
            return;
        }
        this.f37665b.dispatch(this, new j6.b(16, this, runnableL, false));
    }

    @Override // ob.AbstractC4167w
    public final void dispatchYield(N9.i iVar, Runnable runnable) {
        Runnable runnableL;
        this.f37668e.a(runnable);
        if (f37663g.get(this) >= this.f37666c || !m() || (runnableL = l()) == null) {
            return;
        }
        this.f37665b.dispatchYield(this, new j6.b(16, this, runnableL, false));
    }

    @Override // ob.H
    public final O e(long j, Runnable runnable, N9.i iVar) {
        return this.f37664a.e(j, runnable, iVar);
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        this.f37664a.f(j, c4155k);
    }

    public final Runnable l() {
        while (true) {
            Runnable runnable = (Runnable) this.f37668e.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f37669f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f37663g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f37668e.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        AbstractC4469g.c(i7);
        return i7 >= this.f37666c ? str != null ? new u(this, str) : this : super.limitedParallelism(i7, str);
    }

    public final boolean m() {
        synchronized (this.f37669f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f37663g;
            if (atomicIntegerFieldUpdater.get(this) >= this.f37666c) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        String str = this.f37667d;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37665b);
        sb2.append(".limitedParallelism(");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f37666c, ')');
    }
}
