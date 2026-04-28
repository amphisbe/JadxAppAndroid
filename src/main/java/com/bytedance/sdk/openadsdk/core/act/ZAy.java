package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile boolean JXf = false;
    private static int ZAy = -1;
    private static int ed = -1;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static Boolean f18504pc;

    public static String ZAy(Context context) {
        return null;
    }

    public static int ed(Context context) {
        return 0;
    }

    public static int ZAy() {
        Boolean bool = f18504pc;
        return (bool != null && bool.booleanValue()) ? 1 : 0;
    }

    public static void ed(int i7) {
        ed = i7;
    }

    public static void ZAy(int i7) {
        ZAy = i7;
    }
}
