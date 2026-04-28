package com.ss.ttm.player;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AVDrmCreater {
    public static final int DrmTypeIntertrust = 1;
    public static final int DrmTypeNone = 0;

    @CalledByNative
    public static synchronized long createDrm(int i7) {
        if (i7 != 1) {
            return 0L;
        }
        return createDrm(100, "com.ss.ttm.drm.intertrust.IntertrustDrm");
    }

    private static long createDrm(int i7, String str) {
        try {
            ClassLoader classLoaderLoadPlugin = TTPlayerPluginLoader.loadPlugin(i7);
            return Long.parseLong(String.valueOf((classLoaderLoadPlugin != null ? Class.forName(str, true, classLoaderLoadPlugin) : Class.forName(str)).getMethod("createDrm", null).invoke(null, null)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }
}
