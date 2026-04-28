package com.bytedance.bdtracker;

import com.bytedance.applog.ILogger;
import com.bytedance.applog.log.ILogProcessor;
import com.bytedance.applog.log.LogInfo;

/* JADX INFO: loaded from: classes.dex */
public class i1 implements ILogProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ILogger f17610a;

    public i1(ILogger iLogger) {
        this.f17610a = iLogger;
    }

    @Override // com.bytedance.applog.log.ILogProcessor
    public void onLog(LogInfo logInfo) {
        ILogger iLogger = this.f17610a;
        if (iLogger != null) {
            iLogger.log(logInfo.getMessage(), logInfo.getThrowable());
        }
    }
}
