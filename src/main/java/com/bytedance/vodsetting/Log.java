package com.bytedance.vodsetting;

/* JADX INFO: loaded from: classes2.dex */
class Log {
    private static final String FORMAT = "<%s> %s";
    private static final String TAG = "VodSettings";
    private static boolean debugSwitch = false;

    public static final void e(String str, String str2) {
        if (debugSwitch) {
            android.util.Log.e(TAG, "<" + str + "> " + str2);
        }
    }

    public static void setDebugSwitch(boolean z3) {
        debugSwitch = z3;
    }

    public static final void v(String str, String str2) {
        if (debugSwitch) {
            android.util.Log.i(TAG, "<" + str + "> " + str2);
        }
    }
}
