package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class QgL {
    public static void ZAy(String str) {
        ZAy("any_door_id", str);
    }

    private static String ed(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.pc.pc.ed(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String ZAy() {
        return ed("any_door_id", null);
    }

    private static void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.multipro.pc.pc.ZAy((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }
}
