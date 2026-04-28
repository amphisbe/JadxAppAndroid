package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;

/* JADX INFO: loaded from: classes.dex */
public class YF {
    public static boolean CjQ(Context context) {
        if (context == null) {
            return false;
        }
        int iJXf = JXf(context);
        return iJXf == 2 || iJXf == 3 || iJXf == 4 || iJXf == 5 || iJXf == 6;
    }

    public static boolean HFI(Context context) {
        return JXf(context) == 6;
    }

    public static int JXf(Context context) {
        return Vgq.ZAy(context, 60000L);
    }

    public static boolean ZAy(Context context) {
        return JXf(context) != 0;
    }

    public static int ed(Context context) {
        int iJXf = JXf(context);
        if (iJXf == 1) {
            return 0;
        }
        if (iJXf == 4) {
            return 1;
        }
        if (iJXf == 5) {
            return 4;
        }
        if (iJXf != 6) {
            return iJXf;
        }
        return 6;
    }

    public static boolean pc(Context context) {
        return JXf(context) == 4;
    }

    public static String qQ(Context context) {
        int iJXf = JXf(context);
        return iJXf != 2 ? iJXf != 3 ? iJXf != 4 ? iJXf != 5 ? iJXf != 6 ? "mobile" : "5g" : "4g" : "wifi" : "3g" : "2g";
    }

    public static boolean ys(Context context) {
        return JXf(context) == 5;
    }

    public static boolean ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(DefaultWebClient.HTTP_SCHEME) || str.startsWith(DefaultWebClient.HTTPS_SCHEME);
    }
}
