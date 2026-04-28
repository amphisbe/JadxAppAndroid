package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class hjQ {
    public static boolean ZAy() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 33) {
            return i7 >= 32 && ZAy("T", Build.VERSION.CODENAME);
        }
        return true;
    }

    public static boolean ZAy(String str, String str2) {
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str2.toUpperCase(locale).compareTo(str.toUpperCase(locale)) >= 0;
    }
}
