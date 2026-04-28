package com.pandora.ttlicense2.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class L {
    public static boolean ENABLE_LOG = false;
    private static final String TAG = "TTLicense";

    private L() {
    }

    private static String createLog(Object obj, String str, Object... objArr) {
        StringBuilder sb2 = new StringBuilder(obj2String(obj));
        sb2.append(" -> ");
        sb2.append(str);
        if (objArr != null) {
            for (Object obj2 : objArr) {
                sb2.append(" -> ");
                sb2.append(obj2String(obj2));
            }
        }
        return sb2.toString();
    }

    public static void d(Object obj, String str, Object... objArr) {
        if (ENABLE_LOG) {
            Log.d(TAG, createLog(obj, str, objArr));
        }
    }

    public static void e(Object obj, String str, Object... objArr) {
        if (ENABLE_LOG) {
            Log.e(TAG, createLog(obj, str, objArr));
        }
    }

    public static void i(Object obj, String str, Object... objArr) {
        if (ENABLE_LOG) {
            Log.i(TAG, createLog(obj, str, objArr));
        }
    }

    public static String obj2String(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Number)) {
            if (obj.getClass().isAnonymousClass()) {
                String string = obj.toString();
                return string.substring(string.lastIndexOf(46));
            }
            return obj.getClass().getSimpleName() + '@' + Integer.toHexString(obj.hashCode());
        }
        return String.valueOf(obj);
    }

    public static String string(Object obj) {
        return obj == null ? "null" : ENABLE_LOG ? obj.toString() : "";
    }

    public static void v(Object obj, String str, Object... objArr) {
        if (ENABLE_LOG) {
            Log.v(TAG, createLog(obj, str, objArr));
        }
    }

    public static void w(Object obj, String str, Object... objArr) {
        if (ENABLE_LOG) {
            Log.w(TAG, createLog(obj, str, objArr));
        }
    }

    public static void d(Object obj, String str, Throwable th, Object... objArr) {
        if (ENABLE_LOG) {
            Log.d(TAG, createLog(obj, str, objArr), th);
        }
    }

    public static void e(Object obj, String str, Throwable th, Object... objArr) {
        if (ENABLE_LOG) {
            Log.e(TAG, createLog(obj, str, objArr), th);
        }
    }

    public static void i(Object obj, String str, Throwable th, Object... objArr) {
        if (ENABLE_LOG) {
            Log.i(TAG, createLog(obj, str, objArr), th);
        }
    }

    public static void v(Object obj, String str, Throwable th, Object... objArr) {
        if (ENABLE_LOG) {
            Log.v(TAG, createLog(obj, str, objArr), th);
        }
    }

    public static void w(Object obj, String str, Throwable th, Object... objArr) {
        if (ENABLE_LOG) {
            Log.w(TAG, createLog(obj, str, objArr), th);
        }
    }
}
