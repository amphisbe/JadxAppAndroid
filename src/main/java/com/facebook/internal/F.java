package com.facebook.internal;

import com.facebook.ads.internal.util.common.FbValidationUtils;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TreeSet f19627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19628b;

    public /* synthetic */ F(int i7) {
        this.f19628b = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, all -> 0x002c, blocks: (B:5:0x0004, B:7:0x0008, B:20:0x0033, B:22:0x0037, B:24:0x003d, B:25:0x003f, B:27:0x0043, B:29:0x0051, B:36:0x0061, B:35:0x005e, B:12:0x001b, B:19:0x0031, B:18:0x002d, B:15:0x0027), top: B:41:0x0004 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void a(boolean r4) {
        /*
            r3 = this;
            r0 = 0
            monitor-enter(r3)
            if (r4 != 0) goto L1b
            java.util.TreeSet r4 = r3.f19627a     // Catch: java.lang.Throwable -> L19
            if (r4 == 0) goto L1b
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L19
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L19
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L19
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)     // Catch: java.lang.Throwable -> L19
            if (r4 != 0) goto L33
            goto L1b
        L19:
            r4 = move-exception
            goto L68
        L1b:
            com.facebook.internal.G r4 = com.facebook.internal.G.f19629a     // Catch: java.lang.Throwable -> L19
            java.lang.Class<com.facebook.internal.G> r1 = com.facebook.internal.G.class
            boolean r2 = Y4.a.b(r1)     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L27
        L25:
            r4 = r0
            goto L31
        L27:
            java.util.TreeSet r4 = r4.f(r3)     // Catch: java.lang.Throwable -> L2c
            goto L31
        L2c:
            r4 = move-exception
            Y4.a.a(r1, r4)     // Catch: java.lang.Throwable -> L19
            goto L25
        L31:
            r3.f19627a = r4     // Catch: java.lang.Throwable -> L19
        L33:
            java.util.TreeSet r4 = r3.f19627a     // Catch: java.lang.Throwable -> L19
            if (r4 == 0) goto L3d
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L19
            if (r4 == 0) goto L66
        L3d:
            int r4 = r3.f19628b     // Catch: java.lang.Throwable -> L19
            switch(r4) {
                case 2: goto L43;
                default: goto L42;
            }     // Catch: java.lang.Throwable -> L19
        L42:
            goto L66
        L43:
            android.content.Context r4 = com.facebook.v.a()     // Catch: java.lang.Throwable -> L19
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo()     // Catch: java.lang.Throwable -> L19
            int r4 = r4.targetSdkVersion     // Catch: java.lang.Throwable -> L19
            r1 = 30
            if (r4 < r1) goto L66
            java.lang.Class<com.facebook.internal.G> r4 = com.facebook.internal.G.class
            boolean r1 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L5a
            goto L61
        L5a:
            java.lang.String r0 = "com.facebook.internal.G"
            goto L61
        L5d:
            r1 = move-exception
            Y4.a.a(r4, r1)     // Catch: java.lang.Throwable -> L19
        L61:
            java.lang.String r4 = "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration."
            android.util.Log.w(r0, r4)     // Catch: java.lang.Throwable -> L19
        L66:
            monitor-exit(r3)
            return
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.F.a(boolean):void");
    }

    public final String b() {
        switch (this.f19628b) {
            case 0:
                return "com.facebook.arstudio.player";
            case 1:
                return "com.instagram.android";
            case 2:
                return FbValidationUtils.FB_PACKAGE;
            case 3:
                return "com.facebook.orca";
            default:
                return FbValidationUtils.DEBUG_FB_PACKAGE;
        }
    }

    public final void c() {
    }
}
