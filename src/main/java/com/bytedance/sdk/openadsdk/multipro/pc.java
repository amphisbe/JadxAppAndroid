package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.uLe;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    public static String ZAy = "com.bytedance.openadsdk";
    public static String ed = e.i(new StringBuilder("content://"), ZAy, ".TTMultiProvider");

    static {
        ZAy();
    }

    public static void ZAy() {
        if (uLe.ZAy() != null) {
            ZAy = uLe.ZAy().getPackageName();
            ed = e.i(new StringBuilder("content://"), ZAy, ".TTMultiProvider");
        }
    }
}
