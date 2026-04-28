package rb;

/* JADX INFO: renamed from: rb.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4359E extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4368e f36996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P9.j f36997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4359E(InterfaceC4368e interfaceC4368e, W9.q qVar, N9.d dVar) {
        super(2, dVar);
        this.f36996c = interfaceC4368e;
        this.f36997d = (P9.j) qVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P9.j, W9.q] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4359E c4359e = new C4359E(this.f36996c, this.f36997d, dVar);
        c4359e.f36995b = obj;
        return c4359e;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4359E) create((InterfaceC4369f) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Type inference failed for: r4v0, types: [P9.j, W9.q] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r5.f36994a
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r5.f36995b
            rb.D r0 = (rb.C4358D) r0
            I4.d.u(r6)     // Catch: sb.C4420a -> L11
            goto L3c
        L11:
            r6 = move-exception
            goto L38
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            I4.d.u(r6)
            java.lang.Object r6 = r5.f36995b
            rb.f r6 = (rb.InterfaceC4369f) r6
            rb.e r1 = r5.f36996c
            rb.D r3 = new rb.D
            P9.j r4 = r5.f36997d
            r3.<init>(r4, r6)
            r5.f36995b = r3     // Catch: sb.C4420a -> L36
            r5.f36994a = r2     // Catch: sb.C4420a -> L36
            java.lang.Object r6 = r1.collect(r3, r5)     // Catch: sb.C4420a -> L36
            if (r6 != r0) goto L3c
            return r0
        L36:
            r6 = move-exception
            r0 = r3
        L38:
            java.lang.Object r1 = r6.f37296a
            if (r1 != r0) goto L3f
        L3c:
            J9.A r6 = J9.A.f4453a
            return r6
        L3f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4359E.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
