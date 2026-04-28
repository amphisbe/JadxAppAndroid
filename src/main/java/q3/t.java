package q3;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f36236b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, N9.d dVar) {
        super(2, dVar);
        this.f36236b = yVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new t(this.f36236b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r9.f36235a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            I4.d.u(r10)
            goto L82
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L19:
            I4.d.u(r10)
            goto L2b
        L1d:
            I4.d.u(r10)
            r9.f36235a = r3
            r3 = 600(0x258, double:2.964E-321)
            java.lang.Object r10 = ob.AbstractC4133C.k(r3, r9)
            if (r10 != r0) goto L2b
            return r0
        L2b:
            q3.y r10 = r9.f36236b
            androidx.lifecycle.Lifecycle r3 = r10.getLifecycle()
            java.lang.String r1 = "<get-lifecycle>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.RESUMED
            vb.e r1 = ob.M.f35587a
            ob.r0 r1 = tb.r.f37683a
            ob.r0 r6 = r1.l()
            N9.i r1 = r9.getContext()
            boolean r5 = r6.isDispatchNeeded(r1)
            if (r5 != 0) goto L73
            androidx.lifecycle.Lifecycle$State r1 = r3.getState()
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 == r7) goto L6d
            androidx.lifecycle.Lifecycle$State r1 = r3.getState()
            int r1 = r1.compareTo(r4)
            if (r1 < 0) goto L73
            java.util.ArrayList r0 = r10.f36263M
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
            r0 = 0
            r10.p(r0)
            goto L82
        L69:
            r0 = -1
            r10.f36264N = r0
            goto L82
        L6d:
            androidx.lifecycle.LifecycleDestroyedException r10 = new androidx.lifecycle.LifecycleDestroyedException
            r10.<init>()
            throw r10
        L73:
            q3.s r7 = new q3.s
            r7.<init>(r10)
            r9.f36235a = r2
            r8 = r9
            java.lang.Object r10 = androidx.view.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L82
            return r0
        L82:
            J9.A r10 = J9.A.f4453a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
