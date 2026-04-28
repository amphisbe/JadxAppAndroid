package rb;

import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: rb.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4384v implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f37146b;

    public C4384v(InterfaceC4369f interfaceC4369f, Ref.ObjectRef objectRef) {
        this.f37145a = interfaceC4369f;
        this.f37146b = objectRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable] */
    @Override // rb.InterfaceC4369f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, N9.d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof rb.C4383u
            if (r0 == 0) goto L13
            r0 = r6
            rb.u r0 = (rb.C4383u) r0
            int r1 = r0.f37144d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37144d = r1
            goto L18
        L13:
            rb.u r0 = new rb.u
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f37142b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37144d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            rb.v r5 = r0.f37141a
            I4.d.u(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r6 = move-exception
            goto L48
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            I4.d.u(r6)
            rb.f r6 = r4.f37145a     // Catch: java.lang.Throwable -> L46
            r0.f37141a = r4     // Catch: java.lang.Throwable -> L46
            r0.f37144d = r3     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L46
            if (r5 != r1) goto L43
            return r1
        L43:
            J9.A r5 = J9.A.f4453a
            return r5
        L46:
            r6 = move-exception
            r5 = r4
        L48:
            kotlin.jvm.internal.Ref$ObjectRef r5 = r5.f37146b
            r5.element = r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4384v.emit(java.lang.Object, N9.d):java.lang.Object");
    }
}
