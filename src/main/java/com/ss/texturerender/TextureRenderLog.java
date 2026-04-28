package com.ss.texturerender;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class TextureRenderLog {
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 6;
    public static final int LOG_INFO = 2;
    public static final int LOG_KILL = 4;
    public static final int LOG_TRACK = 3;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 5;
    private static OnLogListener mLogListener;
    private static ConcurrentHashMap<Integer, OnLogListenerExt> mLogListenerExts = new ConcurrentHashMap<>();

    public interface OnLogListener {
        int log(String str, String str2);
    }

    public interface OnLogListenerExt {
        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void k(String str, String str2);

        void t(String str, String str2);

        void w(String str, String str2);
    }

    public static void d(int i7, String str, String str2) {
        log(1, i7, str, str2);
    }

    public static void e(int i7, String str, String str2) {
        log(6, i7, str, str2);
    }

    public static void i(int i7, String str, String str2) {
        log(2, i7, str, str2);
    }

    public static void k(int i7, String str, String str2) {
        log(4, i7, str, str2);
    }

    private static synchronized void log(int i7, int i9, String str, String str2) {
        try {
            ConcurrentHashMap<Integer, OnLogListenerExt> concurrentHashMap = mLogListenerExts;
            if (concurrentHashMap != null) {
                if (i9 == -1) {
                    Iterator<OnLogListenerExt> it = concurrentHashMap.values().iterator();
                    while (it.hasNext()) {
                        notifyListener(i7, it.next(), str, str2);
                    }
                } else {
                    OnLogListenerExt onLogListenerExt = concurrentHashMap.get(Integer.valueOf(i9));
                    if (onLogListenerExt != null) {
                        notifyListener(i7, onLogListenerExt, str, str2);
                    }
                    OnLogListenerExt onLogListenerExt2 = mLogListenerExts.get(-1);
                    if (onLogListenerExt2 != null) {
                        notifyListener(i7, onLogListenerExt2, str, str2);
                    }
                }
            }
            OnLogListener onLogListener = mLogListener;
            if (onLogListener != null) {
                onLogListener.log(str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void notifyListener(int i7, OnLogListenerExt onLogListenerExt, String str, String str2) {
        switch (i7) {
            case 1:
                onLogListenerExt.d(str, str2);
                break;
            case 2:
                onLogListenerExt.i(str, str2);
                break;
            case 3:
                onLogListenerExt.t(str, str2);
                break;
            case 4:
                onLogListenerExt.k(str, str2);
                break;
            case 5:
                onLogListenerExt.w(str, str2);
                break;
            case 6:
                onLogListenerExt.e(str, str2);
                break;
        }
    }

    public static synchronized void setOnLogListener(OnLogListener onLogListener) {
        mLogListener = onLogListener;
    }

    public static synchronized void setOnLogListenerExt(int i7, OnLogListenerExt onLogListenerExt) {
        ConcurrentHashMap<Integer, OnLogListenerExt> concurrentHashMap = mLogListenerExts;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(Integer.valueOf(i7), onLogListenerExt);
        }
    }

    public static void t(int i7, String str, String str2) {
        log(3, i7, str, str2);
    }

    public static void w(int i7, String str, String str2) {
        log(5, i7, str, str2);
    }
}
