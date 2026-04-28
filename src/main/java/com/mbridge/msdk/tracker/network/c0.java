package com.mbridge.msdk.tracker.network;

import android.util.Log;
import java.util.Locale;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f28856a = "TrackManager_Volley";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f28857b = "com.mbridge.msdk.tracker.network.c0";

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(f28856a, a(str, objArr), th);
    }

    public static void b(String str, Object... objArr) {
        Log.d(f28856a, a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f28856a, a(str, objArr));
    }

    public static void d(String str, Object... objArr) {
    }

    private static String a(String str, Object... objArr) {
        String string;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i7 = 2;
        while (true) {
            if (i7 >= stackTrace.length) {
                string = "<unknown>";
                break;
            }
            if (!stackTrace[i7].getClassName().equals(f28857b)) {
                String className = stackTrace[i7].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                StringBuilder sbC = AbstractC4428f.c(strSubstring.substring(strSubstring.lastIndexOf(36) + 1), ".");
                sbC.append(stackTrace[i7].getMethodName());
                string = sbC.toString();
                break;
            }
            i7++;
        }
        Locale locale = Locale.US;
        long id = Thread.currentThread().getId();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(id);
        sb2.append("] ");
        sb2.append(string);
        return com.mbridge.msdk.video.bt.component.e.i(sb2, ": ", str);
    }
}
