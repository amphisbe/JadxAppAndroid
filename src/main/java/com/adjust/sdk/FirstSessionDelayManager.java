package com.adjust.sdk;

import java.util.ArrayList;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
class FirstSessionDelayManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityHandler f12312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12313b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12314c = 0;

    public FirstSessionDelayManager(ActivityHandler activityHandler) {
        this.f12312a = activityHandler;
    }

    public final void a(Runnable runnable, String str) {
        if (this.f12314c != 3) {
            runnable.run();
        } else {
            this.f12312a.getAdjustConfig().getLogger().debug(AbstractC4549a.g("Enqueuing \"", str, "\" action to be executed after first session delay ends"), new Object[0]);
            this.f12313b.add(runnable);
        }
    }

    public final void a(String str, IRunActivityHandler iRunActivityHandler) {
        if (this.f12314c == 3) {
            this.f12312a.getAdjustConfig().getLogger().debug(AbstractC4549a.g("Enqueuing \"", str, "\" action to be executed after first session delay ends"), new Object[0]);
            this.f12312a.getAdjustConfig().preLaunchActions.preLaunchActionsArray.add(iRunActivityHandler);
        } else {
            iRunActivityHandler.run(this.f12312a);
        }
    }
}
