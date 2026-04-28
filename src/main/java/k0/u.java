package k0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K f33647c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(K k, N9.d dVar) {
        super(2, dVar);
        this.f33647c = k;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        u uVar = new u(this.f33647c, dVar);
        uVar.f33646b = obj;
        return uVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((r) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[RETURN] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r6.f33645a
            J9.A r2 = J9.A.f4453a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto L17
            if (r1 != r3) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            I4.d.u(r7)
            goto L78
        L1b:
            I4.d.u(r7)
            java.lang.Object r7 = r6.f33646b
            k0.r r7 = (k0.r) r7
            boolean r1 = r7 instanceof k0.p
            k0.K r5 = r6.f33647c
            if (r1 == 0) goto L69
            k0.p r7 = (k0.p) r7
            r6.f33645a = r4
            rb.c0 r1 = r5.f33607g
            java.lang.Object r1 = r1.getValue()
            k0.L r1 = (k0.L) r1
            boolean r3 = r1 instanceof k0.C3737c
            if (r3 == 0) goto L39
            goto L5d
        L39:
            boolean r3 = r1 instanceof k0.C3746l
            if (r3 == 0) goto L4a
            k0.L r7 = r7.f33638a
            if (r1 != r7) goto L48
            java.lang.Object r7 = r5.f(r6)
            if (r7 != r0) goto L48
            goto L5e
        L48:
            r7 = r2
            goto L5e
        L4a:
            k0.M r7 = k0.M.f33610a
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r7 == 0) goto L59
            java.lang.Object r7 = r5.f(r6)
            if (r7 != r0) goto L48
            goto L5e
        L59:
            boolean r7 = r1 instanceof k0.C3745k
            if (r7 != 0) goto L61
        L5d:
            goto L48
        L5e:
            if (r7 != r0) goto L78
            return r0
        L61:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't read in final state."
            r7.<init>(r0)
            throw r7
        L69:
            boolean r1 = r7 instanceof k0.q
            if (r1 == 0) goto L78
            k0.q r7 = (k0.q) r7
            r6.f33645a = r3
            java.lang.Object r7 = k0.K.b(r5, r7, r6)
            if (r7 != r0) goto L78
            return r0
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
