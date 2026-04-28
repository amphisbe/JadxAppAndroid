package com.bytedance.sdk.component.ZAy;

import android.text.TextUtils;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
class ycf {
    private static boolean ZAy;

    public static String ZAy(Throwable th) {
        return AbstractC3879d.p(new StringBuilder("{\"code\":"), th instanceof YF ? ((YF) th).ZAy : 0, "}");
    }

    public static String ZAy(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        if (ZAy) {
            strSubstring = str.substring(1, str.length() - 1);
        } else {
            strSubstring = "";
        }
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (!strSubstring.isEmpty()) {
            return AbstractC4549a.s(strConcat, ",", strSubstring, "}");
        }
        return AbstractC3879d.m(strConcat, "}");
    }

    public static String ZAy() {
        return "";
    }

    public static void ZAy(boolean z3) {
        ZAy = z3;
    }
}
