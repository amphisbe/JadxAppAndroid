package com.bytedance.applog.log;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NativeLoggerImpl extends LoggerImpl {
    private String tag;

    public NativeLoggerImpl() {
        this.tag = "NativeLoggerImpl";
    }

    @Override // com.bytedance.applog.log.AbstractAppLogLogger
    public void process(int i7, int i9, List<String> list, Throwable th, String str, Object... objArr) {
        LogInfo logInfoBuild = LogInfo.builder().category(i7).level(i9).thread(Thread.currentThread().getName()).throwable(th).tags(getTags(list)).message(format(str, objArr)).build();
        int level = logInfoBuild.getLevel();
        if (level == 0) {
            Log.v(this.tag, logInfoBuild.toMessage(), logInfoBuild.getThrowable());
            return;
        }
        if (level == 2) {
            Log.i(this.tag, logInfoBuild.toMessage(), logInfoBuild.getThrowable());
            return;
        }
        if (level == 3) {
            Log.w(this.tag, logInfoBuild.toMessage(), logInfoBuild.getThrowable());
        } else if (level == 4 || level == 5) {
            Log.e(this.tag, logInfoBuild.toMessage(), logInfoBuild.getThrowable());
        } else {
            Log.d(this.tag, logInfoBuild.toMessage(), logInfoBuild.getThrowable());
        }
    }

    public NativeLoggerImpl(String str) {
        this.tag = str;
    }
}
