package com.bytedance.sdk.openadsdk.multipro.pc;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.ZAy;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static boolean ZAy() {
        return uLe.ZAy() == null;
    }

    private static String ed(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void ZAy(String str, String str2, Boolean bool) {
        if (ZAy()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy.ZAy(ed(str), str2, bool);
        } else {
            ZAy(ed(str), str2, bool);
        }
    }

    public static String ed(String str, String str2, String str3) {
        if (ZAy()) {
            return str3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy.ed(ed(str), str2, str3);
        }
        return ZAy.ZAy(uLe.ZAy(), ed(str), str2, str3);
    }

    public static void ZAy(String str, String str2, Long l9) {
        if (ZAy()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy.ZAy(ed(str), str2, l9);
        } else {
            ZAy(ed(str), str2, l9);
        }
    }

    public static void ZAy(String str, String str2, String str3) {
        if (ZAy()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy.ZAy(ed(str), str2, str3);
        } else {
            ZAy(ed(str), str2, str3);
        }
    }

    public static void ZAy(String str, String str2, Integer num) {
        if (ZAy()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy.ZAy(ed(str), str2, num);
        } else {
            ZAy(ed(str), str2, num);
        }
    }

    public static int ZAy(String str, String str2, int i7) {
        if (ZAy()) {
            return i7;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy.ZAy(ed(str), str2, i7);
        }
        return ZAy.ZAy(uLe.ZAy(), ed(str), str2, i7);
    }

    public static boolean ZAy(String str, String str2, boolean z3) {
        if (ZAy()) {
            return z3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy.ZAy(ed(str), str2, z3);
        }
        return ZAy.ZAy(uLe.ZAy(), ed(str), str2, z3);
    }

    public static long ZAy(String str, String str2, long j) {
        if (ZAy()) {
            return j;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            return ZAy.ZAy(ed(str), str2, j);
        }
        return ZAy.ZAy(uLe.ZAy(), ed(str), str2, j);
    }

    public static void ZAy(String str, String str2) {
        if (ZAy()) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                ZAy.ed(ed(str), str2);
            } else {
                ed.ed(uLe.ZAy(), ed(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(String str) {
        if (ZAy()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy.ZAy(ed(str));
        } else {
            ed.ed(uLe.ZAy(), ed(str));
        }
    }

    private static <T> void ZAy(String str, String str2, T t10) {
        String strZAy = ZAy.ZAy(str, str2);
        if (JEb.qQ(strZAy)) {
            ZAy.JXf jXfEd = com.bytedance.sdk.component.ZAy.ZAy(uLe.ZAy(), ed(strZAy)).ed();
            ed.ZAy(jXfEd, str2, (Object) t10);
            jXfEd.apply();
        } else {
            SharedPreferences sharedPreferencesZAy = ed.ZAy(uLe.ZAy(), ed(strZAy));
            if (sharedPreferencesZAy == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesZAy.edit();
            ed.ZAy(editorEdit, str2, t10);
            editorEdit.apply();
        }
    }
}
