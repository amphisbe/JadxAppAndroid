package com.jeremyliao.liveeventbus.core;

import android.content.Context;
import androidx.annotation.NonNull;
import com.jeremyliao.liveeventbus.logger.Logger;
import com.jeremyliao.liveeventbus.utils.AppUtils;

/* JADX INFO: loaded from: classes3.dex */
public class Config {
    public Config autoClear(boolean z3) {
        LiveEventBusCore.get().setAutoClear(z3);
        return this;
    }

    public Config enableLogger(boolean z3) {
        LiveEventBusCore.get().enableLogger(z3);
        return this;
    }

    public Config lifecycleObserverAlwaysActive(boolean z3) {
        LiveEventBusCore.get().setLifecycleObserverAlwaysActive(z3);
        return this;
    }

    public Config setContext(Context context) {
        AppUtils.init(context);
        LiveEventBusCore.get().registerReceiver();
        return this;
    }

    public Config setLogger(@NonNull Logger logger) {
        LiveEventBusCore.get().setLogger(logger);
        return this;
    }
}
