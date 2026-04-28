package X6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class L implements I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f8358f = Math.random();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f8359g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6.g f8360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P6.e f8361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z6.k f8362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A4.i f8363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N9.i f8364e;

    public L(k6.g firebaseApp, P6.e firebaseInstallations, Z6.k sessionSettings, A4.i eventGDTLogger, N9.i backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f8360a = firebaseApp;
        this.f8361b = firebaseInstallations;
        this.f8362c = sessionSettings;
        this.f8363d = eventGDTLogger;
        this.f8364e = backgroundDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(X6.L r5, P9.c r6) {
        /*
            boolean r0 = r6 instanceof X6.K
            if (r0 == 0) goto L13
            r0 = r6
            X6.K r0 = (X6.K) r0
            int r1 = r0.f8357d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8357d = r1
            goto L18
        L13:
            X6.K r0 = new X6.K
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f8355b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f8357d
            r3 = 1
            java.lang.String r4 = "SessionFirelogPublisher"
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            X6.L r5 = r0.f8354a
            I4.d.u(r6)
            goto L48
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            I4.d.u(r6)
            java.lang.String r6 = "Data Collection is enabled for at least one Subscriber"
            android.util.Log.d(r4, r6)
            r0.f8354a = r5
            r0.f8357d = r3
            Z6.k r6 = r5.f8362c
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L48
            goto L83
        L48:
            Z6.k r6 = r5.f8362c
            Z6.a r0 = r6.f8896a
            java.lang.Boolean r0 = r0.F()
            if (r0 == 0) goto L57
            boolean r3 = r0.booleanValue()
            goto L63
        L57:
            Z6.e r6 = r6.f8897b
            java.lang.Boolean r6 = r6.a()
            if (r6 == 0) goto L63
            boolean r3 = r6.booleanValue()
        L63:
            if (r3 != 0) goto L6d
            java.lang.String r5 = "Sessions SDK disabled. Events will not be sent."
            android.util.Log.d(r4, r5)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L83
        L6d:
            Z6.k r5 = r5.f8362c
            double r5 = r5.a()
            double r0 = X6.L.f8358f
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L7c
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L83
        L7c:
            java.lang.String r5 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r4, r5)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X6.L.a(X6.L, P9.c):java.lang.Object");
    }
}
