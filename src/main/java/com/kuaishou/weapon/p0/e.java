package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21381a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21382b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21383c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21384d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21385e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f21386f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ThreadLocal<StringBuilder> f21387g = new ThreadLocal<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f21388h;

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void b(String str) {
        int i7 = f21386f;
        if (i7 == -1 || i7 == 0 || i7 == 1) {
            a(1, str);
        }
    }

    public static void c(String str) {
        int i7 = f21386f;
        if (i7 == -1 || i7 == 0 || i7 == 1 || i7 == 2) {
            a(2, str);
        }
    }

    public static void d(String str) {
    }

    public static void a(int i7, String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length < 3) {
            if (i7 == 0) {
                Log.i("WeaponSDK", str);
                return;
            } else if (i7 == 1) {
                Log.d("WeaponSDK", str);
                return;
            } else {
                if (i7 != 2) {
                    return;
                }
                Log.e("WeaponSDK", str);
                return;
            }
        }
        String fileName = stackTrace[2].getFileName();
        int lineNumber = stackTrace[2].getLineNumber();
        String methodName = stackTrace[2].getMethodName();
        if (fileName.length() > 5) {
            fileName = fileName.substring(0, fileName.length() - 5);
        }
        StringBuilder sb2 = f21387g.get();
        if (sb2 == null) {
            sb2 = new StringBuilder();
            f21387g.set(sb2);
        }
        synchronized (sb2) {
            sb2.setLength(0);
            sb2.append("[");
            sb2.append(f21388h);
            sb2.append("][");
            sb2.append(fileName);
            sb2.append(':');
            sb2.append(lineNumber);
            sb2.append('.');
            sb2.append(methodName);
            sb2.append("] ");
            sb2.append(str);
            string = sb2.toString();
            f21388h++;
        }
        if (i7 == 0) {
            Log.i("WeaponSDK", string);
        } else if (i7 == 1) {
            Log.d("WeaponSDK", string);
        } else {
            if (i7 != 2) {
                return;
            }
            Log.e("WeaponSDK", string);
        }
    }

    public static void b(String str, Throwable th) {
        int i7 = f21386f;
        if (i7 == -1 || i7 == 0 || i7 == 1) {
            StringBuilder sbC = AbstractC4428f.c(str, "\n");
            sbC.append(a(th));
            a(1, sbC.toString());
        }
    }

    public static void c(String str, Throwable th) {
        int i7 = f21386f;
        if (i7 == -1 || i7 == 0 || i7 == 1 || i7 == 2) {
            StringBuilder sbC = AbstractC4428f.c(str, "\n");
            sbC.append(a(th));
            a(2, sbC.toString());
        }
    }

    public static void a(String str) {
        int i7 = f21386f;
        if (i7 == -1 || i7 == 0) {
            a(0, str);
        }
    }

    public static void a(String str, Throwable th) {
        int i7 = f21386f;
        if (i7 == -1 || i7 == 0) {
            StringBuilder sbC = AbstractC4428f.c(str, "\n");
            sbC.append(a(th));
            a(0, sbC.toString());
        }
    }
}
