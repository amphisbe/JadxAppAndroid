package com.bytedance.sdk.openadsdk.GEA;

import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.core.zJF;
import com.bytedance.sdk.openadsdk.pc.ZAy.HFI;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf() {
        com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.ed();
        HFI.ZAy();
        zJF.ZAy();
    }

    public static void ZAy() {
        if (Dvk.HFI()) {
            Dvk.ZAy(new CjQ("DailyTaskHelper") { // from class: com.bytedance.sdk.openadsdk.GEA.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.JXf();
                }
            });
        } else {
            JXf();
        }
    }
}
