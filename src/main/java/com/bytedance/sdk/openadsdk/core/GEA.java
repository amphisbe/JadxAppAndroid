package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* JADX INFO: loaded from: classes.dex */
public class GEA {
    private final com.bytedance.sdk.openadsdk.utils.ZAy ZAy = new com.bytedance.sdk.openadsdk.utils.ZAy();
    private boolean ed;

    public static class ZAy {
        private static final GEA ZAy = new GEA();
    }

    public static GEA ZAy() {
        return ZAy.ZAy;
    }

    public boolean JXf() {
        return this.ed;
    }

    public void ed() {
        try {
            Context contextZAy = uLe.ZAy();
            if (contextZAy instanceof Application) {
                ((Application) contextZAy).registerActivityLifecycleCallbacks(this.ZAy);
                this.ed = true;
            } else {
                if (contextZAy == null || contextZAy.getApplicationContext() == null) {
                    return;
                }
                ((Application) contextZAy.getApplicationContext()).registerActivityLifecycleCallbacks(this.ZAy);
                this.ed = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public boolean pc() {
        return this.ZAy.ZAy();
    }

    public com.bytedance.sdk.openadsdk.utils.ZAy ys() {
        return this.ZAy;
    }

    public boolean ZAy(boolean z3) {
        return this.ZAy.ZAy(z3);
    }
}
