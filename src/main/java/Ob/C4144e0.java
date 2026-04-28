package ob;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ob.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4144e0 extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Lambda f35619b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4144e0(W9.a aVar, N9.d dVar) {
        super(2, dVar);
        this.f35619b = (Lambda) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [W9.a, kotlin.jvm.internal.Lambda] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4144e0 c4144e0 = new C4144e0(this.f35619b, dVar);
        c4144e0.f35618a = obj;
        return c4144e0;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4144e0) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        return r0.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r1.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        throw r5;
     */
    /* JADX WARN: Type inference failed for: r0v1, types: [W9.a, kotlin.jvm.internal.Lambda] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            O9.a r0 = O9.a.f6161a
            I4.d.u(r5)
            java.lang.Object r5 = r4.f35618a
            ob.A r5 = (ob.InterfaceC4131A) r5
            N9.i r5 = r5.getCoroutineContext()
            kotlin.jvm.internal.Lambda r0 = r4.f35619b
            ob.B0 r1 = new ob.B0     // Catch: java.lang.InterruptedException -> L41
            r1.<init>()     // Catch: java.lang.InterruptedException -> L41
            ob.h0 r5 = ob.AbstractC4133C.q(r5)     // Catch: java.lang.InterruptedException -> L41
            ob.O r5 = ob.AbstractC4133C.t(r5, r1)     // Catch: java.lang.InterruptedException -> L41
            r1.f35558f = r5     // Catch: java.lang.InterruptedException -> L41
        L1e:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = ob.B0.f35556g     // Catch: java.lang.InterruptedException -> L41
            int r2 = r5.get(r1)     // Catch: java.lang.InterruptedException -> L41
            if (r2 == 0) goto L32
            r5 = 2
            if (r2 == r5) goto L39
            r5 = 3
            if (r2 != r5) goto L2d
            goto L39
        L2d:
            ob.B0.l(r2)     // Catch: java.lang.InterruptedException -> L41
            r5 = 0
            throw r5     // Catch: java.lang.InterruptedException -> L41
        L32:
            r3 = 0
            boolean r5 = r5.compareAndSet(r1, r2, r3)     // Catch: java.lang.InterruptedException -> L41
            if (r5 == 0) goto L1e
        L39:
            java.lang.Object r5 = r0.invoke()     // Catch: java.lang.Throwable -> L43
            r1.k()     // Catch: java.lang.InterruptedException -> L41
            return r5
        L41:
            r5 = move-exception
            goto L48
        L43:
            r5 = move-exception
            r1.k()     // Catch: java.lang.InterruptedException -> L41
            throw r5     // Catch: java.lang.InterruptedException -> L41
        L48:
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Blocking call was interrupted due to parent cancellation"
            r0.<init>(r1)
            java.lang.Throwable r5 = r0.initCause(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.C4144e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
