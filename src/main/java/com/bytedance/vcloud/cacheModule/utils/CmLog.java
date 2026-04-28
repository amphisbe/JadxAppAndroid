package com.bytedance.vcloud.cacheModule.utils;

import android.util.Log;
import com.bytedance.vcloud.cacheModule.CacheModuleLoader;
import com.bytedance.vcloud.cacheModule.CalledByNative;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public class CmLog {
    private static final String FORMAT = "<%s>%s";
    private static final String PROP_KEY = "debug.cacheModule.log.enable";
    private static final String TAG = "PlaylistCacheModule";
    private static final String VERSION_FORMAT = "[%s]<%s>%s";
    private static AlogCallback sAlogCallback = null;
    private static final Map<LogLevel, Boolean> sLogLevelMap = new HashMap();
    private static volatile boolean sPropLogOpened = false;

    public interface AlogCallback {
        void onLogCallback(LogLevel logLevel, String str, String str2);
    }

    public enum LogLevel {
        V,
        D,
        I,
        W,
        E
    }

    static {
        CacheModuleLoader.loadLibrary();
        initDefaultLogLevel();
        initLogLevelFromProp();
        sAlogCallback = null;
    }

    private static native void _log(int i7, String str, String str2);

    private static native void _setAlogJavaFunc(boolean z3);

    private static native void _setAlogWriteFunc(long j);

    private static native void _turnLogLevel(int i7, boolean z3);

    private static LogLevel convertLevel(int i7) {
        LogLevel logLevel = LogLevel.V;
        if (i7 == logLevel.ordinal()) {
            return logLevel;
        }
        LogLevel logLevel2 = LogLevel.D;
        if (i7 == logLevel2.ordinal()) {
            return logLevel2;
        }
        LogLevel logLevel3 = LogLevel.I;
        if (i7 == logLevel3.ordinal()) {
            return logLevel3;
        }
        LogLevel logLevel4 = LogLevel.W;
        if (i7 == logLevel4.ordinal()) {
            return logLevel4;
        }
        LogLevel logLevel5 = LogLevel.E;
        return i7 == logLevel5.ordinal() ? logLevel5 : logLevel;
    }

    public static void d(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.D;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, AbstractC4549a.h("<", str, ">", str2));
        }
    }

    public static void defaultSystemLog(int i7, String str, String str2) {
        if (i7 == LogLevel.E.ordinal()) {
            Log.e(str, str2);
            return;
        }
        if (i7 == LogLevel.W.ordinal()) {
            Log.w(str, str2);
            return;
        }
        if (i7 == LogLevel.I.ordinal()) {
            Log.i(str, str2);
        } else if (i7 == LogLevel.D.ordinal()) {
            Log.d(str, str2);
        } else if (i7 == LogLevel.V.ordinal()) {
            Log.v(str, str2);
        }
    }

    public static void e(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.E;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, AbstractC4549a.h("[1.14.21-tob]<", str, ">", str2));
        }
    }

    public static void i(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.I;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, AbstractC4549a.h("[1.14.21-tob]<", str, ">", str2));
        }
    }

    private static synchronized void initDefaultLogLevel() {
        turnLogLevelInner(LogLevel.W, true);
    }

    private static void initLogLevelFromProp() {
        new Thread(new Runnable() { // from class: com.bytedance.vcloud.cacheModule.utils.CmLog.1
            /* JADX WARN: Not initialized variable reg: 2, insn: 0x0079: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:16:0x0079 */
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                InputStreamReader inputStreamReader;
                IOException e2;
                BufferedReader bufferedReader;
                BufferedReader bufferedReader2;
                BufferedReader bufferedReader3 = null;
                try {
                    try {
                        inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("getprop debug.cacheModule.log.enable").getInputStream());
                    } catch (IOException e10) {
                        inputStreamReader = null;
                        e2 = e10;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        inputStreamReader = null;
                    }
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } catch (IOException e11) {
                        bufferedReader = null;
                        e2 = e11;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader3 != null) {
                            try {
                                bufferedReader3.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (inputStreamReader == null) {
                            throw th;
                        }
                        try {
                            inputStreamReader.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                    try {
                        Log.d(CmLog.TAG, "start read prop: debug.cacheModule.log.enable");
                        StringWriter stringWriter = new StringWriter();
                        char[] cArr = new char[1024];
                        int i7 = 0;
                        do {
                            int i9 = bufferedReader.read(cArr);
                            if (i9 == -1) {
                                break;
                            } else {
                                i7 += i9;
                            }
                        } while (bufferedReader.ready());
                        stringWriter.write(cArr, 0, i7);
                        String strReplaceAll = stringWriter.toString().replaceAll("\n", "");
                        Log.w(CmLog.TAG, "prop debug.cacheModule.log.enable = " + strReplaceAll + " , len :" + i7);
                        boolean unused3 = CmLog.sPropLogOpened = "true".equalsIgnoreCase(strReplaceAll);
                        if (CmLog.sPropLogOpened) {
                            CmLog.openAllLogLevel();
                        }
                        try {
                            bufferedReader.close();
                        } catch (IOException unused4) {
                        }
                    } catch (IOException e12) {
                        e2 = e12;
                        Log.w(CmLog.TAG, "get prop debug.cacheModule.log.enable exception : " + e2.getMessage());
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (inputStreamReader == null) {
                            return;
                        }
                    }
                    try {
                        inputStreamReader.close();
                    } catch (IOException unused6) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader3 = bufferedReader2;
                }
            }
        }).start();
    }

    private static void log(int i7, String str, String str2) {
        try {
            _log(i7, str, str2);
        } catch (UnsatisfiedLinkError unused) {
            defaultSystemLog(i7, str, str2);
        }
    }

    @CalledByNative
    private static void nOnLogCallback(int i7, String str, String str2) {
        AlogCallback alogCallback = sAlogCallback;
        if (alogCallback == null) {
            return;
        }
        alogCallback.onLogCallback(convertLevel(i7), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void openAllLogLevel() {
        turnLogLevelInner(LogLevel.V, true);
    }

    public static void setAlogCallback(AlogCallback alogCallback) {
        sAlogCallback = alogCallback;
        if (CacheModuleLoader.inited) {
            try {
                _setAlogJavaFunc(sAlogCallback != null);
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
            }
        }
    }

    public static void setAlogWriteFunc(long j) {
        if (CacheModuleLoader.inited) {
            try {
                _setAlogWriteFunc(j);
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
            }
        }
    }

    public static void turnLogLevel(LogLevel logLevel, boolean z3) {
        if (sPropLogOpened) {
            return;
        }
        turnLogLevelInner(logLevel, z3);
    }

    private static void turnLogLevelInner(LogLevel logLevel, boolean z3) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel2 = LogLevel.V;
        boolean z7 = false;
        map.put(logLevel2, Boolean.valueOf(z3 && logLevel.ordinal() <= logLevel2.ordinal()));
        LogLevel logLevel3 = LogLevel.D;
        map.put(logLevel3, Boolean.valueOf(z3 && logLevel.ordinal() <= logLevel3.ordinal()));
        LogLevel logLevel4 = LogLevel.I;
        map.put(logLevel4, Boolean.valueOf(z3 && logLevel.ordinal() <= logLevel4.ordinal()));
        LogLevel logLevel5 = LogLevel.W;
        map.put(logLevel5, Boolean.valueOf(z3 && logLevel.ordinal() <= logLevel5.ordinal()));
        LogLevel logLevel6 = LogLevel.E;
        if (z3 && logLevel.ordinal() <= logLevel6.ordinal()) {
            z7 = true;
        }
        map.put(logLevel6, Boolean.valueOf(z7));
        if (CacheModuleLoader.inited) {
            try {
                _turnLogLevel(logLevel.ordinal(), z3);
            } catch (UnsatisfiedLinkError e2) {
                Log.w(TAG, "api-native not match: " + e2.getMessage());
            }
        }
    }

    public static void v(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.V;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, AbstractC4549a.h("<", str, ">", str2));
        }
    }

    public static void w(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.W;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), TAG, AbstractC4549a.h("[1.14.21-tob]<", str, ">", str2));
        }
    }
}
