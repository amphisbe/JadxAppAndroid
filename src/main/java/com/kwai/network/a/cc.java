package com.kwai.network.a;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f21872a = false;

    public static void a(int i7, Throwable th, String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        if (th != null) {
            if (str == null) {
                str = th.getMessage();
            }
            str = String.format("%1$s\n%2$s", str, Log.getStackTraceString(th));
        }
        Log.println(i7, xa.f23684d, str);
    }

    public static void b(String str, Object... objArr) {
        a(6, null, str, objArr);
    }

    public static void c(String str, Object... objArr) {
        a(5, null, str, objArr);
    }

    public static void a(String str, Object... objArr) {
        if (f21872a) {
            a(3, null, str, objArr);
        }
    }

    public static void a(Throwable th) {
        a(6, th, null, new Object[0]);
    }

    public static void a(boolean z3) {
        f21872a = z3;
    }
}
