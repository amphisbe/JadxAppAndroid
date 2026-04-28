package tb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: tb.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4476n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37674a = AtomicReferenceFieldUpdater.newUpdater(C4476n.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C4478p(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37674a;
            C4478p c4478p = (C4478p) atomicReferenceFieldUpdater.get(this);
            int iA = c4478p.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                C4478p c4478pC = c4478p.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c4478p, c4478pC) && atomicReferenceFieldUpdater.get(this) == c4478p) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37674a;
            C4478p c4478p = (C4478p) atomicReferenceFieldUpdater.get(this);
            if (c4478p.b()) {
                return;
            }
            C4478p c4478pC = c4478p.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c4478p, c4478pC) && atomicReferenceFieldUpdater.get(this) == c4478p) {
            }
        }
    }

    public final int c() {
        C4478p c4478p = (C4478p) f37674a.get(this);
        c4478p.getClass();
        long j = C4478p.f37677f.get(c4478p);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37674a;
            C4478p c4478p = (C4478p) atomicReferenceFieldUpdater.get(this);
            Object objD = c4478p.d();
            if (objD != C4478p.f37678g) {
                return objD;
            }
            C4478p c4478pC = c4478p.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c4478p, c4478pC) && atomicReferenceFieldUpdater.get(this) == c4478p) {
            }
        }
    }
}
