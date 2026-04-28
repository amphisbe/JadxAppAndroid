package Z6;

import X6.AbstractC0656t;
import X6.C0639b;
import X6.H;
import android.content.Context;
import android.os.Bundle;
import k0.InterfaceC3743i;
import kotlin.jvm.internal.Intrinsics;
import m0.C3903b;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f8894c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3903b f8895d = com.facebook.appevents.g.B(AbstractC0656t.f8470b, new a(h.f8888e));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8897b;

    public k(k6.g firebaseApp, N9.i blockingDispatcher, N9.i backgroundDispatcher, P6.e firebaseInstallationsApi) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        firebaseApp.a();
        Context context = firebaseApp.f33934a;
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        H h9 = H.f8343a;
        C0639b c0639bA = H.a(firebaseApp);
        a localOverrideSettings = new a(context);
        com.facebook.applinks.a aVar = new com.facebook.applinks.a(c0639bA, blockingDispatcher);
        f8894c.getClass();
        e remoteSettings = new e(backgroundDispatcher, firebaseInstallationsApi, c0639bA, aVar, (InterfaceC3743i) f8895d.a(context, i.f8889a[0]));
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.f8896a = localOverrideSettings;
        this.f8897b = remoteSettings;
    }

    public final double a() {
        Bundle bundle = (Bundle) this.f8896a.f8862b;
        Double dValueOf = bundle.containsKey("firebase_sessions_sampling_rate") ? Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate")) : null;
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        g gVar = this.f8897b.b().f8914b;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            gVar = null;
        }
        Double d9 = gVar.f8884b;
        if (d9 != null) {
            double dDoubleValue2 = d9.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(P9.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Z6.j
            if (r0 == 0) goto L13
            r0 = r7
            Z6.j r0 = (Z6.j) r0
            int r1 = r0.f8893d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8893d = r1
            goto L18
        L13:
            Z6.j r0 = new Z6.j
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f8891b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f8893d
            J9.A r3 = J9.A.f4453a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            I4.d.u(r7)
            goto L58
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            Z6.k r2 = r0.f8890a
            I4.d.u(r7)
            goto L4a
        L3a:
            I4.d.u(r7)
            r0.f8890a = r6
            r0.f8893d = r5
            Z6.a r7 = r6.f8896a
            r7.getClass()
            if (r3 != r1) goto L49
            return r1
        L49:
            r2 = r6
        L4a:
            Z6.e r7 = r2.f8897b
            r2 = 0
            r0.f8890a = r2
            r0.f8893d = r4
            java.lang.Object r7 = r7.d(r0)
            if (r7 != r1) goto L58
            return r1
        L58:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Z6.k.b(P9.c):java.lang.Object");
    }
}
