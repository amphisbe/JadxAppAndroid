package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MonitorCrash f13296a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f13297b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f13298c;

    public static MonitorCrash a() {
        if (f13296a == null) {
            MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(com.apm.insight.e.g(), "239017", 20089L, "2008-20250701130429", "com.apm.insight");
            f13296a = monitorCrashInitSDK;
            monitorCrashInitSDK.config().setChannel("release");
        }
        return f13296a;
    }

    public static void a(Throwable th, String str) {
        if (com.apm.insight.e.g() == null) {
            return;
        }
        if (f13297b == -1) {
            f13297b = 5;
        }
        int i7 = f13298c;
        if (i7 < f13297b) {
            f13298c = i7 + 1;
            a().reportCustomErr(str, "INNER", th);
        }
    }
}
