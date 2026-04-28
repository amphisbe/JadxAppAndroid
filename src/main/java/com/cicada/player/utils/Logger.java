package com.cicada.player.utils;

import android.content.Context;
import com.aliyun.utils.f;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {
    private static String TAG = "Logger";
    private static Context sAppContext;
    private static volatile Logger sInstance;
    private final Object logCallbackLock = new Object();
    private OnLogCallback mLogCallback = null;
    private boolean mEnableConsoleLog = true;
    private LogLevel mCurrentLogLevel = LogLevel.AF_LOG_LEVEL_INFO;

    /* JADX INFO: renamed from: com.cicada.player.utils.Logger$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$cicada$player$utils$Logger$LogOption;

        static {
            int[] iArr = new int[LogOption.values().length];
            $SwitchMap$com$cicada$player$utils$Logger$LogOption = iArr;
            try {
                iArr[LogOption.FRAME_LEVEL_LOGGING_ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public enum LogLevel {
        AF_LOG_LEVEL_NONE(0),
        AF_LOG_LEVEL_FATAL(8),
        AF_LOG_LEVEL_ERROR(16),
        AF_LOG_LEVEL_WARNING(24),
        AF_LOG_LEVEL_INFO(32),
        AF_LOG_LEVEL_DEBUG(48),
        AF_LOG_LEVEL_TRACE(56);

        private int mValue;

        LogLevel(int i7) {
            this.mValue = i7;
        }

        public static LogLevel convert(int i7) {
            LogLevel logLevel = AF_LOG_LEVEL_NONE;
            for (LogLevel logLevel2 : values()) {
                if (logLevel2.getValue() == i7) {
                    return logLevel2;
                }
            }
            return logLevel;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    public enum LogOption {
        FRAME_LEVEL_LOGGING_ENABLED(1);

        private final int key;

        LogOption(int i7) {
            this.key = i7;
        }

        public int getKey() {
            return this.key;
        }
    }

    public interface OnLogCallback {
        void onLog(LogLevel logLevel, String str);
    }

    static {
        f.f();
        sInstance = null;
        sAppContext = null;
    }

    private Logger() {
    }

    private void callback(LogLevel logLevel, String str) {
        synchronized (this.logCallbackLock) {
            try {
                OnLogCallback onLogCallback = this.mLogCallback;
                if (onLogCallback != null) {
                    onLogCallback.onLog(logLevel, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_DEBUG, str, str2);
    }

    public static void e(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_ERROR, str, str2);
    }

    public static Logger getInstance(Context context) {
        if (sInstance == null) {
            synchronized (Logger.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new Logger();
                        sInstance.setLogLevel(LogLevel.AF_LOG_LEVEL_INFO);
                        if (context != null) {
                            sAppContext = context.getApplicationContext();
                        }
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private static LogLevel getLevel(int i7) {
        if (i7 == 0) {
            return LogLevel.AF_LOG_LEVEL_NONE;
        }
        if (i7 == 8) {
            return LogLevel.AF_LOG_LEVEL_FATAL;
        }
        if (i7 == 16) {
            return LogLevel.AF_LOG_LEVEL_ERROR;
        }
        if (i7 == 24) {
            return LogLevel.AF_LOG_LEVEL_WARNING;
        }
        if (i7 == 32) {
            return LogLevel.AF_LOG_LEVEL_INFO;
        }
        if (i7 != 48 && i7 == 56) {
            return LogLevel.AF_LOG_LEVEL_TRACE;
        }
        return LogLevel.AF_LOG_LEVEL_DEBUG;
    }

    public static void i(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_INFO, str, str2);
    }

    public static void loadClass() {
    }

    private static void log(LogLevel logLevel, String str, String str2) {
        LogLevel logLevel2 = getInstance(sAppContext).mCurrentLogLevel;
        boolean z3 = getInstance(sAppContext).mEnableConsoleLog;
        if (logLevel2 == LogLevel.AF_LOG_LEVEL_NONE || logLevel2.getValue() < logLevel.getValue() || !z3) {
            return;
        }
        nLogPrint(logLevel.getValue(), str, str2);
    }

    private static native void nEnableConsoleLog(boolean z3);

    private static native int nGetLogLevel();

    private static native void nLogPrint(int i7, String str, String str2);

    private static void nOnLogCallback(int i7, byte[] bArr) {
        LogLevel level = getLevel(i7);
        String strTrim = new String(bArr).trim();
        Context context = sAppContext;
        if (context != null) {
            getInstance(context).callback(level, strTrim);
        }
    }

    private static native void nSetLogLevel(int i7);

    private static native void nSetLogOption(String str, int i7);

    public static void v(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_TRACE, str, str2);
    }

    public static void w(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_WARNING, str, str2);
    }

    public void enableConsoleLog(boolean z3) {
        if (f.b()) {
            this.mEnableConsoleLog = z3;
            nEnableConsoleLog(z3);
        }
    }

    public OnLogCallback getLogCallback() {
        OnLogCallback onLogCallback;
        synchronized (this.logCallbackLock) {
            onLogCallback = this.mLogCallback;
        }
        return onLogCallback;
    }

    public LogLevel getLogLevel() {
        return !f.b() ? LogLevel.AF_LOG_LEVEL_INFO : LogLevel.convert(nGetLogLevel());
    }

    public void setLogCallback(OnLogCallback onLogCallback) {
        synchronized (this.logCallbackLock) {
            this.mLogCallback = onLogCallback;
        }
    }

    public void setLogLevel(LogLevel logLevel) {
        if (f.b()) {
            this.mCurrentLogLevel = logLevel;
            nSetLogLevel(logLevel.getValue());
        }
    }

    public void setLogOption(LogOption logOption, int i7) {
        if (f.b() && AnonymousClass1.$SwitchMap$com$cicada$player$utils$Logger$LogOption[logOption.ordinal()] == 1) {
            nSetLogOption("frame_level_logging_enabled", i7);
        }
    }
}
