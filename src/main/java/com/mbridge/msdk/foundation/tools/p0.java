package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes3.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f25946a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f25947b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f25948c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f25949d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f25950e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f25951f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f25952g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f25953h = true;

    static {
        if (MBridgeConstans.DEBUG) {
            return;
        }
        f25952g = false;
        f25946a = false;
        f25948c = false;
        f25953h = false;
        f25947b = false;
        f25951f = false;
        f25950e = false;
        f25949d = false;
    }

    public static void a(String str, String str2) {
        if (!f25946a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(a(str), str2);
    }

    public static void b(String str, String str2) {
        if (!f25947b || str2 == null) {
            return;
        }
        Log.e(a(str), str2);
    }

    public static void c(String str, String str2) {
        if (!f25948c || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(a(str), str2);
    }

    public static void d(String str, String str2) {
        if (!f25953h || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(a(str), str2);
    }

    public static void b(String str, String str2, Throwable th) {
        if (!f25947b || str2 == null || th == null) {
            return;
        }
        Log.e(a(str), str2, th);
    }

    private static String a(String str) {
        return !TextUtils.isEmpty(str) ? Z1.a.l("MBRIDGE_", str) : str;
    }

    public static void c(String str, String str2, Throwable th) {
        if (!f25953h || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(a(str), str2, th);
    }

    public static void a(String str, String str2, Throwable th) {
        if (!f25946a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(a(str), str2, th);
    }

    public static void a(String str, Throwable th) {
        if (!f25953h || th == null) {
            return;
        }
        Log.w(a(str), th);
    }
}
