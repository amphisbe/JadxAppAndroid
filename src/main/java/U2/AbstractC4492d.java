package u2;

/* JADX INFO: renamed from: u2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4492d {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.lifecycle.LifecycleObserver, java.lang.Object, u2.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(androidx.view.Lifecycle r7, P9.c r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof u2.C4490b
            if (r0 == 0) goto L13
            r0 = r8
            u2.b r0 = (u2.C4490b) r0
            int r1 = r0.f37758d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37758d = r1
            goto L18
        L13:
            u2.b r0 = new u2.b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f37757c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37758d
            J9.A r3 = J9.A.f4453a
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            kotlin.jvm.internal.Ref$ObjectRef r7 = r0.f37756b
            androidx.lifecycle.Lifecycle r0 = r0.f37755a
            I4.d.u(r8)     // Catch: java.lang.Throwable -> L2d
            goto L81
        L2d:
            r8 = move-exception
            goto L8d
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            I4.d.u(r8)
            androidx.lifecycle.Lifecycle$State r8 = r7.getState()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r8 = r8.isAtLeast(r2)
            if (r8 == 0) goto L47
            return r3
        L47:
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            r0.f37755a = r7     // Catch: java.lang.Throwable -> L8b
            r0.f37756b = r8     // Catch: java.lang.Throwable -> L8b
            r0.f37758d = r4     // Catch: java.lang.Throwable -> L8b
            ob.k r2 = new ob.k     // Catch: java.lang.Throwable -> L8b
            N9.d r5 = fc.a.t(r0)     // Catch: java.lang.Throwable -> L8b
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L8b
            r2.s()     // Catch: java.lang.Throwable -> L8b
            u2.c r4 = new u2.c     // Catch: java.lang.Throwable -> L8b
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L8b
            r8.element = r4     // Catch: java.lang.Throwable -> L8b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> L8b
            r7.addObserver(r4)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r2 = r2.r()     // Catch: java.lang.Throwable -> L8b
            if (r2 != r1) goto L7c
            java.lang.String r4 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)     // Catch: java.lang.Throwable -> L8b
            goto L7c
        L77:
            r6 = r0
            r0 = r7
            r7 = r8
            r8 = r6
            goto L8d
        L7c:
            if (r2 != r1) goto L7f
            return r1
        L7f:
            r0 = r7
            r7 = r8
        L81:
            T r7 = r7.element
            androidx.lifecycle.LifecycleObserver r7 = (androidx.view.LifecycleObserver) r7
            if (r7 == 0) goto L8a
            r0.removeObserver(r7)
        L8a:
            return r3
        L8b:
            r0 = move-exception
            goto L77
        L8d:
            T r7 = r7.element
            androidx.lifecycle.LifecycleObserver r7 = (androidx.view.LifecycleObserver) r7
            if (r7 == 0) goto L96
            r0.removeObserver(r7)
        L96:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: u2.AbstractC4492d.a(androidx.lifecycle.Lifecycle, P9.c):java.lang.Object");
    }
}
