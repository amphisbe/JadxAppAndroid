package com.bytedance.applog.log;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LogInfoBuilder {
    private final LogInfo logInfo = new LogInfo();

    public LogInfoBuilder() {
        time(System.currentTimeMillis());
    }

    public LogInfoBuilder appId(String str) {
        this.logInfo.setAppId(str);
        return this;
    }

    public LogInfo build() {
        return this.logInfo;
    }

    public LogInfoBuilder category(int i7) {
        this.logInfo.setCategory(i7);
        return this;
    }

    public LogInfoBuilder level(int i7) {
        this.logInfo.setLevel(i7);
        return this;
    }

    public LogInfoBuilder message(String str) {
        this.logInfo.setMessage(str);
        return this;
    }

    public LogInfoBuilder tags(List<String> list) {
        this.logInfo.setTags(list);
        return this;
    }

    public LogInfoBuilder thread(String str) {
        this.logInfo.setThread(str);
        return this;
    }

    public LogInfoBuilder throwable(Throwable th) {
        this.logInfo.setThrowable(th);
        return this;
    }

    public LogInfoBuilder time(long j) {
        this.logInfo.setTime(j);
        return this;
    }
}
