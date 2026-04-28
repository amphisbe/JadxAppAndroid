package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import android.util.Log;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngineInternalLog {
    public static final String FORMAT = "<%s>%s";
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    public static int LogNotifyLevel = 116;
    public static int LogTurnOn = 112;
    private static final String TAG = "TTVideoEngineLog";
    public static TTVideoEngineLogListener mListener;

    public static void _notifyListener(String str, String str2) {
        if (mListener == null || TextUtils.isEmpty(str2)) {
            return;
        }
        TTVideoEngineLogListener tTVideoEngineLogListener = mListener;
        if (!TextUtils.isEmpty(str)) {
            str2 = AbstractC4549a.h("TTVideoEngine: tag = ", str, ";  ", str2);
        }
        tTVideoEngineLogListener.consoleLog(str2);
    }

    public static void d(String str, String str2) {
        if (((LogNotifyLevel >> 1) & 1) == 1) {
            _notifyListener(str, str2);
        }
        if (((LogTurnOn >> 1) & 1) == 1) {
            Log.d(TAG, "<" + str + ">" + str2);
        }
    }

    public static void e(String str, String str2) {
        if (((LogNotifyLevel >> 6) & 1) == 1) {
            _notifyListener(str, str2);
        }
        if (((LogTurnOn >> 6) & 1) == 1) {
            Log.e(TAG, "<" + str + ">" + str2);
        }
    }

    public static void i(String str, String str2) {
        if (((LogNotifyLevel >> 2) & 1) == 1) {
            _notifyListener(str, str2);
        }
        if (((LogTurnOn >> 2) & 1) == 1) {
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static void k(String str, String str2) {
        if (((LogNotifyLevel >> 4) & 1) == 1) {
            _notifyListener(str, str2);
        }
        if (((LogTurnOn >> 4) & 1) == 1) {
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static void setListener(TTVideoEngineLogListener tTVideoEngineLogListener) {
        mListener = tTVideoEngineLogListener;
    }

    public static void setLogNotifyLevel(int i7, int i9) {
        LogNotifyLevel = (i9 << i7) | ((~(1 << i7)) & LogNotifyLevel);
    }

    public static void t(String str, String str2) {
        if (((LogNotifyLevel >> 3) & 1) == 1) {
            _notifyListener(str, str2);
        }
        if (((LogTurnOn >> 3) & 1) == 1) {
            Log.i(TAG, "<" + str + ">" + str2);
        }
    }

    public static void turnOn(int i7, int i9) {
        int i10 = ((~(1 << i7)) & LogTurnOn) | (i9 << i7);
        LogTurnOn = i10;
        if (i7 == 1 && i9 == 1) {
            LogTurnOn = (i10 & (-5)) | (i9 << 2);
        }
    }

    public static void w(String str, String str2) {
        if (((LogNotifyLevel >> 5) & 1) == 1) {
            _notifyListener(str, str2);
        }
        if (((LogTurnOn >> 5) & 1) == 1) {
            Log.w(TAG, "<" + str + ">" + str2);
        }
    }

    public static void d(Throwable th) {
        if (((LogTurnOn >> 1) & 1) == 1) {
            th.printStackTrace();
        }
    }

    public static boolean e() {
        return ((LogTurnOn >> 6) & 1) == 1 || ((LogNotifyLevel >> 6) & 1) == 1;
    }

    public static boolean d() {
        return ((LogTurnOn >> 1) & 1) == 1 || ((LogNotifyLevel >> 1) & 1) == 1;
    }
}
