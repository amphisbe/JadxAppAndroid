package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* JADX INFO: loaded from: classes3.dex */
public class k5 {
    public static boolean a() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 2) != 0;
    }

    public static boolean b() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 16) != 0;
    }

    public static boolean c() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 512) != 0;
    }

    public static boolean d() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 64) != 0;
    }

    public static boolean e() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 8) != 0;
    }

    public static boolean f() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 4) != 0;
    }

    public static boolean g() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 1024) != 0;
    }

    public static boolean h() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        String strA = e0Var != null ? e0Var.a(d5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        gc.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (C3139f.a(strA != null ? strA : "00000000000000", 0L, 2) & 128) != 0;
    }
}
