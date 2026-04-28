package rb;

import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: rb.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4356B implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f36985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f36986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36987c;

    public C4356B(Ref.IntRef intRef, InterfaceC4369f interfaceC4369f, Object obj) {
        this.f36985a = intRef;
        this.f36986b = interfaceC4369f;
        this.f36987c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // rb.InterfaceC4369f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, N9.d r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof rb.C4355A
            if (r0 == 0) goto L13
            r0 = r8
            rb.A r0 = (rb.C4355A) r0
            int r1 = r0.f36984c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36984c = r1
            goto L18
        L13:
            rb.A r0 = new rb.A
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f36982a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f36984c
            J9.A r3 = J9.A.f4453a
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r5) goto L2c
            I4.d.u(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            I4.d.u(r8)
            goto L4f
        L38:
            I4.d.u(r8)
            kotlin.jvm.internal.Ref$IntRef r8 = r6.f36985a
            int r2 = r8.element
            int r2 = r2 + r4
            r8.element = r2
            rb.f r8 = r6.f36986b
            if (r2 >= r4) goto L50
            r0.f36984c = r4
            java.lang.Object r7 = r8.emit(r7, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            return r3
        L50:
            r0.f36984c = r5
            java.lang.Object r2 = r6.f36987c
            rb.AbstractC4360F.a(r8, r7, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4356B.emit(java.lang.Object, N9.d):java.lang.Object");
    }
}
