package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class VN {
    private static boolean ZAy = false;
    private static String ed = "";

    public static void JXf(String str, String str2) {
        if (ZAy && str2 != null) {
            Log.e(ed(str), str2);
        }
    }

    public static void ZAy() {
        ZAy = true;
    }

    public static void ed() {
        ZAy = false;
    }

    public static void ZAy(String str, String str2) {
        if (ZAy && str2 != null) {
            Log.d(ed(str), str2);
        }
    }

    public static void ed(String str, String str2) {
        if (ZAy && str2 != null) {
            Log.i(ed(str), str2);
        }
    }

    public static void JXf(String str, Object... objArr) {
        if (ZAy && objArr != null) {
            Log.e(ed(str), ZAy(objArr));
        }
    }

    public static void ZAy(String str, Object... objArr) {
        if (ZAy && objArr != null) {
            Log.d(ed(str), ZAy(objArr));
        }
    }

    public static void ed(String str, Object... objArr) {
        if (ZAy && objArr != null) {
            Log.i(ed(str), ZAy(objArr));
        }
    }

    public static void ZAy(String str, String str2, Throwable th) {
        if (ZAy) {
            if (str2 == null && th == null) {
                return;
            }
            Log.e(ed(str), str2, th);
        }
    }

    private static String ed(String str) {
        return TextUtils.isEmpty(ed) ? str : ZAy(e.j(new StringBuilder("["), ed, "]-[", str, "]"));
    }

    public static void ZAy(String str) {
        ed = str;
    }

    private static String ZAy(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb2.append(obj.toString());
                } else {
                    sb2.append(" null ");
                }
                sb2.append(" ");
            }
            return sb2.toString();
        }
        return "";
    }
}
