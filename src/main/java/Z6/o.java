package Z6;

import k0.InterfaceC3743i;
import kotlin.jvm.internal.Intrinsics;
import n0.C4005b;
import n0.C4008e;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4008e f8908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4008e f8909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4008e f8910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4008e f8911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4008e f8912g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3743i f8913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f8914b;

    static {
        Intrinsics.checkNotNullParameter("firebase_sessions_enabled", "name");
        f8908c = new C4008e("firebase_sessions_enabled");
        Intrinsics.checkNotNullParameter("firebase_sessions_sampling_rate", "name");
        f8909d = new C4008e("firebase_sessions_sampling_rate");
        Intrinsics.checkNotNullParameter("firebase_sessions_restart_timeout", "name");
        f8910e = new C4008e("firebase_sessions_restart_timeout");
        Intrinsics.checkNotNullParameter("firebase_sessions_cache_duration", "name");
        f8911f = new C4008e("firebase_sessions_cache_duration");
        Intrinsics.checkNotNullParameter("firebase_sessions_cache_updated_time", "name");
        f8912g = new C4008e("firebase_sessions_cache_updated_time");
    }

    public o(InterfaceC3743i dataStore) throws Throwable {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.f8913a = dataStore;
        AbstractC4133C.A(N9.j.f5971a, new l(this, null));
    }

    public static final void a(o oVar, C4005b c4005b) {
        oVar.getClass();
        oVar.f8914b = new g((Boolean) c4005b.a(f8908c), (Double) c4005b.a(f8909d), (Integer) c4005b.a(f8910e), (Integer) c4005b.a(f8911f), (Long) c4005b.a(f8912g));
    }

    public final boolean b() {
        g gVar = this.f8914b;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            gVar = null;
        }
        Long l9 = gVar.f8887e;
        g gVar3 = this.f8914b;
        if (gVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
        } else {
            gVar2 = gVar3;
        }
        Integer num = gVar2.f8886d;
        return l9 == null || num == null || (System.currentTimeMillis() - l9.longValue()) / ((long) 1000) >= ((long) num.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(n0.C4008e r6, java.lang.Object r7, P9.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof Z6.m
            if (r0 == 0) goto L13
            r0 = r8
            Z6.m r0 = (Z6.m) r0
            int r1 = r0.f8903c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8903c = r1
            goto L18
        L13:
            Z6.m r0 = new Z6.m
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f8901a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f8903c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            I4.d.u(r8)     // Catch: java.io.IOException -> L27
            goto L5d
        L27:
            r6 = move-exception
            goto L4a
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            I4.d.u(r8)
            k0.i r8 = r5.f8913a     // Catch: java.io.IOException -> L27
            Z6.n r2 = new Z6.n     // Catch: java.io.IOException -> L27
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch: java.io.IOException -> L27
            r0.f8903c = r3     // Catch: java.io.IOException -> L27
            n0.g r6 = new n0.g     // Catch: java.io.IOException -> L27
            r6.<init>(r2, r4)     // Catch: java.io.IOException -> L27
            java.lang.Object r6 = r8.a(r6, r0)     // Catch: java.io.IOException -> L27
            if (r6 != r1) goto L5d
            return r1
        L4a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Failed to update cache config value: "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "SettingsCache"
            android.util.Log.w(r7, r6)
        L5d:
            J9.A r6 = J9.A.f4453a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Z6.o.c(n0.e, java.lang.Object, P9.c):java.lang.Object");
    }
}
