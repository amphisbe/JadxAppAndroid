package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static Boolean ZAy;

    public static boolean JXf() {
        Boolean bool = ZAy;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!bzE.ys()) {
            return false;
        }
        if (ZAy == null) {
            ZAy = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_info", "is_support_multi_process", false));
        }
        return ZAy.booleanValue();
    }

    public static void ZAy() {
        Boolean bool = Boolean.TRUE;
        ZAy = bool;
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_info", "is_support_multi_process", bool);
    }

    public static void ed() {
        ZAy = Boolean.FALSE;
        BinderPoolService.ZAy = true;
    }
}
