package com.ss.mediakit.medialoader;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLLog {
    public static final String FORMAT = "<%s>%s";
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    public static int LogTurnOn = 112;
    private static final String TAG = "AVMDLLog";

    public static final void d(String str, String str2) {
        if (((LogTurnOn >> 1) & 1) == 1) {
            Locale locale = Locale.US;
            Log.d(TAG, "<" + str + ">" + str2);
        }
    }

    public static void e(String str, String str2) {
        if (((LogTurnOn >> 6) & 1) == 1) {
            Locale locale = Locale.US;
            Log.e(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void i(String str, String str2) {
        if (((LogTurnOn >> 2) & 1) == 1) {
            Locale locale = Locale.US;
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void k(String str, String str2) {
        if (((LogTurnOn >> 4) & 1) == 1) {
            Locale locale = Locale.US;
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void t(String str, String str2) {
        if (((LogTurnOn >> 3) & 1) == 1) {
            Locale locale = Locale.US;
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static final void turnOn(int i7, int i9) {
        LogTurnOn = (i9 << i7) | ((~(1 << i7)) & LogTurnOn);
    }

    public static final void w(String str, String str2) {
        if (((LogTurnOn >> 5) & 1) == 1) {
            Locale locale = Locale.US;
            Log.w(TAG, "<" + str + ">" + str2);
        }
    }
}
