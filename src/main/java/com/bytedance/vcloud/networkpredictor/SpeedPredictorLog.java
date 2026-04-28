package com.bytedance.vcloud.networkpredictor;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedPredictorLog {
    public static final String FORMAT = "<%s>%s";
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    public static int LogTurnOn = 112;
    private static final String TAG = "SpeedPredictorLog";

    public static final void d(String str, String str2) {
        if (((LogTurnOn >> 1) & 1) == 1) {
            Log.d(TAG, "<" + str + ">" + str2);
        }
    }

    public static void e(String str, String str2) {
        if (((LogTurnOn >> 6) & 1) == 1) {
            Log.e(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void i(String str, String str2) {
        if (((LogTurnOn >> 2) & 1) == 1) {
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void k(String str, String str2) {
        if (((LogTurnOn >> 4) & 1) == 1) {
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void t(String str, String str2) {
        if (((LogTurnOn >> 3) & 1) == 1) {
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void turnOn(int i7, int i9) {
        int i10 = ((~(1 << i7)) & LogTurnOn) | (i9 << i7);
        LogTurnOn = i10;
        if (i7 == 1 && i9 == 1) {
            LogTurnOn = (i10 & (-5)) | (i9 << 2);
        }
    }

    public static final void w(String str, String str2) {
        if (((LogTurnOn >> 5) & 1) == 1) {
            Log.w(TAG, "<" + str + ">" + str2);
        }
    }

    public static void d(Throwable th) {
        if (((LogTurnOn >> 1) & 1) == 1) {
            th.printStackTrace();
        }
    }
}
