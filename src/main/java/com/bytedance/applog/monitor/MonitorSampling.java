package com.bytedance.applog.monitor;

import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR,\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/bytedance/applog/monitor/MonitorSampling;", "", "()V", "DEFAULT_SAMPLING_PERCENT", "", "globalColdLaunchId", "", "getGlobalColdLaunchId$agent_liteGlobalRelease", "()Ljava/lang/String;", "isSampling", "", "isSampling$agent_liteGlobalRelease", "()Z", "setSampling$agent_liteGlobalRelease", "(Z)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "samplingPercent", "samplingPercent$annotations", "getSamplingPercent", "()I", "setSamplingPercent", "(I)V", "reCheckIsSampling", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
public final class MonitorSampling {
    public static final MonitorSampling INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f17374a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f17376c;

    static {
        MonitorSampling monitorSampling = new MonitorSampling();
        INSTANCE = monitorSampling;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        f17375b = string;
        f17376c = monitorSampling.a();
    }

    public static final int getSamplingPercent() {
        return f17374a;
    }

    public static /* synthetic */ void samplingPercent$annotations() {
    }

    public static final void setSamplingPercent(int i7) {
        if (i7 < 0 || i7 > 100) {
            i7 = 5;
        }
        f17374a = i7;
        f17376c = INSTANCE.a();
    }

    public final boolean a() {
        int iAbs = Math.abs(f17375b.hashCode() % 100);
        LoggerImpl.global().debug(AbstractC3879d.k(iAbs, "MonitorSampling hash "), new Object[0]);
        IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
        StringBuilder sbA = a.a("MonitorSampling samplingPercent ");
        sbA.append(f17374a);
        iAppLogLoggerGlobal.debug(sbA.toString(), new Object[0]);
        return iAbs <= f17374a;
    }

    public final String getGlobalColdLaunchId$agent_liteGlobalRelease() {
        return f17375b;
    }

    public final boolean isSampling$agent_liteGlobalRelease() {
        return f17376c;
    }

    public final void setSampling$agent_liteGlobalRelease(boolean z3) {
        f17376c = z3;
    }
}
