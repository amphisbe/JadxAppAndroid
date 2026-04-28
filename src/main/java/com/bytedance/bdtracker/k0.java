package com.bytedance.bdtracker;

import android.os.SystemClock;
import com.bytedance.applog.log.IAppLogLogger;

/* JADX INFO: loaded from: classes.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IAppLogLogger f17706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17708c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17709d = 0;

    public k0(IAppLogLogger iAppLogLogger, String str) {
        this.f17706a = iAppLogLogger;
        this.f17707b = str;
    }

    public void a(long j) {
        if (j <= 0 || this.f17708c <= 0) {
            return;
        }
        IAppLogLogger iAppLogLogger = this.f17706a;
        if (iAppLogLogger != null) {
            iAppLogLogger.debug(4, "[DurationEvent:{}] Pause at:{}", this.f17707b, Long.valueOf(j));
        }
        long j9 = this.f17709d;
        if (j <= this.f17708c) {
            j = SystemClock.elapsedRealtime();
        }
        this.f17709d = (j - this.f17708c) + j9;
        this.f17708c = -1L;
    }

    public void b(long j) {
        if (j <= 0 || this.f17708c >= 0) {
            return;
        }
        c(j);
        IAppLogLogger iAppLogLogger = this.f17706a;
        if (iAppLogLogger != null) {
            iAppLogLogger.debug(4, "[DurationEvent:{}] Resume at:{}", this.f17707b, Long.valueOf(j));
        }
    }

    public void c(long j) {
        this.f17708c = j;
        IAppLogLogger iAppLogLogger = this.f17706a;
        if (iAppLogLogger != null) {
            iAppLogLogger.debug(4, "[DurationEvent:{}] Start at:{}", this.f17707b, Long.valueOf(j));
        }
    }
}
