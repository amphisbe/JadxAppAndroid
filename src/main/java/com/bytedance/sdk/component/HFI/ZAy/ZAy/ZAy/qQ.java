package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy;

import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    public static String ZAy = "com.bytedance.openadsdk";
    public static String ed = e.i(new StringBuilder("content://"), ZAy, ".TTMultiProvider");

    static {
        ZAy();
    }

    public static void ZAy() {
        if (CjQ.qQ().HFI() != null) {
            ZAy = CjQ.qQ().HFI().getPackageName();
            ed = e.i(new StringBuilder("content://"), ZAy, ".TTMultiProvider");
        }
    }
}
