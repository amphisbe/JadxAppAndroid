package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class zJF {
    private static volatile String ZAy;

    public static String ZAy() {
        if (!TextUtils.isEmpty(ZAy)) {
            return ZAy;
        }
        String str = Build.MODEL;
        ZAy = str;
        return str;
    }
}
