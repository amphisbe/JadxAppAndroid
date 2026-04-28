package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class Vgq {
    public static boolean ZAy = ZAy();

    private static boolean ZAy() {
        SharedPreferences sharedPreferences;
        try {
            if (com.bytedance.sdk.openadsdk.core.uLe.ZAy() != null && (sharedPreferences = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSharedPreferences("pag_sp_prop_switch", 0)) != null) {
                return sharedPreferences.getInt("perf_con_use_prop", 1) == 1;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
        return true;
    }

    public static void ZAy(int i7) {
        try {
            SharedPreferences.Editor editorEdit = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSharedPreferences("pag_sp_prop_switch", 0).edit();
            editorEdit.putInt("perf_con_use_prop", i7);
            editorEdit.apply();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
    }
}
