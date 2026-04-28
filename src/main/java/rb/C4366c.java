package rb;

import qb.EnumC4291a;

/* JADX INFO: renamed from: rb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4366c extends C4367d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final P9.j f37068f;

    /* JADX WARN: Multi-variable type inference failed */
    public C4366c(W9.p pVar, N9.i iVar, int i7, EnumC4291a enumC4291a) {
        super(pVar, iVar, i7, enumC4291a);
        this.f37068f = (P9.j) pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // rb.C4367d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(qb.x r5, N9.d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof rb.C4365b
            if (r0 == 0) goto L13
            r0 = r6
            rb.b r0 = (rb.C4365b) r0
            int r1 = r0.f37059d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37059d = r1
            goto L1a
        L13:
            rb.b r0 = new rb.b
            P9.c r6 = (P9.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f37057b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37059d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            qb.x r5 = r0.f37056a
            I4.d.u(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            I4.d.u(r6)
            r0.f37056a = r5
            r0.f37059d = r3
            java.lang.Object r6 = super.b(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            qb.w r5 = (qb.w) r5
            qb.j r5 = r5.f36522d
            boolean r5 = r5.x()
            if (r5 == 0) goto L4e
            J9.A r5 = J9.A.f4453a
            return r5
        L4e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4366c.b(qb.x, N9.d):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.p] */
    @Override // rb.C4367d
    public final C4367d c(N9.i iVar, int i7, EnumC4291a enumC4291a) {
        return new C4366c(this.f37068f, iVar, i7, enumC4291a);
    }
}
