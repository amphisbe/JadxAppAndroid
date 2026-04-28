package com.bytedance.sdk.component.adexpress.pc;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    public static boolean ZAy(String str) {
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            return TextUtils.equals(str, "embeded_ad") || TextUtils.equals(str, "banner_ad");
        }
        return false;
    }
}
