package com.bytedance.adsdk.ugeno.qQ;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class pc {
    private static Context JXf;
    private static String ZAy;
    private static Resources ed;

    public static void ZAy(String str) {
        ZAy = str;
    }

    public static int ed(Context context, String str) {
        return ZAy(context, str, "drawable");
    }

    private static String ZAy(Context context) {
        if (ZAy == null) {
            ZAy = context.getPackageName();
        }
        return ZAy;
    }

    private static int ZAy(Context context, String str, String str2) {
        if (ed == null) {
            ed = context.getResources();
        }
        return ed.getIdentifier(str, str2, ZAy(context));
    }

    public static int ZAy(Context context, String str) {
        return ZAy(context, str, "raw");
    }
}
