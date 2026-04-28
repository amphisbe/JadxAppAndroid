package xb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends h implements InterfaceC4636a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38886h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public c(boolean z3) {
        super(1, z3 ? 1 : 0);
        this.owner$volatile = z3 ? null : d.f38887a;
    }

    public final boolean c() {
        return Math.max(h.f38894g.get(this), 0) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        r3.n(r4, r6.f38896b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(P9.c r7) {
        /*
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = xb.h.f38894g
            int r1 = r0.get(r6)
            int r2 = r6.f38895a
            if (r1 <= r2) goto L17
        La:
            int r1 = r0.get(r6)
            if (r1 <= r2) goto L0
            boolean r1 = r0.compareAndSet(r6, r1, r2)
            if (r1 == 0) goto La
            goto L0
        L17:
            r3 = 1
            if (r1 > 0) goto L1c
            r1 = r3
            goto L2b
        L1c:
            int r4 = r1 + (-1)
            boolean r1 = r0.compareAndSet(r6, r1, r4)
            if (r1 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = xb.c.f38886h
            r4 = 0
            r1.set(r6, r4)
            r1 = 0
        L2b:
            J9.A r4 = J9.A.f4453a
            if (r1 == 0) goto L88
            if (r1 == r3) goto L48
            r7 = 2
            if (r1 == r7) goto L3c
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            r7.<init>(r0)
            throw r7
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "This mutex is already locked by the specified owner: null"
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L48:
            N9.d r1 = fc.a.t(r7)
            ob.k r1 = ob.AbstractC4133C.r(r1)
            xb.b r3 = new xb.b     // Catch: java.lang.Throwable -> L83
            r3.<init>(r6, r1)     // Catch: java.lang.Throwable -> L83
        L55:
            int r5 = r0.getAndDecrement(r6)     // Catch: java.lang.Throwable -> L83
            if (r5 > r2) goto L55
            if (r5 <= 0) goto L63
            h4.c r0 = r6.f38896b     // Catch: java.lang.Throwable -> L83
            r3.n(r4, r0)     // Catch: java.lang.Throwable -> L83
            goto L6e
        L63:
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.coroutines.Waiter"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r5)     // Catch: java.lang.Throwable -> L83
            boolean r5 = r6.a(r3)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L55
        L6e:
            java.lang.Object r0 = r1.r()
            O9.a r1 = O9.a.f6161a
            if (r0 != r1) goto L7b
            java.lang.String r2 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
        L7b:
            if (r0 != r1) goto L7e
            goto L7f
        L7e:
            r0 = r4
        L7f:
            if (r0 != r1) goto L88
            r4 = r0
            goto L88
        L83:
            r7 = move-exception
            r1.z()
            throw r7
        L88:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xb.c.d(P9.c):java.lang.Object");
    }

    public final void e(Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38886h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            G1.a aVar = d.f38887a;
            if (obj2 != aVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, aVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    b();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + AbstractC4133C.p(this) + "[isLocked=" + c() + ",owner=" + f38886h.get(this) + ']';
    }
}
