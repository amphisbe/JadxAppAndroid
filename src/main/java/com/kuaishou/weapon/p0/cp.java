package com.kuaishou.weapon.p0;

/* JADX INFO: loaded from: classes3.dex */
public class cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f21245a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f21246b = true;

    static {
        try {
            f21245a = ((Boolean) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("is64Bit", null).invoke(Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getRuntime", null).invoke(null, null), null)).booleanValue();
        } catch (Exception unused) {
            f21245a = false;
        }
        f21246b = System.getProperty("java.vm.version").startsWith("2");
    }

    public static boolean a() {
        return f21245a;
    }

    public static boolean b() {
        return f21246b;
    }
}
