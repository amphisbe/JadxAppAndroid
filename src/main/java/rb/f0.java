package rb;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4369f f37082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P9.j f37083b;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(InterfaceC4369f interfaceC4369f, W9.p pVar) {
        this.f37082a = interfaceC4369f;
        this.f37083b = (P9.j) pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [P9.c] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4, types: [P9.j, W9.p] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(P9.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof rb.e0
            if (r0 == 0) goto L13
            r0 = r8
            rb.e0 r0 = (rb.e0) r0
            int r1 = r0.f37081e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37081e = r1
            goto L18
        L13:
            rb.e0 r0 = new rb.e0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f37079c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37081e
            J9.A r3 = J9.A.f4453a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            I4.d.u(r8)
            goto L75
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            sb.s r2 = r0.f37078b
            rb.f0 r5 = r0.f37077a
            I4.d.u(r8)     // Catch: java.lang.Throwable -> L3c
            goto L5c
        L3c:
            r8 = move-exception
            goto L76
        L3e:
            I4.d.u(r8)
            sb.s r2 = new sb.s
            rb.f r8 = r7.f37082a
            N9.i r6 = r0.getContext()
            r2.<init>(r8, r6)
            P9.j r8 = r7.f37083b     // Catch: java.lang.Throwable -> L3c
            r0.f37077a = r7     // Catch: java.lang.Throwable -> L3c
            r0.f37078b = r2     // Catch: java.lang.Throwable -> L3c
            r0.f37081e = r5     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r8 = r8.invoke(r2, r0)     // Catch: java.lang.Throwable -> L3c
            if (r8 != r1) goto L5b
            return r1
        L5b:
            r5 = r7
        L5c:
            r2.releaseIntercepted()
            rb.f r8 = r5.f37082a
            boolean r2 = r8 instanceof rb.f0
            if (r2 == 0) goto L75
            rb.f0 r8 = (rb.f0) r8
            r2 = 0
            r0.f37077a = r2
            r0.f37078b = r2
            r0.f37081e = r4
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L75
            return r1
        L75:
            return r3
        L76:
            r2.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.f0.a(P9.c):java.lang.Object");
    }

    @Override // rb.InterfaceC4369f
    public final Object emit(Object obj, N9.d dVar) {
        return this.f37082a.emit(obj, dVar);
    }
}
