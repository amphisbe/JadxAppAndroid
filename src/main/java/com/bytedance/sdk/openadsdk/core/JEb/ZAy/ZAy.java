package com.bytedance.sdk.openadsdk.core.JEb.ZAy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements Application.ActivityLifecycleCallbacks {
    private static volatile ZAy ZAy;
    private final ed ed;

    private ZAy(Application application) {
        this.ed = ed.ZAy(application);
    }

    public static ZAy ZAy(Application application) {
        if (ZAy == null) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy(application);
                        application.registerActivityLifecycleCallbacks(ZAy);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        ed edVar = this.ed;
        if (edVar != null) {
            edVar.ZAy(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        ed edVar = this.ed;
        if (edVar != null) {
            edVar.ed(activity);
        }
    }

    public String ZAy(String str, long j, int i7) {
        ed edVar = this.ed;
        if (edVar != null) {
            return edVar.ZAy(str, j, i7);
        }
        return "null";
    }
}
