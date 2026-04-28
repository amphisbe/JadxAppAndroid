package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.openadsdk.uLe.ed;
import com.bytedance.sdk.openadsdk.uLe.ed.ZAy;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BusMonitorDependWrapper implements ed {
    private ed ZAy;
    private Handler ed;

    public BusMonitorDependWrapper(ed edVar) {
        this.ZAy = edVar;
    }

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public Context getContext() {
        ed edVar = this.ZAy;
        return (edVar == null || edVar.getContext() == null) ? getReflectContext() : this.ZAy.getContext();
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public Handler getHandler() {
        ed edVar = this.ZAy;
        if (edVar != null && edVar.getHandler() != null) {
            return this.ZAy.getHandler();
        }
        if (this.ed == null) {
            this.ed = new Handler(getSafeHandlerThread("pag_monitor", 0).getLooper());
        }
        return this.ed;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public int getOnceLogCount() {
        ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.getOnceLogCount();
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public int getOnceLogInterval() {
        ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.getOnceLogInterval();
        }
        return 1000;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public HandlerThread getSafeHandlerThread(String str, int i7) {
        HandlerThread safeHandlerThread;
        ed edVar = this.ZAy;
        if (edVar != null && (safeHandlerThread = edVar.getSafeHandlerThread(str, i7)) != null) {
            return safeHandlerThread;
        }
        HandlerThread handlerThread = new HandlerThread("pag_monitor");
        handlerThread.start();
        return handlerThread;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        ed edVar = this.ZAy;
        return (edVar == null || (uploadIntervalTime = edVar.getUploadIntervalTime()) < 1800000) ? Constants.THIRTY_MINUTES : uploadIntervalTime;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public boolean isMonitorOpen() {
        ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.isMonitorOpen();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.uLe.ed
    public void onMonitorUpload(List<ZAy> list) {
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.onMonitorUpload(list);
        }
    }
}
