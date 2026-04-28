package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static String ZAy;

    public static String HFI() {
        return com.bytedance.sdk.component.utils.YF.qQ(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
    }

    public static String JXf() {
        return BuildConfig.VERSION_NAME;
    }

    public static String ZAy() {
        return "open_news";
    }

    public static String ed() {
        return "1371";
    }

    public static String pc() {
        return pOH.CjQ();
    }

    public static String qQ() {
        try {
            if (!TextUtils.isEmpty(ZAy)) {
                return ZAy;
            }
            String strZAy = com.bytedance.sdk.openadsdk.core.JEb.ZAy("sdk_app_sha1", 259200000L);
            ZAy = strZAy;
            if (ZAy(strZAy)) {
                return ZAy;
            }
            String strZAy2 = com.bytedance.sdk.component.utils.JXf.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
            ZAy = strZAy2;
            if (!ZAy(strZAy2)) {
                return "";
            }
            String upperCase = ZAy.toUpperCase();
            ZAy = upperCase;
            com.bytedance.sdk.openadsdk.core.JEb.ZAy("sdk_app_sha1", upperCase);
            return ZAy;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String ys() {
        return com.bytedance.sdk.openadsdk.core.JEb.ed().CjQ();
    }

    public static String ZAy(Context context) {
        return com.bytedance.sdk.openadsdk.core.QgL.ZAy(context);
    }

    private static boolean ZAy(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(":")) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
