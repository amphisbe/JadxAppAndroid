package com.bytedance.applog.exception;

/* JADX INFO: loaded from: classes.dex */
public class AppCrashType {
    public static final int ALL = Integer.MAX_VALUE;
    public static final int JAVA = 1;

    public static boolean hasCrashType(int i7, int i9) {
        return (i7 & i9) != 0;
    }

    public static boolean hasJavaCrashType(int i7) {
        return hasCrashType(i7, 1);
    }
}
