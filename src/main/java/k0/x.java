package k0;

import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes.dex */
public final class x implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f33654b;

    public /* synthetic */ x(InterfaceC4369f interfaceC4369f, int i7) {
        this.f33653a = i7;
        this.f33654b = interfaceC4369f;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // rb.InterfaceC4369f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, N9.d r6) throws java.lang.Throwable {
        /*
            r4 = this;
            int r0 = r4.f33653a
            switch(r0) {
                case 0: goto L47;
                default: goto L5;
            }
        L5:
            boolean r0 = r6 instanceof rb.M
            if (r0 == 0) goto L18
            r0 = r6
            rb.M r0 = (rb.M) r0
            int r1 = r0.f37020b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f37020b = r1
            goto L1d
        L18:
            rb.M r0 = new rb.M
            r0.<init>(r4, r6)
        L1d:
            java.lang.Object r6 = r0.f37019a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37020b
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            I4.d.u(r6)
            goto L44
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            I4.d.u(r6)
            if (r5 == 0) goto L44
            r0.f37020b = r3
            rb.f r6 = r4.f33654b
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L44
            goto L46
        L44:
            J9.A r1 = J9.A.f4453a
        L46:
            return r1
        L47:
            boolean r0 = r6 instanceof k0.w
            if (r0 == 0) goto L5a
            r0 = r6
            k0.w r0 = (k0.w) r0
            int r1 = r0.f33651b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L5a
            int r1 = r1 - r2
            r0.f33651b = r1
            goto L5f
        L5a:
            k0.w r0 = new k0.w
            r0.<init>(r4, r6)
        L5f:
            java.lang.Object r6 = r0.f33650a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33651b
            r3 = 1
            if (r2 == 0) goto L76
            if (r2 != r3) goto L6e
            I4.d.u(r6)
            goto L96
        L6e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L76:
            I4.d.u(r6)
            k0.L r5 = (k0.L) r5
            boolean r6 = r5 instanceof k0.C3746l
            if (r6 != 0) goto Lb0
            boolean r6 = r5 instanceof k0.C3745k
            if (r6 != 0) goto Lab
            boolean r6 = r5 instanceof k0.C3737c
            if (r6 == 0) goto L99
            k0.c r5 = (k0.C3737c) r5
            java.lang.Object r5 = r5.f33611a
            r0.f33651b = r3
            rb.f r6 = r4.f33654b
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L96
            goto L98
        L96:
            J9.A r1 = J9.A.f4453a
        L98:
            return r1
        L99:
            boolean r5 = r5 instanceof k0.M
            if (r5 == 0) goto La5
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r5.<init>(r6)
            throw r5
        La5:
            A0.f r5 = new A0.f
            r5.<init>()
            throw r5
        Lab:
            k0.k r5 = (k0.C3745k) r5
            java.lang.Throwable r5 = r5.f33629a
            throw r5
        Lb0:
            k0.l r5 = (k0.C3746l) r5
            java.lang.Throwable r5 = r5.f33630a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.x.emit(java.lang.Object, N9.d):java.lang.Object");
    }
}
