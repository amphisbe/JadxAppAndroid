package rb;

import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: rb.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4386x implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f37152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0.v f37154c;

    public C4386x(Ref.BooleanRef booleanRef, InterfaceC4369f interfaceC4369f, k0.v vVar) {
        this.f37152a = booleanRef;
        this.f37153b = interfaceC4369f;
        this.f37154c = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // rb.InterfaceC4369f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, N9.d r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof rb.C4385w
            if (r0 == 0) goto L13
            r0 = r9
            rb.w r0 = (rb.C4385w) r0
            int r1 = r0.f37151e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37151e = r1
            goto L18
        L13:
            rb.w r0 = new rb.w
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f37149c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37151e
            J9.A r3 = J9.A.f4453a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            I4.d.u(r9)
            goto L84
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            java.lang.Object r8 = r0.f37148b
            rb.x r2 = r0.f37147a
            I4.d.u(r9)
            goto L68
        L3f:
            I4.d.u(r9)
            goto L57
        L43:
            I4.d.u(r9)
            kotlin.jvm.internal.Ref$BooleanRef r9 = r7.f37152a
            boolean r9 = r9.element
            if (r9 == 0) goto L58
            r0.f37151e = r6
            rb.f r9 = r7.f37153b
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L57
            return r1
        L57:
            return r3
        L58:
            r0.f37147a = r7
            r0.f37148b = r8
            r0.f37151e = r5
            k0.v r9 = r7.f37154c
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto L67
            return r1
        L67:
            r2 = r7
        L68:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L84
            kotlin.jvm.internal.Ref$BooleanRef r9 = r2.f37152a
            r9.element = r6
            r9 = 0
            r0.f37147a = r9
            r0.f37148b = r9
            r0.f37151e = r4
            rb.f r9 = r2.f37153b
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L84
            return r1
        L84:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4386x.emit(java.lang.Object, N9.d):java.lang.Object");
    }
}
