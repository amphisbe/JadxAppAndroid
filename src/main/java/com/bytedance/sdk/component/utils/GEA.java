package com.bytedance.sdk.component.utils;

/* JADX INFO: loaded from: classes.dex */
public class GEA {
    private static String JXf = "";
    private static boolean ZAy = false;
    private static int ed = 4;

    public static void JXf() {
        ZAy = false;
        ZAy(7);
    }

    public static void ZAy(String str) {
        JXf = str;
    }

    public static void ed() {
        ZAy = true;
        ZAy(3);
    }

    public static boolean pc() {
        return ZAy;
    }

    public static void ZAy(int i7) {
        ed = i7;
    }

    public static boolean ZAy() {
        return ed <= 3;
    }
}
