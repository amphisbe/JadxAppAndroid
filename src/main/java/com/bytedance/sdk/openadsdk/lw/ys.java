package com.bytedance.sdk.openadsdk.lw;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys implements pc {
    Handler ZAy = null;
    private pc ed;

    public ys(pc pcVar) {
        this.ed = pcVar;
    }

    private Context CjQ() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public JSONObject HFI() {
        pc pcVar = this.ed;
        if (pcVar != null) {
            return pcVar.HFI();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public String JXf() {
        pc pcVar = this.ed;
        return (pcVar == null || TextUtils.isEmpty(pcVar.JXf())) ? "null" : this.ed.JXf();
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public ExecutorService ZAy() {
        pc pcVar = this.ed;
        return (pcVar == null || pcVar.ZAy() == null) ? Executors.newCachedThreadPool() : this.ed.ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public Context ed() {
        pc pcVar = this.ed;
        return (pcVar == null || pcVar.ed() == null) ? CjQ() : this.ed.ed();
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public Handler pc() {
        pc pcVar = this.ed;
        if (pcVar != null && pcVar.qQ() != null) {
            return this.ed.pc();
        }
        Handler handler = new Handler(ZAy("pag_strategy", -1).getLooper());
        this.ZAy = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public Map<String, String> qQ() {
        pc pcVar = this.ed;
        return (pcVar == null || pcVar.qQ() == null) ? new HashMap() : this.ed.qQ();
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public String ys() {
        pc pcVar = this.ed;
        if (pcVar != null) {
            return pcVar.ys();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public JSONObject ZAy(JSONObject jSONObject) {
        pc pcVar = this.ed;
        return pcVar != null ? pcVar.ZAy(jSONObject) : jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.lw.pc
    public HandlerThread ZAy(String str, int i7) {
        HandlerThread handlerThreadZAy;
        pc pcVar = this.ed;
        if (pcVar != null && (handlerThreadZAy = pcVar.ZAy(str, i7)) != null) {
            return handlerThreadZAy;
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        return handlerThread;
    }
}
